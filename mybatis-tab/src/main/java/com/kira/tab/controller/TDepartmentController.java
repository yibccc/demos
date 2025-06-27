package com.kira.tab.controller;


import com.kira.tab.service.ITDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 部门表 前端控制器
 * </p>
 *
 * @author kira
 * @since 2025-06-27
 */
@RestController
@RequestMapping("/t-department")
public class TDepartmentController {

    @Autowired
    private ITDepartmentService service;

    @PostMapping("/insert-one")
    public Long insertOne(@RequestBody TDepartmentController tDepartmentController){
        return service.insertOne(tDepartmentController);
    }

}
