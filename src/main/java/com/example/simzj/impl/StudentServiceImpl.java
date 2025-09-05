package com.example.simzj.impl;

import com.example.simzj.entity.StudentEntity;
import com.example.simzj.model.StudentResponse;
import com.example.simzj.repository.StudentRepository;
import com.example.simzj.service.StudentService;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<StudentEntity> getAllStudent() {
        List<StudentEntity> studentList = studentRepository.findAll();
        return null;
    }
}
