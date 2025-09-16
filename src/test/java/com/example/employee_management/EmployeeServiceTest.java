package com.example.employee_management;

import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import com.example.employee_management.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class EmployeeServiceTest {

    private final EmployeeRepository repo = Mockito.mock(EmployeeRepository.class);
    private final EmployeeService service = new EmployeeService(repo);

    @Test
    void testGetAllEmployees() {
        Mockito.when(repo.findAll()).thenReturn(Arrays.asList(
                new Employee(1L, "Samarth", "Engineer", 50000),
                new Employee(2L, "Ankit", "Manager", 70000)
        ));

        List<Employee> employees = service.getAllEmployees();
        assertThat(employees).hasSize(2);
    }
}
