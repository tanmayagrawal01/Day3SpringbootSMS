package com.example.day3sms.Repository;

import com.example.day3sms.Model.StudentModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends MongoRepository <StudentModel,String> {

}
