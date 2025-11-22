package com.deva.ems.service.impl;

import com.deva.ems.entity.Employee;
import com.deva.ems.repository.EmployeeRepository;
import com.deva.ems.service.EmployeeService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }
    @Override
    public Employee addEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(int id){
        return employeeRepository.findById(id)
                .orElse(null);

    }

    @Override
    public Employee updateEmployee(int id,Employee updatedemployee){
        Employee existing=getEmployeeById(id);
        if(existing ==null)return null;
        existing.setName(updatedemployee.getName());
        existing.setAge(updatedemployee.getAge());
        existing.setDepartment(updatedemployee.getDepartment());
        existing.setSalary(updatedemployee.getSalary());

        return employeeRepository.save(existing);

    }

    @Override
    public void deleteEmployee(int id){
        employeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> searchEmployees(String keyword){
        return employeeRepository.findAll().stream()
                .filter(emp->emp.getName().toLowerCase().contains(keyword.toLowerCase()) || emp.getDepartment().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Employee> sortEmployeesByName(){
        return employeeRepository.findAll().stream()
                .sorted((a,b)->a.getName().compareToIgnoreCase(b.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Employee> sortEmployeesBySalary(){
        return employeeRepository.findAll().stream()
                .sorted((a,b)->Double.compare(a.getSalary(),b.getSalary()))
                .collect(Collectors.toList());
    }





}
