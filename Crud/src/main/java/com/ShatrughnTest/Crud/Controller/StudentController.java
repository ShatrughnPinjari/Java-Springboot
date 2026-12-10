package com.ShatrughnTest.Crud.Controller;

import com.ShatrughnTest.Crud.Service.StudentService;
import com.ShatrughnTest.Crud.Entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student createStudneted = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(createStudneted);
    }

    @GetMapping("/getStudent/{id}")
    public ResponseEntity<Optional<Student>> getStudent(@PathVariable Long id){
        Optional<Student> getStudentById = studentService.getStudentById(id);

        if(getStudentById.isPresent()){
            return ResponseEntity.ok(getStudentById);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> getAllStudents = studentService.getAllStudents();
        if(getAllStudents.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(getAllStudents);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student){
        Student updatedStudent = studentService.getUpdatedStudent(id, student);
        if(updatedStudent == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        boolean deletedStudent = studentService.deleteStudent(id);
        if (deletedStudent){
            return ResponseEntity.ok("Student has neen deleted.");
        }
        return ResponseEntity.ok("Student not found to be deleted");
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoft(@PathVariable Long id){
        boolean deletedStudent = studentService.deletesoftly(id);
        if (!deletedStudent){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Student deleted");
    }

}
