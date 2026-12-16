package com.venkatesh.student_login.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.venkatesh.student_login.Student;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByUsername(String username);

}
