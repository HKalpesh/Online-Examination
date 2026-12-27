package com.Online.demo.controller;

import com.Online.demo.dto.LoginRequest;
import com.Online.demo.dto.RegistrationRequest;
import com.Online.demo.entity.Student;
import com.Online.demo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")

    public ResponseEntity<String> signUp(@RequestBody RegistrationRequest registrationRequest){
        try {
            String add= authService.signUp(registrationRequest);
//            authService.signUp(registrationRequest);
            return ResponseEntity.ok(add);
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

    }
    @PostMapping("/login")
    public ResponseEntity<String> signIn(@RequestBody LoginRequest loginRequest){
        try{
            String add= authService.signIn(loginRequest);
            return ResponseEntity.ok(add);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @GetMapping("/allStudent")
    public ResponseEntity<List<Student>> getAllStudent(){

        List<Student> students=authService.getAllStudent();
        return ResponseEntity.ok(students);



    }


}
