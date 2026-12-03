
package com.lamrin.employee.controller;

import java.util.List;

import com.lamrin.employee.model.Employee;
import com.lamrin.employee.repository.EmployeeRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository repository;

    // Constructor Injection
    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    // 1. ADD EMPLOYEE
    @PostMapping
    public ResponseEntity<Employee> addEmployee(
            @RequestBody Employee employee) {

        Employee savedEmployee =
                repository.addEmployee(employee);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedEmployee);
    }

    // 2. GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return ResponseEntity.ok(
                repository.getAllEmployees()
        );
    }

    // 3. GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable int id) {

        return repository.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }

    // 4. UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public ResponseEntity<String> updateEmployee(
            @PathVariable int id,
            @RequestBody Employee employee) {

        boolean updated =
                repository.updateEmployee(id, employee);

        if (updated) {
            return ResponseEntity.ok(
                    "Employee updated successfully."
            );
        }

        return ResponseEntity.notFound().build();
    }

    // 5. DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable int id) {

        boolean deleted = repository.deleteEmployee(id);

        if (deleted) {
            return ResponseEntity.ok(
                    "Employee deleted successfully."
            );
        }

        return ResponseEntity.notFound().build();
    }
}
