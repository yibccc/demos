package com.kira.springboot.domain.entity;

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
 * 积分变动记录表
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("point_transactions")
public class PointTransactions implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 积分交易ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 关联订单ID
     */
    private Long orderId;

    /**
     * 积分变动数量(正数为增加，负数为扣减)
     */
    private Integer pointsChange;

    /**
     * 变动后的积分余额
     */
    private Integer balanceAfter;

    /**
     * 交易类型
     */
    private String transactionType;

    /**
     * 描述
     */
    private String description;

    private LocalDateTime createdAt;


}
