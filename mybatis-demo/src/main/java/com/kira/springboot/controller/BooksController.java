package com.kira.springboot.controller;


import com.kira.springboot.domain.Result;
import com.kira.springboot.domain.dto.TradeDTO;
import com.kira.springboot.entity.Books;
import com.kira.springboot.service.IBooksService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Parameter;
import org.apache.catalina.LifecycleState;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * <p>
 * 图书信息表 前端控制器
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@RestController
@RequestMapping("/books")
@Api(tags = "图书管理")
public class BooksController {

    private final IBooksService booksService;

    public BooksController(IBooksService booksService) {
        this.booksService = booksService;
    }

    @ApiOperation("查询图书信息")
    @GetMapping("/list")
    public List<Books> queryBookList() {
        return booksService.list();
    }

    @ApiOperation("查询指定图书库存")
    @GetMapping("/stock/{id}")
    public Integer queryBookStockById(@PathVariable Long id) {
        Books books = booksService.getById(id);
        return books.getStock();
    }

    @ApiOperation("购买图书")
    @PostMapping("/buy")
    public Boolean buyBookById(Long bookId, Long userId) {
        return booksService.buyBookById(bookId, userId);
    }

    @ApiOperation("购买图书(新)")
    @PostMapping("/buy-new")
    public Result<Boolean> buyBookByIdNew(@RequestBody TradeDTO tradeDTO) throws InterruptedException {
        return booksService.buyBookByIdNew(tradeDTO);
    }

    @ApiOperation("导出图书列表")
    @GetMapping("/export-list")
    public void exportBookList(HttpServletResponse response) throws IOException {
        booksService.exportBookList(response);
    }

}
