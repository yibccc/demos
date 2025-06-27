package com.kira.springboot.service;

import com.kira.springboot.domain.entity.TDepartment;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 部门表 服务类
 * </p>
 *
 * @author kira
 * @since 2025-06-19
 */
public interface ITDepartmentService extends IService<TDepartment> {

    TDepartment getByTId(Long id);

    Long insert(TDepartment tDepartment);

    Long updateId(TDepartment tDepartment);

    Long delete(Long id);
}
