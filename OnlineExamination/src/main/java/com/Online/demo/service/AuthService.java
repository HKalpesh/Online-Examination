package com.Online.demo.service;

import com.Online.demo.dto.LoginRequest;
import com.Online.demo.dto.RegistrationRequest;
import com.Online.demo.entity.Student;
import com.Online.demo.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final StudentRepo studentRepo;

    public String signIn(LoginRequest loginRequest) {
        // existBy give true or false as per the condition
        if (!studentRepo.existsByEmail(loginRequest.getEmail())) {
            throw new IllegalArgumentException("no email found");
        }
        // findBy give the full parameter as obj
        Student student=studentRepo.findByEmail(loginRequest.getEmail());
        if (!student.getPassword().equals(loginRequest.getPassword())){
            throw new IllegalArgumentException("password not match");
        }
        return "login completed";
    }

    public String signUp(RegistrationRequest registrationRequest){
        if(studentRepo.existsByEmail(registrationRequest.getEmail())){
            throw new IllegalArgumentException("email already exist");

        }
        Student student1=new Student();
        student1.setName(registrationRequest.getName());
        student1.setEmail(registrationRequest.getEmail());
        student1.setPassword(registrationRequest.getPassword());
        student1.setDepartment(registrationRequest.getDepartment());

        studentRepo.save(student1);
        return "student saved ";
    }
    public List<Student> getAllStudent(){

        return studentRepo.findAll();
    }
}