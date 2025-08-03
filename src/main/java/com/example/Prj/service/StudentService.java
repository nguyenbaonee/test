package com.example.Prj.service;

import com.example.Prj.dto.request.ApiResponse;
import com.example.Prj.dto.request.StudentRequest;
import com.example.Prj.dto.response.StudentResponse;
import com.example.Prj.entity.Student;

import java.util.List;

public interface StudentService {
    StudentResponse saveStudent(StudentRequest studentRequest);
    List<StudentResponse> getAllStudent();
    StudentResponse getStudent(String id);
    void deleteStudent(String id);
    StudentResponse updateStudent(StudentRequest studentRequest);
}
