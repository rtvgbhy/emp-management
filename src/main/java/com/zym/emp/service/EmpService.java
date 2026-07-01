package com.zym.emp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zym.emp.entity.Emp;
import com.zym.emp.entity.Result;

import java.util.List;

/**
 * 继承IService，自动获得CRUD方法
 * 只需要声明自定义业务方法
 */
public interface EmpService extends IService<Emp> {
//    /**
//     * 添加员工
//     * @param emp
//     */
//    public Result<String> addEmp(Emp emp);
//    /**
//     * 删除员工
//     * @param id
//     */
//    public Result<String> deleteEmp(Long id);
//    /**
//     * 修改员工
//     * @param emp
//     */
//    public Result<String> updateEmp(Emp emp);
//    /**
//     * 查询所有员工
//     * @return
//     */
//    public Result<List<Emp>> findAllEmp();
//    /**
//     * 根据id查询员工
//     * @param id
//     * @return
//     */
//    public Result<Emp> findEmpById(Long id);
}
