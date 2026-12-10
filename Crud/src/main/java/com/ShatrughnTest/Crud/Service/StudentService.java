package com.ShatrughnTest.Crud.Service;

import com.ShatrughnTest.Crud.Repository.StudentRepository;
import com.ShatrughnTest.Crud.Entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentreq){
        studentreq.setDeleted(false);
        return studentRepository.save(studentreq);
    }

    public Optional<Student> getStudentById(Long id) {
        Optional<Student> getStudentByIdResp = studentRepository.findByIdAndDeletedFalse(id);
        return getStudentByIdResp;
    }

    public List<Student> getAllStudents() {
        List<Student> getAllStudents = studentRepository.findByAndDeletedFalse();
        return getAllStudents;
    }

    public Student getUpdatedStudent(Long id, Student student) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedFalse(id);
        if(existingStudent.isPresent()){
            Student updatedStudent = existingStudent.get();

            updatedStudent.setName(student.getName());
            updatedStudent.setName(student.getName());
            updatedStudent.setEmail(student.getEmail());
            updatedStudent.setAge(student.getAge());
            updatedStudent.setRollNo(student.getRollNo());
            updatedStudent.setSubject(student.getSubject());

            return studentRepository.save(updatedStudent);
        }
        return null;
    }

    public boolean deleteStudent(Long id) {
       boolean isStudentExist =  studentRepository.existsById(id);
       if(!isStudentExist){
           return false;
       }
       studentRepository.deleteById(id);
       return true;
    }

    public boolean deletesoftly(Long id){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedFalse(id);
        if(existingStudent.isPresent()){
            Student deleteStudent = existingStudent.get();
            deleteStudent.setDeleted(true);
            studentRepository.save(deleteStudent);
        }
        return false;
    }
}
