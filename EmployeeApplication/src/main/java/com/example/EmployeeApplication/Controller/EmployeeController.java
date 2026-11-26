package com.example.EmployeeApplication.Controller;

import com.example.EmployeeApplication.Model.Employee;
import com.example.EmployeeApplication.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService s;

    // Get all employees
    @GetMapping("employees")
    public List<Employee> getAllEmployees() {
        return s.getAllEmployees();
    }

    // Get employee by ID
    @GetMapping("employees/{id}")
    public Employee getEmployeeById(@PathVariable("id") int id) {
        return s.getEmployeeById(id);
    }

    // Add employee
    @PostMapping("employee")
    public String addEmployee(@RequestBody Employee emp) {
        s.addEmployee(emp);
        return "Employee added successfully";
    }

    // Update employee
    @PutMapping("employee")
    public String updateEmployee(@RequestBody Employee emp) {
        return s.updateEmployee(emp);
    }

    // Delete employee
    @DeleteMapping("employees/{id}")
    public String deleteEmployee(@PathVariable("id") int id) {
        return s.deleteEmployee(id);
    }
}