package com.example.Prj.controller;

import com.example.Prj.dto.request.ApiResponse;
import com.example.Prj.dto.request.StudentRequest;
import com.example.Prj.dto.response.StudentResponse;
import com.example.Prj.entity.Student;
import com.example.Prj.repository.StudentRepository;
import com.example.Prj.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class StudentController{

    private final StudentService studentService;

    @PostMapping("/student")
    public ApiResponse<StudentResponse> saveStudent(@RequestBody @Valid StudentRequest studentRequest) {
        StudentResponse response = studentService.saveStudent(studentRequest);
        return ApiResponse.<StudentResponse>builder()
                .message("Save success")
                .result(response)
                .build();

    }

    @GetMapping("/student")
    public ApiResponse<List<StudentResponse>> getAllStudent() {
        return ApiResponse.<List<StudentResponse>>builder()
                .result(studentService.getAllStudent())
                .message("get list success")
                .build();
    }

    @GetMapping("/student/{id}")
    public ApiResponse<StudentResponse> getStudent(@PathVariable String id) {
        return ApiResponse.<StudentResponse>builder()
                .result(studentService.getStudent(id))
                .message("get student with id success")
                .build();
    }

    @DeleteMapping("/student/{id}")
    public ApiResponse<Void> deleteStudent(@PathVariable String id) {
        studentService.deleteStudent(id);
        return ApiResponse.<Void>builder()
                .message("delete student with id success")
                .build();
    }
}
