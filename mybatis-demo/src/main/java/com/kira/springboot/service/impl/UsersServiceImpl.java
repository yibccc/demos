package com.kira.springboot.service.impl;

import com.kira.springboot.domain.entity.Users;
import com.kira.springboot.mapper.UsersMapper;
import com.kira.springboot.service.IUsersService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * <p>
 * 用户信息表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Service
public class UsersServiceImpl extends ServiceImpl<UsersMapper, Users> implements IUsersService {

    private final UsersMapper usersMapper;

    public UsersServiceImpl(UsersMapper usersMapper) {
        this.usersMapper = usersMapper;
    }

    /**
     * 扣积分
     * @param userId
     * @param currentPrice
     * @return
     */
    public Boolean debitPointsById(Long userId, BigDecimal currentPrice) {
        // TODO: 缺少悲观锁！需要usersMapper.selectUserForUpdate(userId)
        Users users = usersMapper.select(userId);
        
        if (users.getPoints().compareTo(currentPrice) <= 0){
            return false;
        }
        
        // TODO: 缺少积分变动记录
        usersMapper.debite(userId,currentPrice);
        return true;
    }
}
