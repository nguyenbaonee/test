package com.example.Prj.service;

import com.example.Prj.dto.request.StudentRequest;
import com.example.Prj.dto.response.StudentResponse;
import com.example.Prj.exception.AppException;
import com.example.Prj.exception.ErrorCode;
import com.example.Prj.mapper.StudentMapstruct;
import com.example.Prj.repository.StudentRepository;
import com.example.Prj.entity.Student;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class StudentImpl implements StudentService {

    StudentRepository studentRepository;
    StudentMapstruct studentMapstruct;

    @Override
    public StudentResponse saveStudent (StudentRequest studentRequest) {
        if(studentRepository.existsByName(studentRequest.getName())){
            throw new AppException(ErrorCode.USER_EXISTS);
        }
        Student student= studentMapstruct.toStudent(studentRequest);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        return studentMapstruct.toStudentResponse(studentRepository.save(student));
    }

    @Override
    public List<StudentResponse> getAllStudent() {
        List<Student> students = studentRepository.findAll();
        return studentMapstruct.toListStudent(students);
    }

    @Override
    public StudentResponse getStudent(String id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return studentMapstruct.toStudentResponse(student);
    }

    @Override
    public void deleteStudent(String id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        studentRepository.delete(student);
    }

    @Override
    public StudentResponse updateStudent(StudentRequest studentRequest) {
        return null;
    }
}
