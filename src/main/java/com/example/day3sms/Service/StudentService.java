package com.example.day3sms.Service;

import com.example.day3sms.Model.StudentModel;
import com.example.day3sms.Repository.StudentRepository;
import com.example.day3sms.dto.StudentRequestDto;
import com.example.day3sms.dto.StudentResponseDto;
import com.example.day3sms.exception.StudentNotFound;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }


    //create
    public StudentResponseDto addStudent(StudentRequestDto dto){

        StudentModel student=new StudentModel();
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setEmail(dto.getEmail());
        StudentModel saved=repository.save(student);
        return new StudentResponseDto(saved.getId(),saved.getName(),saved.getAge(),saved.getEmail());
    }
    //display students
    public List<StudentModel> getStudent(){
        return repository.findAll();
    }
    //update
    public StudentModel updateStudent(String id, StudentModel student){
        StudentModel existingstudent=repository.findById(id).orElseThrow(()-> new RuntimeException("No Student found"));
        existingstudent.setName(student.getName());
        existingstudent.setAge(student.getAge());
        existingstudent.setEmail(student.getEmail());
        return repository.save(existingstudent);
    }

    public void deletestudent(String id){
        StudentModel existing=repository.findById(id).orElseThrow(()-> new StudentNotFound("No Student found"));
        repository.delete(existing);
    }
}