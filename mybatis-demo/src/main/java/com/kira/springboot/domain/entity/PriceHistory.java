package com.kira.springboot.domain.entity;

import java.math.BigDecimal;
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
 * 价格调整历史表
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("price_history")
public class PriceHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 价格历史ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 图书ID
     */
    private Long bookId;

    /**
     * 调整前价格
     */
    private BigDecimal oldPrice;

    /**
     * 调整后价格
     */
    private BigDecimal newPrice;

    /**
     * 调整时的库存
     */
    private Integer stockAtChange;

    /**
     * 价格调整原因
     */
    private String changeReason;

    private LocalDateTime createdAt;


}
