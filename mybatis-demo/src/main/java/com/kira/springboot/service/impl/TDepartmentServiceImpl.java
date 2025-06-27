package com.kira.springboot.service.impl;

import com.kira.springboot.domain.entity.TDepartment;
import com.kira.springboot.mapper.TDepartmentMapper;
import com.kira.springboot.service.ITDepartmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 部门表 服务实现类
 * </p>
 *
 * @author kira
 * @since 2025-06-19
 */
@Service
public class TDepartmentServiceImpl extends ServiceImpl<TDepartmentMapper, TDepartment> implements ITDepartmentService {

    @Autowired
    private TDepartmentMapper mapper;

    @Override
    public TDepartment getByTId(Long id) {

        return mapper.getById(id);
    }

    @Override
    public Long insert(TDepartment tDepartment) {

//        tDepartment.setCreateTime(LocalDateTime.now());
//        tDepartment.setUpdateTime(LocalDateTime.now());
        mapper.insertT(tDepartment);
        return tDepartment.getId();
    }

    @Override
    public Long updateId(TDepartment tDepartment) {
        return mapper.updateId(tDepartment);
    }

    @Override
    public Long delete(Long id) {
        return mapper.deleteId(id);
    }
}
