package com.example.demo.service.impl;

import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.model.Employee;
import com.example.demo.model.dto.EmployeeDTO;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public List<EmployeeDTO> findAllEmployees() {
        return employeeRepository.findAll().stream().map(employeeMapper::employeeToEmployeeDTO).toList();
    }

    @Override
    public EmployeeDTO findEmployeeById(Long id) {

        return employeeRepository.findById(id).map(employeeMapper::employeeToEmployeeDTO).orElseThrow(() -> new EntityNotFoundException("Employee not found"));
    }

    @Transactional
    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {

        Employee employee = employeeMapper.employeeDTOToEmployee(employeeDTO);

        return employeeMapper.employeeToEmployeeDTO(employeeRepository.save(employee));
    }

    @Transactional
    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {

            if (id == null) throw new IllegalArgumentException("Employee id is null");

            Employee employee = employeeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee not found"));

            employee.setFirstName(employeeDTO.getFirstName());
            employee.setLastName(employeeDTO.getLastName());
            employee.setEmail(employeeDTO.getEmail());
            employee.setPhoneNumber(employeeDTO.getPhoneNumber());
            employee.setJobCategory(employeeDTO.getJobCategory());
            employee.setJobTitle(employeeDTO.getJobTitle());

            return employeeMapper.employeeToEmployeeDTO(employeeRepository.save(employee));

    }

    @Transactional
    @Override
    public void deleteEmployee(Long id) {

        if (id == null) throw new IllegalArgumentException("Employee id is null");

        employeeRepository.deleteById(id);
    }

    @Override
    public List<EmployeeDTO> findAllEmployeesByNameOrTitleOrSkills(String name, String title, String skills) {
        List<EmployeeDTO> filteredEmployees = new ArrayList<>();

        if (!name.isEmpty() && !title.isEmpty() && !skills.isEmpty()) {

            //TODO Ovde ke napram posebno query vo koe sho ke provervam za sekoj od ovie atributi
        }

        return List.of();
    }
}
