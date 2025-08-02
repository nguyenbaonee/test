package com.example.Prj.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "student")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name ="id")
    String id;

    @Column(name ="name")
    String name;

    @Column(name ="age")
    int age;

    @Column(name = "password")
    String password;

    @Column(name ="email")
    String email;
}
