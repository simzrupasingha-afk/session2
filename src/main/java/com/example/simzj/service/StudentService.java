package com.example.simzj.service;


import com.example.simzj.entity.StudentEntity;
import com.example.simzj.model.StudentResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface StudentService {
    public List<StudentEntity> getAllStudent();
}
