package com.kira.tab.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDate;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 员工表
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("t_employee")
public class TEmployee implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 员工主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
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
     * 外键，关联部门表的id
     */
    private Long deptId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;


}
