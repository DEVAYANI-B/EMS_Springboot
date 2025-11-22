package com.deva.ems.service;

import com.deva.ems.entity.Employee;
import java.util.List;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    Employee getEmployeeById(int id);

    List<Employee> getAllEmployees();

    Employee updateEmployee(int id,Employee employee);

    void deleteEmployee(int id);

    List<Employee> searchEmployees(String keyword);

    List<Employee> sortEmployeesByName();

    List<Employee> sortEmployeesBySalary();


}
