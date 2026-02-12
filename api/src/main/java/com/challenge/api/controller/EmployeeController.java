package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.service.EmployeeService;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Fill in the missing aspects of this Spring Web REST Controller. Don't forget to add a Service layer.
 */
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * @return One or more Employees.
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee models as necessary.
     */
    @GetMapping("/getAllEmployees")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    /**
     * @param uuid Employee UUID
     * @return Requested Employee if exists
     * @implNote Need not be concerned with an actual persistence layer. Generate mock Employee model as necessary.
     */
    @GetMapping("getEmployeeByUuid/{uuid}")
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        return employeeService.getEmployeeByUuid(uuid);
    }

    /**
     * @param employee Employee
     * @return Newly created Employee
     * @implNote Need not be concerned with an actual persistence layer.
     */
    @PostMapping("/createEmployee")
    public Employee createEmployee(@RequestBody EmployeeImpl employee) {
        // TODO add validation
        return employeeService.createEmployee(employee);
    }
}
