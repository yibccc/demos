package com.kira.tab.mapper;

import com.kira.tab.entity.TDepartment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 部门表 Mapper 接口
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
public interface TDepartmentMapper extends BaseMapper<TDepartment> {

    Long insertOne(TDepartment tDepartment);

    List<TDepartment> queryOne(Long id);

    List<TDepartment> queryOnes(@Param("ids") List<Long> ids);

    void updateOne(TDepartment tDepartment);
}
