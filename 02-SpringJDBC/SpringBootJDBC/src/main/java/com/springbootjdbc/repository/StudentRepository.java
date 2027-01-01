package com.springbootjdbc.repository;

import com.springbootjdbc.model.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;

@Repository
public class StudentRepository {

    private JdbcTemplate jdbcTemplate;

    //private StudentRowMapper studentRowMapper = new StudentRowMapper();

    private RowMapper<Student> rowMapper =
            new BeanPropertyRowMapper<Student>();
    public StudentRepository(JdbcTemplate jdbcTemplate)  {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void createStudent(Student student){
        String sql = """
                INSERT INTO students(name, email, age)
                VALUES(?,?,?)
                """;
        int rowsAffected = jdbcTemplate.update(sql,
                student.getName(),
                student.getEmail(),
                student.getAge());

        if (rowsAffected == 1){
            System.out.println("Create operation successful");
        }else{
            System.out.println("Creation failed");
        }


    }

    public void updateStudent(Student student, Long id){
        String sql = """
                UPDATE students 
                SET name = ?,
                    email = ?,
                    age = ?           
                WHERE id = ?
                        """;
        int rowsAffected = jdbcTemplate.update(sql,
                student.getName(),
                student.getEmail(),
                student.getAge(),
                id);

        if (rowsAffected == 1){
            System.out.println("Update operation successful");
        }else{
            System.out.println("Update failed");
        }
    }

    public void deleteStudent(long id){
        String sql = "DELETE FROM students WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, id);

        if (rowsAffected == 1){
            System.out.println("Delete operation successful");
        }else{
            System.out.println("Deletion failed");
        }

    }

    public Student getStudentById(long id){
        String sql = "SELECT id, name, email, age from students WHERE id = ?";

        Student student = jdbcTemplate.queryForObject(sql,rowMapper, id);
        return student;
    }

    public List<Student> getStudents(){
        String sql = "SELECT id, name, email, age from students";

        List<Student> students = jdbcTemplate.query(sql, rowMapper);

        return students;
    }

}
