package com.example.employee_management.service;

import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        logger.info("Fetching employee with id {}", id);
        return repository.findById(id).orElse(null);
    }

    public Employee addEmployee(Employee employee) {
        logger.info("Adding new employee: {}", employee.getName());
        return repository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee updated) {
        logger.info("Updating employee with id {}", id);
        return repository.findById(id).map(emp -> {
            emp.setName(updated.getName());
            emp.setRole(updated.getRole());
            emp.setSalary(updated.getSalary());
            return repository.save(emp);
        }).orElse(null);
    }

    public void deleteEmployee(Long id) {
        logger.info("Deleting employee with id {}", id);
        repository.deleteById(id);
    }
}
