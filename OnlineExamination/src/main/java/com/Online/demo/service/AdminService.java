package com.Online.demo.service;

import com.Online.demo.dto.LoginRequest;
import com.Online.demo.dto.RegistrationRequest;
import com.Online.demo.entity.Admin;
import com.Online.demo.repository.AdminRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepo adminRepo;
    public String adminSignUp(RegistrationRequest registrationRequest){
        if(adminRepo.existsByEmail(registrationRequest.getEmail())){
            throw new IllegalArgumentException("email already exist please login ");
        }
        Admin admin =new Admin();
        admin.setName(registrationRequest.getName());
        admin.setEmail(registrationRequest.getEmail());
        admin.setPassword(registrationRequest.getPassword());
        adminRepo.save(admin);
        return "register successfully";
    }

    public String adminSignIn(LoginRequest loginRequest){

        if(!adminRepo.existsByEmail(loginRequest.getEmail())){
            throw new IllegalArgumentException("user not exist");
        }
        Admin admin =adminRepo.findByEmail(loginRequest.getEmail());

        if(!admin.getPassword().equals(loginRequest.getPassword())){
            throw new IllegalArgumentException(" password dont match ");
        }

        return "login successfully";
    }
}
