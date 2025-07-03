package com.kira.tab.service;

import com.kira.tab.controller.TDepartmentController;
import com.kira.tab.entity.TDepartment;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 部门表 服务类
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
public interface ITDepartmentService extends IService<TDepartment> {

    /**
     * 新增一条记录
     * @param tDepartment
     * @return
     */
    Long insertOne(TDepartment tDepartment);

    /**
     * 指定查询
     * @param id
     * @return
     */
    List<TDepartment> queryOne(Long id);

    /**
     * 指定查询s
     * @param ids
     * @return
     */
    List<TDepartment> queryOnes(List<Long> ids);

    /**
     * 修改
     * @param tDepartment
     */
    void updateOne(TDepartment tDepartment);
}
