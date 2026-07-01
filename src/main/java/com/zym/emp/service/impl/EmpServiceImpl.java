package com.zym.emp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zym.emp.entity.Emp;
import com.zym.emp.entity.Result;
import com.zym.emp.mapper.EmpMapper;
import com.zym.emp.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 继承ServiceImpl，自动获得IService的所有方法实现
 * 基础的CRUD方法由父类提供，只需要写自定义的业务逻辑
 */
@Service
public class EmpServiceImpl extends ServiceImpl<EmpMapper,Emp> implements EmpService {
//    @Autowired
//    private EmpMapper empMapper;
//    @Override
//    public Result<String> addEmp(Emp emp) {
//        empMapper.insert(emp);
//        return Result.success(null);
//    }
//
//    @Override
//    public Result<String> deleteEmp(Long id) {
//        empMapper.deleteById(id);
//        return Result.success(null);
//    }
//
//    @Override
//    public Result<String> updateEmp(Emp emp) {
//        empMapper.updateById(emp);
//        return Result.success(null);
//    }
//
//    @Override
//    public Result<List<Emp>> findAllEmp() {
//        List<Emp> emps = empMapper.selectList(null);
//        return Result.success(emps);
//    }
//
//    @Override
//    public Result<Emp> findEmpById(Long id) {
//        Emp empById = empMapper.selectById(id);
//        return Result.success(empById);
//    }
}
