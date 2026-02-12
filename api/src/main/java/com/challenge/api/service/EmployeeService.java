package com.challenge.api.service;

import com.challenge.api.model.Employee;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {
    // In place of a persistence layer / database connection for the coding challenge.
    private final Map<UUID, Employee> employeeMap = new HashMap<>();

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeMap.values());
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        Employee employee = employeeMap.get(uuid);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return employee;
    }

    public Employee createEmployee(Employee employee) {
        validateEmployee(employee);
        employee.setUuid(UUID.randomUUID());
        employeeMap.put(employee.getUuid(), employee);
        return employee;
    }

    private void validateEmployee(Employee employee) {
        if (employee.getFirstName() == null ||
                employee.getLastName() == null ||
                employee.getFullName() == null ||
                employee.getSalary() == null ||
                employee.getAge() == null ||
                employee.getJobTitle() == null ||
                employee.getEmail() == null ||
                employee.getContractHireDate() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing required fields");
        }
    }
}
