package com.kira.springboot.controller;


import com.kira.springboot.domain.entity.TDepartment;
import com.kira.springboot.service.ITDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 部门表 前端控制器
 * </p>
 *
 * @author kira
 * @since 2025-06-19
 */
@RestController
@RequestMapping("/t-department")
public class TDepartmentController {

    @Autowired
    private ITDepartmentService service;

    /**
     * 根据id查询部门信息
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public TDepartment getById(@PathVariable Long id) {
        return service.getByTId(id);
    }

    /**
     * 插入部门信息
     *
     * @param tDepartment
     * @return
     */
    @PostMapping
    public Long insert(@RequestBody TDepartment tDepartment) {
        return service.insert(tDepartment);
    }

    /**
     * 更新部门信息
     * @param tDepartment
     * @return
     */
    @PutMapping
    public Long update(@RequestBody TDepartment tDepartment) {
        return service.updateId(tDepartment);
    }

    @DeleteMapping("/{id}")
    public Long delete(@PathVariable Long id){
        return service.delete(id);
    }

}
