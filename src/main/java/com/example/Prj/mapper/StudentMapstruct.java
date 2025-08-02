package com.example.Prj.mapper;

import com.example.Prj.dto.request.StudentRequest;
import com.example.Prj.dto.response.StudentResponse;
import com.example.Prj.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapstruct {
    Student toStudent(StudentRequest studentRequest);

//    @Mapping(target = "password", ignore = true)
    StudentResponse toStudentResponse(Student student);
    List<StudentResponse> toListStudent(List<Student> students);
}
