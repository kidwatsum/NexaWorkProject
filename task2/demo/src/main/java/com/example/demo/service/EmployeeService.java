package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.model.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {

    List<EmployeeDTO> findAllEmployees();
    EmployeeDTO findEmployeeById(Long id);
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);
    void deleteEmployee(Long id);
    List<EmployeeDTO> findAllEmployeesByNameOrTitleOrSkills(String name, String title, String skills);
}
