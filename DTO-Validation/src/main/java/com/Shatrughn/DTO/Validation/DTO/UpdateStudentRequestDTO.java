package com.Shatrughn.DTO.Validation.DTO;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class UpdateStudentRequestDTO {

    @NotBlank(message = "name can not be blank, empty or null")
    @Size(min = 2, max = 50, message = "Name size should be 2 to 50 characters")
    private String name;

    @NotNull(message = "age is required")
    @Min(value = 18  , message = "Age should to atleast 18 or above")
    @Max(value = 200, message = "Age can not be greater that 200")
    private int age;

    @NotNull(message = "Roll no is required")
    private int rollNo;

    @NotBlank(message = "subject can not be blank, empty or null")
    private String subject;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
