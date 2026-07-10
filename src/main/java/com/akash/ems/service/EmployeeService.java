package com.akash.ems.service;

import com.akash.ems.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    List<Employee> getAllEmployees();

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

    List<Employee> searchEmployees(String keyword);

    List<Employee> getEmployeesByDepartment(Long departmentId);

    List<Employee> getEmployeesBySalaryRange(Double minSalary, Double maxSalary);
}
