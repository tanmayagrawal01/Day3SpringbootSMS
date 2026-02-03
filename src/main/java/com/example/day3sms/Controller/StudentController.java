package com.example.day3sms.Controller;

import com.example.day3sms.Model.StudentModel;
//import com.example.day3sms.Repository.StudentRepository;
import com.example.day3sms.Service.StudentService;
import com.example.day3sms.dto.StudentRequestDto;
import com.example.day3sms.dto.StudentResponseDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.GetMapping;
//import java.util.List;

@RestController
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service=service;
    }
    @PostMapping("/add-student")
    public StudentResponseDto addStudent(@Valid @RequestBody StudentRequestDto student){
        return service.addStudent(student);
    }
//    @GetMapping("/student")
//    public List<StudentResponseDto> getstudent() {
//        return service.getStudent();
//    }

    @PutMapping("/updatestudent/{id}")
    public StudentModel updateStudent(@PathVariable String id,@RequestBody StudentModel student){
        return service.updateStudent(id,student);
    }
    @DeleteMapping("/deletestudent/{id}")
    public void deleteStudent(@PathVariable String id){
        service.deletestudent(id);
    }
}
