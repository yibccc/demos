package com.kira.springboot.service;

import com.kira.springboot.domain.Result;
import com.kira.springboot.domain.dto.TradeDTO;
import com.kira.springboot.domain.entity.Books;
import com.kira.springboot.mapper.BooksMapper;
import com.kira.springboot.service.impl.BooksServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 图书秒杀性能压测类
 * 
 * @author Kira
 * @create 2025-09-26
 */
@Slf4j
@SpringBootTest
@Transactional
@Rollback
public class BooksServicePerformanceTest {

    @Autowired
    private BooksServiceImpl booksService;
    
    @Autowired
    private BooksMapper booksMapper;

    /**
     * 高并发压力测试
     * 模拟秒杀场景：100个用户同时抢购10本书
     */
    @Test
    public void testHighConcurrencySpike() throws InterruptedException {
        final Long bookId = 1L;
        final int threadCount = 100; // 100个线程
        final CountDownLatch startLatch = new CountDownLatch(1); // 控制同时开始
        final CountDownLatch endLatch = new CountDownLatch(threadCount);
        final ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        
        // 统计指标
        final AtomicInteger successCount = new AtomicInteger(0);
        final AtomicInteger failCount = new AtomicInteger(0);
        final AtomicInteger exceptionCount = new AtomicInteger(0);
        final AtomicInteger retryCount = new AtomicInteger(0);

        // 查询初始库存
        Books initialBook = booksMapper.selectById(bookId);
        int initialStock = initialBook.getStock();
        log.info("🚀 秒杀压测开始 - 初始库存: {}, 并发线程: {}", initialStock, threadCount);

        long startTime = System.currentTimeMillis();

        // 启动所有线程，等待统一开始
        for (int i = 0; i < threadCount; i++) {
            final int threadIndex = i;
            executor.submit(() -> {
                try {
                    // 等待统一开始信号
                    startLatch.await();
                    
                    TradeDTO tradeDTO = new TradeDTO();
                    tradeDTO.setUserId(1001L + (threadIndex % 10));
                    tradeDTO.setBookId(bookId);
                    tradeDTO.setBookNum(1);
                    tradeDTO.setNowPrice(new BigDecimal("29.90"));

                    // 记录单个线程开始时间
                    long threadStart = System.currentTimeMillis();
                    
                    Result<Boolean> result = booksService.buyBookByIdNew(tradeDTO);
                    
                    long threadEnd = System.currentTimeMillis();
                    
                    if (result.getCode() == 200) {
                        successCount.incrementAndGet();
                        log.debug("✅ 线程{} 购买成功，耗时: {}ms", threadIndex, threadEnd - threadStart);
                    } else {
                        failCount.incrementAndGet();
                        log.debug("❌ 线程{} 购买失败", threadIndex);
                    }
                    
                } catch (Exception e) {
                    exceptionCount.incrementAndGet();
                    if (e.getMessage().contains("重试")) {
                        retryCount.incrementAndGet();
                    }
                    log.debug("💥 线程{} 异常: {}", threadIndex, e.getMessage());
                } finally {
                    endLatch.countDown();
                }
            });
        }

        // 统一开始秒杀
        startLatch.countDown();
        
        // 等待所有线程完成
        boolean finished = endLatch.await(30, TimeUnit.SECONDS);
        executor.shutdown();

        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;

        // 查询最终库存
        Books finalBook = booksMapper.selectById(bookId);
        int finalStock = finalBook.getStock();
        int actualSold = initialStock - finalStock;

        // 输出测试报告
        log.info("📊 ===== 秒杀压测报告 =====");
        log.info("🎯 测试完成: {}", finished ? "是" : "超时");
        log.info("⏱️  总耗时: {}ms", totalTime);
        log.info("📈 TPS: {}/s", threadCount * 1000 / totalTime);
        log.info("✅ 成功购买: {} 次", successCount.get());
        log.info("❌ 购买失败: {} 次", failCount.get());
        log.info("💥 异常次数: {} 次", exceptionCount.get());
        log.info("🔄 触发重试: {} 次", retryCount.get());
        log.info("📦 实际售出: {} 本", actualSold);
        log.info("📊 最终库存: {} 本", finalStock);
        log.info("🎲 成功率: {:.2f}%", successCount.get() * 100.0 / threadCount);
        
        // 验证数据一致性
        assert successCount.get() == actualSold : "成功次数与实际售出不一致";
        assert finalStock >= 0 : "库存不能为负数";
    }

    /**
     * 测试乐观锁重试性能
     */
    @Test
    public void testOptimisticLockRetryPerformance() throws InterruptedException {
        final Long bookId = 2L;
        final int threadCount = 50;
        final CountDownLatch latch = new CountDownLatch(threadCount);
        final ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        
        final AtomicInteger totalRetries = new AtomicInteger(0);
        final AtomicInteger maxRetries = new AtomicInteger(0);

        log.info("🔄 乐观锁重试性能测试开始");

        for (int i = 0; i < threadCount; i++) {
            final int threadIndex = i;
            executor.submit(() -> {
                try {
                    TradeDTO tradeDTO = new TradeDTO();
                    tradeDTO.setUserId(1001L + (threadIndex % 10));
                    tradeDTO.setBookId(bookId);
                    tradeDTO.setBookNum(1);
                    tradeDTO.setNowPrice(new BigDecimal("19.90"));

                    // 这里需要修改service方法来返回重试次数，或者通过日志分析
                    booksService.buyBookByIdNew(tradeDTO);
                    
                } catch (Exception e) {
                    log.debug("线程{} 异常: {}", threadIndex, e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        log.info("🔄 乐观锁重试性能测试完成");
    }

    /**
     * 测试不同库存水平下的性能表现
     */
    @Test
    public void testPerformanceWithDifferentStockLevels() throws InterruptedException {
        log.info("📊 不同库存水平性能测试");
        
        // 测试不同的库存水平：充足、适中、稀缺
        Long[] bookIds = {3L, 4L, 5L}; // 假设库存分别为25、30、10
        String[] scenarios = {"充足库存", "适中库存", "稀缺库存"};
        
        for (int i = 0; i < bookIds.length; i++) {
            log.info("🧪 测试场景: {}", scenarios[i]);
            testSingleScenario(bookIds[i], 20, scenarios[i]);
            Thread.sleep(1000); // 场景间隔
        }
    }

    private void testSingleScenario(Long bookId, int threadCount, String scenario) throws InterruptedException {
        final CountDownLatch latch = new CountDownLatch(threadCount);
        final ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        final AtomicInteger successCount = new AtomicInteger(0);
        
        Books initialBook = booksMapper.selectById(bookId);
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < threadCount; i++) {
            final int threadIndex = i;
            executor.submit(() -> {
                try {
                    TradeDTO tradeDTO = new TradeDTO();
                    tradeDTO.setUserId(1001L + (threadIndex % 10));
                    tradeDTO.setBookId(bookId);
                    tradeDTO.setBookNum(1);
                    tradeDTO.setNowPrice(new BigDecimal("25.90"));

                    Result<Boolean> result = booksService.buyBookByIdNew(tradeDTO);
                    if (result.getCode() == 200) {
                        successCount.incrementAndGet();
                    }
                } catch (Exception e) {
                    // 记录异常
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();
        
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        Books finalBook = booksMapper.selectById(bookId);
        
        log.info("📈 {} - 初始库存: {}, 并发: {}, 成功: {}, 耗时: {}ms, TPS: {}/s", 
                 scenario, initialBook.getStock(), threadCount, successCount.get(), 
                 duration, threadCount * 1000 / duration);
    }
}
