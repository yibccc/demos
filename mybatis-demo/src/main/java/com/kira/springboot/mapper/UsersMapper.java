package com.kira.springboot.mapper;

import com.kira.springboot.domain.entity.Users;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

/**
 * <p>
 * 用户信息表 Mapper 接口
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
public interface UsersMapper extends BaseMapper<Users> {

    /**
     * 悲观查询
     * @param userId
     * @return
     */
    Users select(Long userId);

    /**
     * 扣积分
     * @param userId
     * @param currentPrice
     */
    void debite(Long userId, BigDecimal currentPrice);

    /**
     * 悲观查询用户信息
     * @param userId
     * @return
     */
    Users selectUsers(Long userId);

    /**
     * 扣去积分
     * @param userId
     * @param multiply
     */
    void updatePoints(@Param("userId") Long userId, @Param("multiply") BigDecimal multiply);
}
