package com.Shatrughn.DTO.Validation.DTO;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class CreateStudentResponseDTO {

    @NotNull(message = "Id can not be null")
    private Long id;

    @NotBlank(message = "name can not be blank, empty or null")
    @Size(min = 2, max = 50, message = "Name size should be 2 to 50 characters")
    private String name;

    @Email(message = "Valid Email structure required")
    private String email;

    @NotNull(message = "age is required")
    @Min(value = 18 , message = "Age should to atleast 18 or above")
    @Max(value = 200, message = "Age can not be greater that 200")
    private int age;

    @NotNull(message = "Roll no is required")
    private int rollNo;

    @NotBlank(message = "subject can not be blank, empty or null")
    private String subject;


    private LocalDateTime created;
    private String message;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
