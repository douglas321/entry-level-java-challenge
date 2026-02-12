package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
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

    public Employee createEmployee(CreateEmployeeRequest request) {
        EmployeeImpl employee = new EmployeeImpl();
        mapToEmployee(employee, request);
        validateEmployee(employee);
        employee.setUuid(UUID.randomUUID());
        employeeMap.put(employee.getUuid(), employee);
        return employee;
    }

    private void validateEmployee(Employee employee) {
        if (employee.getFirstName() == null
                || employee.getLastName() == null
                || employee.getFullName() == null
                || employee.getSalary() == null
                || employee.getAge() == null
                || employee.getJobTitle() == null
                || employee.getEmail() == null
                || employee.getContractHireDate() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing required fields");
        }
    }

    private void mapToEmployee(Employee employee, CreateEmployeeRequest request) {
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(request.getFullName());
        employee.setSalary(request.getSalary());
        employee.setAge(request.getAge());
        employee.setJobTitle(request.getJobTitle());
        employee.setEmail(request.getEmail());
        employee.setContractHireDate(request.getContractHireDate());
        employee.setContractTerminationDate(request.getContractTerminationDate());
    }
}
