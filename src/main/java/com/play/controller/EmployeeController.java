package com.play.controller;

import com.play.bo.Employee;
import com.play.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/getEmployees")
    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }


    @PostMapping("/addEmployee")
    public String insertEmployees(@RequestBody Employee employee){
        employeeRepository.save(employee);
        return "Employee saved..";
    }

    @GetMapping("/getNames")
    public List<String> getEmployeesNames(@Param("keyword") String keyword){
        return employeeRepository.getEmployeesNames(keyword);
    }

}
