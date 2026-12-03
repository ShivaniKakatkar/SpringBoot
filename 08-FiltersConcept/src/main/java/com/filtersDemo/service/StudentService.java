package com.filtersDemo.service;

import com.filtersDemo.dto.ResponseDTO;
import com.filtersDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public ResponseDTO createStudent(Student student){
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setName(student.getName());
        responseDTO.setEmail(student.getEmail());
        return responseDTO;
    }
}
