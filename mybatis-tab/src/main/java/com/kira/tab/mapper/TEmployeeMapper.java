package com.kira.tab.mapper;

import com.kira.tab.entity.TEmployee;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kira.tab.vo.EmployeeVO;

/**
 * <p>
 * 员工表 Mapper 接口
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
public interface TEmployeeMapper extends BaseMapper<TEmployee> {

    /**
     * 查询员工所有信息
     * @param id
     * @return
     */
    EmployeeVO queryAllInfo(Long id);
}
