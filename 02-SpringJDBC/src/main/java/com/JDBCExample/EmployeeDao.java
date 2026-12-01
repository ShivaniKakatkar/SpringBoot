package com.JDBCExample;

public interface EmployeeDao {
    int insert(Employee employee);
    int dataUpdate(Employee employee);
    int delete(int empId);
}
