package com.kira.springboot.mapper;

import com.kira.springboot.domain.dto.StockDto;
import com.kira.springboot.domain.entity.Books;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 图书信息表 Mapper 接口
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
public interface BooksMapper extends BaseMapper<Books> {

    /**
     * 根据Id获取库存
     * @param bookId
     * @return
     */
    StockDto selectStockById(@Param("bookId") Long bookId);

    /**
     * 根据库存更新价格
     * @param bookId
     * @param stock
     */
    void updatePriceByStock(@Param("bookId") Long bookId, @Param("stock") Integer stock);

    /**
     * 更新库存和版本号
     * TODO: 需要添加原子性操作方法 decreaseStockWithOptimisticLock
     * @param bookId
     * @param version
     */
    void debitBalanceById(Long bookId, Integer version);

    /**
     * 乐观更新库存
     * @param bookId
     * @param bookNum
     * @param version
     * @return
     */
    int updateStock(Long bookId, Integer bookNum, Integer version);

    /**
     * 获取书籍信息
     * @param bookId
     * @return
     */
    Books selectBook(Long bookId);
}
