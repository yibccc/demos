package com.kira.springboot.service.impl;

import com.kira.springboot.domain.entity.PriceHistory;
import com.kira.springboot.mapper.PriceHistoryMapper;
import com.kira.springboot.service.IPriceHistoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 价格调整历史表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-09-18
 */
@Service
public class PriceHistoryServiceImpl extends ServiceImpl<PriceHistoryMapper, PriceHistory> implements IPriceHistoryService {

}
