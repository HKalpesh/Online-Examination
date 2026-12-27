package com.Online.demo.controller;

import com.Online.demo.dto.LoginRequest;
import com.Online.demo.dto.RegistrationRequest;
import com.Online.demo.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/adminRegi")
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/adminSignin")
    public ResponseEntity<String > adminLogin(@RequestBody LoginRequest loginRequest){

        try{
            String ret= adminService.adminSignIn(loginRequest);
            return ResponseEntity.ok(ret);
        }
        catch(IllegalArgumentException e){

            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PostMapping("/adminSignUp")
    public ResponseEntity<String> adminRegistration(@RequestBody RegistrationRequest registrationRequest){
        try {
            String ret= adminService.adminSignUp(registrationRequest);
            return ResponseEntity.ok(ret);
        }
        catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}

