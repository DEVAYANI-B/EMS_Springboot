package com.deva.ems.controller;

import com.deva.ems.entity.Employee;
import com.deva.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }
    @PostMapping
    public Employee addEmployee(@Valid @RequestBody Employee employee){

        return employeeService.addEmployee(employee);
    }
    @GetMapping
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployees();
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id){
        return employeeService.getEmployeeById(id);
    }
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id,@RequestBody Employee employee){
        return employeeService.updateEmployee(id,employee);
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    @GetMapping("/search")
    public List<Employee> searchEmployees(@RequestParam String keyword){
        return employeeService.searchEmployees(keyword);
    }

    @GetMapping("/sort/name")
    public List<Employee> sortEmployeesByName(){
        return employeeService.sortEmployeesByName();
    }

    @GetMapping("/sort/salary")
    public List<Employee> sortEmployeesBySalary(){
        return employeeService.sortEmployeesBySalary();
    }

}
