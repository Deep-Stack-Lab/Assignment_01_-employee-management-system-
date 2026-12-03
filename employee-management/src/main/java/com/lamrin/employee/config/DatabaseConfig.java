
package com.lamrin.employee.config;

import com.lamrin.employee.model.Employee;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.RowMapper;

@Configuration
public class DatabaseConfig {

    @Bean
    public RowMapper<Employee> employeeRowMapper() {

        return (rs, rowNum) -> {

            Employee employee = new Employee();

            employee.setId(rs.getInt("id"));
            employee.setEmail(rs.getString("email"));
            employee.setName(rs.getString("name"));
            employee.setDepartment(
                    rs.getString("department"));
            employee.setSalary(rs.getInt("salary"));

            return employee;
        };
    }
}
