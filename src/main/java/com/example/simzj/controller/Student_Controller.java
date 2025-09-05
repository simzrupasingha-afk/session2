package com.example.simzj.controller;

import com.example.simzj.entity.StudentEntity;
import com.example.simzj.model.StudentResponse;
import com.example.simzj.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*" , allowedHeaders = "*")
@RestController
@RequestMapping("api/v1/student")
public class Student_Controller {

    @Autowired
    private StudentService studentService;

    @GetMapping(value = "get-student")
    public ResponseEntity<List<StudentEntity>> getAllStudent() {
        try {
            List<StudentEntity> studentList= this.studentService.getAllStudent();
            return ResponseEntity.ok(studentList);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping(value = "get-student-by-id")
    public ResponseEntity<String> getStudentbyid(){
        return null;
    }

    @PostMapping(value = "save-student")
    public ResponseEntity<String> saveStudent(){
        return null;
    }


    @PostMapping(value = "update-student")
    public ResponseEntity<String> updateStudent(){
        return null;
    }



    @PostMapping(value = "delete-student")
    public ResponseEntity<String> deleteStudent(){
        return null;
    }
}
