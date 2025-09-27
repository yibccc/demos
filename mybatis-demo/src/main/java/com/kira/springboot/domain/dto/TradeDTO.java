package com.kira.springboot.domain.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Kira
 * @create 2025-09-26 19:31
 * @description: 秒杀图书的入参
 */
@Data
public class TradeDTO {
    private Long userId;
    private Long bookId;
    private Integer bookNum;
    private BigDecimal nowPrice;
}
