package com.example.EmployeeApplication.Service;

import com.example.EmployeeApplication.Model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class EmployeeService {

    List<Employee> list = new ArrayList<>(
            Arrays.asList(
                    new Employee(1, "Arun", "IT", 35000),
                    new Employee(2, "Priya", "HR", 40000),
                    new Employee(3, "Kumar", "Finance", 45000)
            )
    );

    // Get all employees
    public List<Employee> getAllEmployees() {
        return list;
    }

    // Get employee by ID
    public Employee getEmployeeById(int id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                return list.get(i);
            }
        }
        return null;
    }

    // Add employee
    public void addEmployee(Employee emp) {
        list.add(emp);
    }

    // Update employee
    public String updateEmployee(Employee emp) {

        int index = 0;
        boolean flag = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == emp.getId()) {
                index = i;
                flag = true;
                break;
            }
        }

        if (!flag) {
            return "No such employee";
        } else {
            list.set(index, emp);
            return "Employee updated successfully";
        }
    }

    // Delete employee
    public String deleteEmployee(int id) {

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                list.remove(i);
                return "Employee deleted successfully";
            }
        }

        return "Employee not found";
    }
}