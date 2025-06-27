package com.kira.tab.service;

import com.kira.tab.controller.TDepartmentController;
import com.kira.tab.entity.TDepartment;
import com.baomidou.mybatisplus.extension.service.IService;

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
     * @param tDepartmentController
     * @return
     */
    Long insertOne(TDepartmentController tDepartmentController);
}
