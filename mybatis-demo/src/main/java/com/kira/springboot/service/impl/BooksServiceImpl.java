package com.kira.springboot.service.impl;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kira.springboot.domain.Result;
import com.kira.springboot.domain.dto.StockDto;
import com.kira.springboot.domain.dto.TradeDTO;
import com.kira.springboot.domain.entity.Books;
import com.kira.springboot.domain.entity.Users;
import com.kira.springboot.mapper.BooksMapper;
import com.kira.springboot.mapper.UsersMapper;
import com.kira.springboot.service.IBooksService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kira.springboot.service.IOrdersService;
import com.kira.springboot.service.IUsersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 图书信息表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Slf4j
@Service
public class BooksServiceImpl extends ServiceImpl<BooksMapper, Books> implements IBooksService {

    @Autowired
    private BooksMapper booksMapper;

    @Autowired
    private IUsersService usersServiceImpl;

    @Autowired
    private IOrdersService ordersServiceImpl;
    @Autowired
    private UsersMapper usersMapper;


    /**
     * 购买图书
     *
     * @param bookId
     * @param userId
     * @return
     */
    @Transactional
    public Boolean buyBookById(Long bookId, Long userId) {
        // TODO: 并发问题-查询->判断->更新有时间窗口，会导致超卖，需改为原子操作
        StockDto stockDto = booksMapper.selectStockById(bookId);
        Books books = booksMapper.selectById(bookId);

        if (stockDto.getStock() <= 0) {
            return false;
        }

        // TODO: 积分扣减需要使用悲观锁(SELECT...FOR UPDATE)
        Boolean flagUser = usersServiceImpl.debitPointsById(userId, books.getCurrentPrice());
        if (!flagUser) {
            throw new RuntimeException("积分不足");
        }

        // TODO: 乐观锁实现有误，先查后更新不是原子操作
        Boolean flag = debitBalanceById(bookId, stockDto.getVersion());
        if (!flag) {
            throw new RuntimeException("库存不足");
        }

        // TODO: 缺少订单记录、价格历史记录
        booksMapper.updatePriceByStock(bookId, stockDto.getStock());
        return true;
    }

    @Override
    public void exportBookList(HttpServletResponse response) throws IOException {
        List<Books> books = booksMapper.selectList(new LambdaQueryWrapper<>());

        // 设置响应头，明确指定字符编码
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet; charset=utf-8");
        response.setCharacterEncoding("UTF-8");

        // 防止中文乱码，使用更好的文件名编码方式
        String fileName = URLEncoder.encode("图书信息", StandardCharsets.UTF_8).replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".xlsx\"; filename*=utf-8''" + fileName + ".xlsx");

        // 清空缓冲区，确保响应头正确设置
        response.resetBuffer();

        try {
            // 使用EasyExcel写入，指定字符集
            EasyExcel.write(response.getOutputStream(), Books.class)
                    .charset(java.nio.charset.StandardCharsets.UTF_8)
                    .sheet("图书信息")
                    .doWrite(books);
        } catch (Exception e) {
            // 记录错误日志
            System.err.println("Excel导出失败: " + e.getMessage());
            throw new IOException("Excel导出失败", e);
        }
    }


    /**
     * 根据版本号判断库存扣减
     *
     * @param bookId
     * @param version
     * @return
     */
    public Boolean debitBalanceById(Long bookId, Integer version) {
        Books books = booksMapper.selectById(bookId);
        if (!Objects.equals(books.getVersion(), version)) {
            return false;
        }
        booksMapper.debitBalanceById(bookId, version);
        return true;

    }

    /**
     * 新的购买图书接口
     *
     * @param tradeDTO
     * @return
     */
    @Transactional
    public Result<Boolean> buyBookByIdNew(TradeDTO tradeDTO) throws InterruptedException {

        // 参数校验（假设成功）
        // 乐观读取书籍信息（重试5次）
        Books book = new Books();
        for (int i = 0; i < 5; i++) {
            book = booksMapper.selectBook(tradeDTO.getBookId());
            if (tradeDTO.getBookNum() > book.getStock()) {
                throw new RuntimeException("库存不足");
            }
            // 乐观锁更新库存
            int update = booksMapper.updateStock(tradeDTO.getBookId(), tradeDTO.getBookNum(), book.getVersion());
            if (update == 1) {
                break;
            }
            log.info("重试第{}次", i + 1);
            Thread.sleep(100);
            if (i == 4) {
                log.info("达到最大重试次数");
            }
        }
        // 更新成功 扣减用户积分
        Users user = usersMapper.selectUsers(tradeDTO.getUserId());
        if (user.getPoints().compareTo(tradeDTO.getNowPrice().multiply(BigDecimal.valueOf(tradeDTO.getBookNum()))) < 0){
            throw new RuntimeException("积分不足");
        }
        usersMapper.updatePoints(tradeDTO.getUserId(), tradeDTO.getNowPrice().multiply(BigDecimal.valueOf(tradeDTO.getBookNum())));

        // 更新价格
        booksMapper.updatePriceByStock(tradeDTO.getBookId(), book.getStock() - tradeDTO.getBookNum());

        return Result.success(true);
    }
}
