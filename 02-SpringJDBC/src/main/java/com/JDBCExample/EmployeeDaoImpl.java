package com.JDBCExample;

import org.springframework.jdbc.core.JdbcTemplate;

public class EmployeeDaoImpl implements EmployeeDao{

    private JdbcTemplate jdbcTemplate;

    @Override
    public int insert(Employee employee) {
        String query = "INSERT INTO employee(empId, name, salary) VALUES(?,?,?)";

        return this.jdbcTemplate.update(query, employee.getEmpId(), employee.getName(), employee.getSalary());
    }

    @Override
    public int dataUpdate(Employee employee) {
        String query = "update employee set name=? where empid=?";
        int result = this.jdbcTemplate.update(query, employee.getName(), employee.getEmpId());
        return result;
    }

    @Override
    public int delete(int empId) {
        String query = "delete from employee where empId=?";
        int result = this.jdbcTemplate.update(query, empId);
        return result;
    }


    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}
