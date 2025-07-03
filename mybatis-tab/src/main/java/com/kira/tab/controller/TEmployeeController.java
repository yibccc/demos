package com.kira.tab.controller;


import com.kira.tab.service.ITEmployeeService;
import com.kira.tab.vo.EmployeeVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 员工表 前端控制器
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
@RestController
@RequestMapping("/t-employee")
public class TEmployeeController {

    @Resource
    private ITEmployeeService service;

    /**
     * 根据id查询员工及其部门信息
     * @param id
     * @return
     */
    @GetMapping("/all-info/{id}")
    public EmployeeVO queryAll(@PathVariable Long id){
        return service.queryAllInfo(id);
    }

}
