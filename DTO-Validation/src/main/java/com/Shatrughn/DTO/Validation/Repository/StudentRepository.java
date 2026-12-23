package com.Shatrughn.DTO.Validation.Repository;

import com.Shatrughn.DTO.Validation.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

    List<Student> findByDeletedIsFalse();

    Student findByIdAndDeletedIsFalse(Long id);
}
