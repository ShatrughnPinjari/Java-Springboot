package com.Shatrughn.DTO.Validation.DTO;


import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class CreateStudentRequestDto {

    @NotBlank(message = "name can be bank ,empty or null")
    @Size(min = 2, max = 50 , message = "in name atleast have 2 to 50 characters")
    private String name;

    @Email(message = "Email should be in correct format")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age should be atleast 18")
    @Max(value = 200, message = "Age can not be greater that 200")
    private int age;

    @NotNull(message = "RollNo is required")
    private int rollNo;

    @NotBlank(message = "Subject is required")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
