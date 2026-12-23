package com.Shatrughn.DTO.Validation.Controller;


import com.Shatrughn.DTO.Validation.DTO.CreateStudentRequestDto;
import com.Shatrughn.DTO.Validation.DTO.CreateStudentResponseDTO;
import com.Shatrughn.DTO.Validation.DTO.UpdateStudentRequestDTO;
import com.Shatrughn.DTO.Validation.DTO.UpdateStudentResponseDTO;
import com.Shatrughn.DTO.Validation.Entity.Student;
import com.Shatrughn.DTO.Validation.Service.StudentService;
import jakarta.validation.Valid;
import org.apache.catalina.webresources.CachedResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateStudentResponseDTO> createStudent(@Valid @RequestBody CreateStudentRequestDto studentReq){
        CreateStudentResponseDTO studentResp = studentService.createNewStudent(studentReq);
        return ResponseEntity.ok(studentResp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudentById(@Valid @PathVariable Long id){
        CreateStudentResponseDTO studentResp = studentService.getStudentById(id);

        if(studentResp == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDTO>> getAllStudents(){
        List<CreateStudentResponseDTO> studentResp = studentService.getAllStudents();

        if(studentResp == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent(@Valid @RequestBody UpdateStudentRequestDTO studentReq, @Valid @PathVariable Long id){
        UpdateStudentResponseDTO studentResp = studentService.updateStudent(studentReq, id);
        if(studentResp == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@Valid @PathVariable Long id){
        Boolean response = studentService.deleteStudent(id);
        if(response){
            return ResponseEntity.ok("Student has been deleted");
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoft(@Valid @PathVariable Long id){
        Boolean response = studentService.deleteStudentSoft(id);
        if(response){
            return ResponseEntity.ok("Student has been marked as deleted");
        }
        return ResponseEntity.notFound().build();
    }
}
