package com.kira.springboot.service.impl;

import com.kira.springboot.domain.entity.PointTransactions;
import com.kira.springboot.mapper.PointTransactionsMapper;
import com.kira.springboot.service.IPointTransactionsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 积分变动记录表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Service
public class PointTransactionsServiceImpl extends ServiceImpl<PointTransactionsMapper, PointTransactions> implements IPointTransactionsService {

}
