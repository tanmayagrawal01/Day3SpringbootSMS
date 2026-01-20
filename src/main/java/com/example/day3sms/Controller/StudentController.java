package com.example.day3sms.Controller;

import com.example.day3sms.Model.StudentModel;
import com.example.day3sms.Repository.StudentRepository;
import com.example.day3sms.Service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service=service;
    }
    @PostMapping("/add-student")
    public StudentModel addStudent(@RequestBody StudentModel student){
        return service.addStudent(student);
    }
    @GetMapping("/student")
    public String getstudent() {
        return "hello";
    }
}