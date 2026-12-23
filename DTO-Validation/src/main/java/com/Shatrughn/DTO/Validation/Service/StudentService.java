package com.Shatrughn.DTO.Validation.Service;


import com.Shatrughn.DTO.Validation.DTO.CreateStudentRequestDto;
import com.Shatrughn.DTO.Validation.DTO.CreateStudentResponseDTO;
import com.Shatrughn.DTO.Validation.DTO.UpdateStudentRequestDTO;
import com.Shatrughn.DTO.Validation.DTO.UpdateStudentResponseDTO;
import com.Shatrughn.DTO.Validation.Entity.Student;
import com.Shatrughn.DTO.Validation.Repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDTO createNewStudent(CreateStudentRequestDto studentReq) {
        Student student = mapToEntity(studentReq);

        Student studentResp = studentRepository.save(student);

        return mapToDTO(studentResp);
    }


    private Student mapToEntity(CreateStudentRequestDto studentReq) {
        Student student = new Student();
        student.setName(studentReq.getName());
        student.setSubject(studentReq.getSubject());
        student.setEmail(studentReq.getEmail());
        student.setAge(studentReq.getAge());
        student.setRollNo(studentReq.getRollNo());
        student.setCreated(LocalDateTime.now());
        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDTO mapToDTO(Student student) {
        CreateStudentResponseDTO responseDTO = new CreateStudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setAge(student.getAge());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSubject(student.getSubject());
        responseDTO.setCreated(student.getCreated());
        responseDTO.setMessage("Student Created Successfully");

        return responseDTO;


    }


    public CreateStudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findByIdAndDeletedIsFalse(id);
        return mapToDTO(student);
    }

    public List<CreateStudentResponseDTO> getAllStudents() {
        List<Student> students = studentRepository.findByDeletedIsFalse();

        return students.stream()
                .map(this::mapToDTO)
                .toList();
    }

    public UpdateStudentResponseDTO updateStudent(@Valid UpdateStudentRequestDTO studentReq, Long id) {
        Student student = studentRepository.findByIdAndDeletedIsFalse(id);

        student.setName(studentReq.getName());
        student.setAge(studentReq.getAge());
        student.setRollNo(studentReq.getRollNo());
        student.setSubject(studentReq.getSubject());
        student.setDeleted(false);
        student.setUpdated(LocalDateTime.now());

        Student studentSaved = studentRepository.save(student);

        return mapToUpdateDTO(studentSaved);
    }

    private UpdateStudentResponseDTO mapToUpdateDTO(Student studentReq) {
        UpdateStudentResponseDTO student = new UpdateStudentResponseDTO();
        student.setId(studentReq.getId());
        student.setName(studentReq.getName());
        student.setAge(studentReq.getAge());
        student.setRollNo(studentReq.getRollNo());
        student.setSubject(studentReq.getSubject());
        student.setUpdated(studentReq.getUpdated());
        student.setMessage("Student Updated Successfully");
        return student;
    }

    public Boolean deleteStudent(Long id) {
        Optional<Student> student = studentRepository.findById(id);
        if(student.isPresent()) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Boolean deleteStudentSoft(Long id) {
        Student student = studentRepository.findByIdAndDeletedIsFalse(id);
        student.setDeleted(true);
        studentRepository.save(student);
        return true;
    }
}
