package com.kira.springboot.service;

import com.kira.springboot.domain.entity.Users;
import com.baomidou.mybatisplus.extension.service.IService;

import java.math.BigDecimal;

/**
 * <p>
 * 用户信息表 服务类
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
public interface IUsersService extends IService<Users> {

    /**
     * 扣积分
     * @param userId
     * @param currentPrice
     * @return
     */
    Boolean debitPointsById(Long userId, BigDecimal currentPrice);
}
