package com.kira.springboot.service;

import com.kira.springboot.domain.Result;
import com.kira.springboot.domain.dto.TradeDTO;
import com.kira.springboot.domain.entity.Books;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * <p>
 * 图书信息表 服务类
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
public interface IBooksService extends IService<Books> {

    /**
     * 购买图书
     * @param bookId
     * @param userId
     * @return
     */
    Boolean buyBookById(Long bookId, Long userId);

    /**
     * 导出图书列表
     * @param response
     * @throws IOException
     */
    void exportBookList(HttpServletResponse response) throws IOException;

    /**
     * 购买图书(新)
     * @param tradeDTO
     * @return
     */
    Result<Boolean> buyBookByIdNew(TradeDTO tradeDTO) throws InterruptedException;
}
