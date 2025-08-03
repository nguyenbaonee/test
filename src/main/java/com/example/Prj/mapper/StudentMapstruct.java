package com.example.Prj.mapper;

import com.example.Prj.dto.request.StudentRequest;
import com.example.Prj.dto.response.StudentResponse;
import com.example.Prj.entity.Student;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapstruct {
    Student toStudent(StudentRequest studentRequest);
    StudentResponse toStudentResponse(Student student);
    List<StudentResponse> toListStudent(List<Student> students);
}
