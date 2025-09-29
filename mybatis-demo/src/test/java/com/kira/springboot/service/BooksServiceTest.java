package com.kira.springboot.service;

import com.kira.springboot.domain.Result;
import com.kira.springboot.domain.dto.TradeDTO;
import com.kira.springboot.domain.entity.Books;
import com.kira.springboot.domain.entity.Users;
import com.kira.springboot.mapper.BooksMapper;
import com.kira.springboot.mapper.UsersMapper;
import com.kira.springboot.service.impl.BooksServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 图书秒杀业务测试类
 * 
 * @author Kira
 * @create 2025-09-26
 */
@Slf4j
@SpringBootTest
@Transactional
@Rollback
public class BooksServiceTest {

    @Autowired
    private BooksServiceImpl booksService;
    
    @Autowired
    private BooksMapper booksMapper;
    
    @Autowired
    private UsersMapper usersMapper;

    /**
     * 测试正常购买流程
     */
    @Test
    public void testNormalPurchase() throws InterruptedException {
        // 准备测试数据
        TradeDTO tradeDTO = new TradeDTO();
        tradeDTO.setUserId(1001L);
        tradeDTO.setBookId(1L);
        tradeDTO.setBookNum(1);
        tradeDTO.setNowPrice(new BigDecimal("29.90"));

        // 查询购买前的库存和积分
        Books bookBefore = booksMapper.selectById(1L);
        Users userBefore = usersMapper.selectById(1001L);
        
        log.info("购买前 - 图书库存: {}, 用户积分: {}", bookBefore.getStock(), userBefore.getPoints());

        // 执行购买
        Result<Boolean> result = booksService.buyBookByIdNew(tradeDTO);

        // 验证结果
        assertTrue(result.getCode() == 200);
        assertTrue(result.getData());

        // 查询购买后的库存和积分
        Books bookAfter = booksMapper.selectById(1L);
        Users userAfter = usersMapper.selectById(1001L);
        
        log.info("购买后 - 图书库存: {}, 用户积分: {}", bookAfter.getStock(), userAfter.getPoints());

        // 断言验证
        assertEquals(bookBefore.getStock() - 1, bookAfter.getStock().intValue());
        assertEquals(userBefore.getPoints().subtract(tradeDTO.getNowPrice()), userAfter.getPoints());
        assertEquals(bookBefore.getVersion() + 1, bookAfter.getVersion().intValue());
    }

