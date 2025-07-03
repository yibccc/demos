package com.kira.tab.service.impl;

import com.kira.tab.entity.TEmployee;
import com.kira.tab.mapper.TEmployeeMapper;
import com.kira.tab.service.ITEmployeeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kira.tab.vo.EmployeeVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 员工表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
@Service
public class TEmployeeServiceImpl extends ServiceImpl<TEmployeeMapper, TEmployee> implements ITEmployeeService {

    @Resource
    private TEmployeeMapper mapper;

    @Override
    public EmployeeVO queryAllInfo(Long id) {
        return mapper.queryAllInfo(id);
    }
}
