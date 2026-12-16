package com.venkatesh.student_login.controller;

import org.springframework.web.bind.annotation.*;

import com.venkatesh.student_login.Student;
import com.venkatesh.student_login.service.StudentService;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public String register(@RequestBody Student student) {
        return studentService.register(student);
    }

    @PostMapping("/login")
public String login(@RequestBody Student student) {
    return studentService.login(student);
}
}
