
package com.lamrin.employee.repository;

import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import com.lamrin.employee.model.Employee;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Employee> rowMapper;

    // Constructor Injection
    public EmployeeRepository(
            JdbcTemplate jdbcTemplate,
            RowMapper<Employee> rowMapper) {

        this.jdbcTemplate = jdbcTemplate;
        this.rowMapper = rowMapper;
    }

    // 1. INSERT EMPLOYEE
    public Employee addEmployee(Employee employee) {

        String sql = """
                INSERT INTO employee
                (email, name, department, salary)
                VALUES (?, ?, ?, ?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {

            var ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, employee.getEmail());
            ps.setString(2, employee.getName());
            ps.setString(3, employee.getDepartment());
            ps.setInt(4, employee.getSalary());

            return ps;

        }, keyHolder);

        if (keyHolder.getKey() != null) {
            employee.setId(keyHolder.getKey().intValue());
        }

        return employee;
    }

    // 2. GET ALL EMPLOYEES
    public List<Employee> getAllEmployees() {

        String sql = "SELECT * FROM employee";

        return jdbcTemplate.query(sql, rowMapper);
    }

    // 3. GET EMPLOYEE BY ID
    public Optional<Employee> getEmployeeById(int id) {

        String sql = "SELECT * FROM employee WHERE id = ?";

        List<Employee> employees =
                jdbcTemplate.query(sql, rowMapper, id);

        return employees.stream().findFirst();
    }

    // 4. UPDATE EMPLOYEE
    public boolean updateEmployee(int id, Employee employee) {

        String sql = """
                UPDATE employee
                SET email = ?, name = ?, department = ?, salary = ?
                WHERE id = ?
                """;

        int rows = jdbcTemplate.update(
                sql,
                employee.getEmail(),
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary(),
                id
        );

        return rows > 0;
    }

    // 5. DELETE EMPLOYEE
    public boolean deleteEmployee(int id) {

        String sql = "DELETE FROM employee WHERE id = ?";

        int rows = jdbcTemplate.update(sql, id);

        return rows > 0;
    }
}
