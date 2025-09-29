package com.kira.springboot.service.impl;

import com.kira.springboot.domain.entity.Orders;
import com.kira.springboot.mapper.OrdersMapper;
import com.kira.springboot.service.IOrdersService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 订单表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders> implements IOrdersService {

}
