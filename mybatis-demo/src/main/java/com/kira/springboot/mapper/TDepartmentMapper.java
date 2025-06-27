package com.kira.springboot.mapper;

import com.kira.springboot.domain.entity.TDepartment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 部门表 Mapper 接口
 * </p>
 *
 * @author kira
 * @since 2025-06-19
 */
public interface TDepartmentMapper extends BaseMapper<TDepartment> {

    @Select("SELECT * from 't_department' where 'id' = #{id}")
    TDepartment getById(Long id);

    void insertT(TDepartment tDepartment);

    Long updateId(TDepartment tDepartment);

    Long deleteId(Long id);
}
