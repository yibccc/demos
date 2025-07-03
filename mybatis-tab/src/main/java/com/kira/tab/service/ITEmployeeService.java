package com.kira.tab.service;

import com.kira.tab.entity.TEmployee;
import com.baomidou.mybatisplus.extension.service.IService;
import com.kira.tab.vo.EmployeeVO;

/**
 * <p>
 * 员工表 服务类
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
public interface ITEmployeeService extends IService<TEmployee> {

    /**
     * 查询员工所有信息
     * @param id
     * @return
     */
    EmployeeVO queryAllInfo(Long id);
}
