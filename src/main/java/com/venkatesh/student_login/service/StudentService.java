package com.venkatesh.student_login.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.venkatesh.student_login.Student;
import com.venkatesh.student_login.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public String register(Student student) {

        if (studentRepository.findByUsername(student.getUsername()).isPresent()) {
            return "Username already exists!";
        }

        student.setPassword(passwordEncoder.encode(student.getPassword()));

        studentRepository.save(student);

        return "Student registered successfully!";
    }


    public String login(Student student) {

    Student existingStudent = studentRepository
            .findByUsername(student.getUsername())
            .orElse(null);

    if (existingStudent == null) {
        return "Username not found!";
    }

    boolean passwordMatch = passwordEncoder.matches(
            student.getPassword(),
            existingStudent.getPassword()
    );

    if (passwordMatch) {
        return "Login successful!";
    }

    return "Invalid password!";
}
}