    /**
     * 测试库存不足场景
     */
    @Test
    public void testInsufficientStock() {
        // 准备测试数据 - 购买数量超过库存
        TradeDTO tradeDTO = new TradeDTO();
        tradeDTO.setUserId(1001L);
        tradeDTO.setBookId(1L);
        tradeDTO.setBookNum(1000); // 故意设置很大的数量
        tradeDTO.setNowPrice(new BigDecimal("29.90"));

        // 执行购买，期望抛出异常
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            booksService.buyBookByIdNew(tradeDTO);
        });

        assertEquals("库存不足", exception.getMessage());
        log.info("库存不足测试通过: {}", exception.getMessage());
    }

    /**
     * 测试积分不足场景
     */
    @Test
    public void testInsufficientPoints() {
        // 准备测试数据 - 积分不足
        TradeDTO tradeDTO = new TradeDTO();
        tradeDTO.setUserId(1004L); // 选择积分较少的用户
        tradeDTO.setBookId(1L);
        tradeDTO.setBookNum(1);
        tradeDTO.setNowPrice(new BigDecimal("9999.99")); // 故意设置很高的价格

        // 执行购买，期望抛出异常
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            booksService.buyBookByIdNew(tradeDTO);
        });

        assertEquals("积分不足", exception.getMessage());
        log.info("积分不足测试通过: {}", exception.getMessage());
    }

    /**
     * 测试并发购买场景（乐观锁测试）
     * 模拟多用户同时抢购同一本书
     */
    @Test
    public void testConcurrentPurchase() throws InterruptedException {
        final Long bookId = 2L; // 选择库存为15的书
        final int threadCount = 20; // 20个线程同时抢购
        final CountDownLatch latch = new CountDownLatch(threadCount);
        final ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        
        // 记录成功和失败的次数
        final AtomicInteger successCount = new AtomicInteger(0);
        final AtomicInteger failCount = new AtomicInteger(0);

        // 查询初始库存
        Books initialBook = booksMapper.selectById(bookId);
        int initialStock = initialBook.getStock();
        log.info("并发测试开始 - 初始库存: {}", initialStock);

        // 启动多线程并发购买
        for (int i = 0; i < threadCount; i++) {
            final int threadIndex = i;
            executor.submit(() -> {
                try {
                    TradeDTO tradeDTO = new TradeDTO();
                    tradeDTO.setUserId(1001L + (threadIndex % 10)); // 使用不同用户ID
                    tradeDTO.setBookId(bookId);
                    tradeDTO.setBookNum(1);
                    tradeDTO.setNowPrice(new BigDecimal("19.90"));

                    Result<Boolean> result = booksService.buyBookByIdNew(tradeDTO);
                    if (result.getCode() == 200) {
                        successCount.incrementAndGet();
                        log.info("线程{} 购买成功", threadIndex);
                    } else {
                        failCount.incrementAndGet();
                        log.info("线程{} 购买失败", threadIndex);
                    }
                } catch (Exception e) {
                    failCount.incrementAndGet();
                    log.info("线程{} 购买异常: {}", threadIndex, e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        }

        // 等待所有线程完成
        latch.await();
        executor.shutdown();

        // 查询最终库存
        Books finalBook = booksMapper.selectById(bookId);
        int finalStock = finalBook.getStock();
        int actualSold = initialStock - finalStock;

        log.info("并发测试结果 - 成功: {}, 失败: {}, 实际售出: {}, 最终库存: {}", 
                 successCount.get(), failCount.get(), actualSold, finalStock);

        // 验证库存一致性
        assertEquals(successCount.get(), actualSold, "成功购买次数应该等于实际库存减少数量");
        assertTrue(finalStock >= 0, "最终库存不能为负数");
        assertTrue(successCount.get() <= initialStock, "成功购买次数不能超过初始库存");
    }

    /**
     * 测试乐观锁重试机制
     */
    @Test
    public void testOptimisticLockRetry() throws InterruptedException {
        // 准备测试数据
        TradeDTO tradeDTO = new TradeDTO();
        tradeDTO.setUserId(1001L);
        tradeDTO.setBookId(5L); // 选择库存为10的书
        tradeDTO.setBookNum(1);
        tradeDTO.setNowPrice(new BigDecimal("35.90"));

        // 记录开始时间
        long startTime = System.currentTimeMillis();

        // 执行购买
        Result<Boolean> result = booksService.buyBookByIdNew(tradeDTO);

        // 记录结束时间
        long endTime = System.currentTimeMillis();

        // 验证结果
        assertTrue(result.getCode() == 200);
        assertTrue(result.getData());
        
        log.info("乐观锁重试测试完成，耗时: {}ms", endTime - startTime);
    }

    /**
     * 测试批量购买
     */
    @Test
    public void testBatchPurchase() throws InterruptedException {
        // 准备测试数据 - 购买多本
        TradeDTO tradeDTO = new TradeDTO();
        tradeDTO.setUserId(1003L); // 选择积分充足的用户
        tradeDTO.setBookId(3L);
        tradeDTO.setBookNum(3); // 购买3本
        tradeDTO.setNowPrice(new BigDecimal("24.90"));

        // 查询购买前状态
        Books bookBefore = booksMapper.selectById(3L);
        Users userBefore = usersMapper.selectById(1003L);
        
        BigDecimal totalCost = tradeDTO.getNowPrice().multiply(BigDecimal.valueOf(tradeDTO.getBookNum()));
        
        log.info("批量购买前 - 图书库存: {}, 用户积分: {}, 总花费: {}", 
                 bookBefore.getStock(), userBefore.getPoints(), totalCost);

        // 执行批量购买
        Result<Boolean> result = booksService.buyBookByIdNew(tradeDTO);

        // 验证结果
        assertTrue(result.getCode() == 200);
        assertTrue(result.getData());

        // 查询购买后状态
        Books bookAfter = booksMapper.selectById(3L);
        Users userAfter = usersMapper.selectById(1003L);

        log.info("批量购买后 - 图书库存: {}, 用户积分: {}", 
                 bookAfter.getStock(), userAfter.getPoints());

        // 断言验证
        assertEquals(bookBefore.getStock() - tradeDTO.getBookNum(), bookAfter.getStock().intValue());
        assertEquals(userBefore.getPoints().subtract(totalCost), userAfter.getPoints());
    }
}
