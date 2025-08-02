package com.example.Prj.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequest {

    @Size(min = 4, message = "USERNAME_INVALID")
    String name;

    @Min(value = 18, message = "AGE_INVALID")
    int age;

    @Size(min = 8, max = 20, message = "PASSWORD_LENGTH_INVALID")
    String password;

    @Email
    String email;
}
