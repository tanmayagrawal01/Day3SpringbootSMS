package com.example.day3sms.Service;

import com.example.day3sms.Model.StudentModel;
import com.example.day3sms.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    //create
    public StudentModel addStudent(StudentModel student){
        return repository.save(student);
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
        StudentModel existing=repository.findById(id).orElseThrow(()-> new RuntimeException("No Student found"));
        repository.delete(existing);
    }
}