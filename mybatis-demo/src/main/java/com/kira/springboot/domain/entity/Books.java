package com.kira.springboot.domain.entity;

import java.math.BigDecimal;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 图书信息表
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("books")
public class Books implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 图书ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @ExcelProperty("图书ID")
    private Long id;

    /**
     * 图书标题
     */
    @ExcelProperty("图书标题")
    private String title;

    /**
     * 作者
     */
    @ExcelProperty("作者")
    private String author;

    /**
     * 原价
     */
    @ExcelProperty("原价")
    private BigDecimal originalPrice;

    /**
     * 当前秒杀价
     */
    @ExcelProperty("当前价格")
    private BigDecimal currentPrice;

    /**
     * 库存数量
     */
    @ExcelProperty("库存")
    private Integer stock;

    /**
     * 版本号-乐观锁
     */
    @ExcelProperty("版本号")
    private Integer version;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;


}
