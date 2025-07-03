package com.kira.tab.service.impl;

import com.kira.tab.controller.TDepartmentController;
import com.kira.tab.entity.TDepartment;
import com.kira.tab.mapper.TDepartmentMapper;
import com.kira.tab.service.ITDepartmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 部门表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
@Service
public class TDepartmentServiceImpl extends ServiceImpl<TDepartmentMapper, TDepartment> implements ITDepartmentService {

    @Autowired
    private TDepartmentMapper mapper;

    @Override
    public Long insertOne(TDepartment tDepartment) {
        mapper.insertOne(tDepartment);
        return tDepartment.getId();
    }

    @Override
    public List<TDepartment> queryOne(Long id) {
        return mapper.queryOne(id);
    }

    @Override
    public List<TDepartment> queryOnes(List<Long> ids) {
        return mapper.queryOnes(ids);
    }

    @Override
    public void updateOne(TDepartment tDepartment) {
        mapper.updateOne(tDepartment);
    }
}
