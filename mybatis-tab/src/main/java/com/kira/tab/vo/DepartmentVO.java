package com.kira.tab.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Kira
 * @create 2025-07-03 20:26
 */
@Data
public class DepartmentVO {
    private Long id;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 办公地点
     */
    private String location;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 部门员工
     */
    private List<EmployeeVO> employees;

}
