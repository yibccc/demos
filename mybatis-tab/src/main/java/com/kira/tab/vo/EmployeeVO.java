package com.kira.tab.vo;

import com.kira.tab.entity.TDepartment;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author Kira
 * @create 2025-07-02 21:31
 */
@Data
public class EmployeeVO {

    private Long id;

    /**
     * 员工姓名
     */
    private String empName;

    /**
     * 性别: 1-男, 0-女
     */
    private Boolean gender;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 入职日期
     */
    private LocalDate hireDate;

    /**
     * 薪水
     */
    private BigDecimal salary;

    /**
     * 部门
     */
    private TDepartment tDepartment;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
