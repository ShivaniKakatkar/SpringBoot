package com.JDBCExample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("Empconfig.xml");
        EmployeeDao employeeDao = context.getBean("employeeDaoImpl",EmployeeDao.class);


//        INSERT OPERATION
//        Employee employee = new Employee();
//        employee.setEmpId(104);
//        employee.setName("Sujal");
//        employee.setSalary(24000);
//
//        int result = employeeDao.insert(employee);
//        System.out.println("Number of records updated:"+result);

//        UPDATE OPERATION
//        Employee employee = new Employee();
//        employee.setEmpId(102);
//        employee.setName("Shruti");
//
//        int result = employeeDao.dataUpdate(employee);
//        System.out.println("Update:"+result);

//        DELETE OPERATION
        int result = employeeDao.delete(103);
        System.out.println("Delete:"+result);
    }
}
