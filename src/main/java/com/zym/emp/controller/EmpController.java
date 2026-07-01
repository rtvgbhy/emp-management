package com.zym.emp.controller;

import com.zym.emp.entity.Emp;
import com.zym.emp.entity.Result;
import com.zym.emp.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmpController {
    @Autowired
    private EmpService empService;

    /**
     * 添加员工
     * @param emp
     */
    @PostMapping
    public Result<String> addEmp(@RequestBody Emp emp){
        empService.addEmp(emp);
        return Result.success("新增员工成功");
    }
    /**
     * 删除员工
     * @param id
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteEmp(@PathVariable Long id){
        empService.deleteEmp(id);
        return Result.success("删除员工成功");
    }
    /**
     * 修改员工
     * @param emp
     */
    @PutMapping("{id}")
    public Result<String> updateEmp(@PathVariable Long id,@RequestBody Emp emp){
        emp.setId(id);
        empService.updateEmp(emp);
        return Result.success("修改员工成功");
    }
    /**
     * 查询所有员工
     */
    @GetMapping
    public Result<List<Emp>> findAllEmp(){
        return Result.success(empService.findAllEmp());
    }
    /**
     * 根据id查询员工
     * @param id
     */
    @GetMapping("/{id}")
    public Result<Result<Emp>> findEmpById(@PathVariable Long id){
        return Result.success(empService.findEmpById(id));
    }
}
