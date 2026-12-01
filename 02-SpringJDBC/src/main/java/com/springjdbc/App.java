package com.springjdbc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
//        JdbcTemplate template = context.getBean("jdbcTemplate", JdbcTemplate.class);
//
//        String query = "insert into student(id,name,city) values(?,?,?)";
//
//        int result = template.update(query,143,"Shivam","Belagavi");
//        System.out.println("Number of records affected ..."+result);

        StudentDao studentDao = context.getBean("studentDao",StudentDao.class);

        Student student = new Student();
        student.setId(145);
        student.setName("Sejal");
        student.setCity("Delhi");

        int result = studentDao.insert(student);
        System.out.println("Number of rows updated:"+result);
    }
}
