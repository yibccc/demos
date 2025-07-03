package com.kira.tab.controller;


import com.kira.tab.entity.TDepartment;
import com.kira.tab.service.ITDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public Long insertOne(@RequestBody TDepartment tDepartment){
        return service.insertOne(tDepartment);
    }

    @GetMapping("/designation-orall")
    public List<TDepartment> queryOne(Long id){
        return service.queryOne(id);
    }

    @GetMapping("/designation-oralls/{ids}")
    public List<TDepartment> queryOnes(@PathVariable List<Long> ids){
        return service.queryOnes(ids);
    }

    @PutMapping("/one")
    public void updateOne(@RequestBody TDepartment tDepartment){
        service.updateOne(tDepartment);
    }



}
