package com.sample.service.impl;

import com.sample.entity.Employee;
import com.sample.repository.EmployeeRepository;
import com.sample.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        log.info("Get all employee details");
        return repository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        log.info("Get employee details of {}", id);
        return repository.findById(id);
    }

    public Employee saveEmployee(Employee employee) {
        log.info("Save employee details");
        return repository.save(employee);
    }

    public void deleteEmployee(Long id) {
        log.info("delete employee details");
        repository.deleteById(id);
    }
}
