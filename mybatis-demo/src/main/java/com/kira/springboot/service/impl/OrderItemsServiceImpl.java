package com.kira.springboot.service.impl;

import com.kira.springboot.domain.entity.OrderItems;
import com.kira.springboot.mapper.OrderItemsMapper;
import com.kira.springboot.service.IOrderItemsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 订单详情表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Service
public class OrderItemsServiceImpl extends ServiceImpl<OrderItemsMapper, OrderItems> implements IOrderItemsService {

}
