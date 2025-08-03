package com.example.Prj.repository;

import com.example.Prj.entity.Student;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, String> {
    boolean existsByName(String name);
}
