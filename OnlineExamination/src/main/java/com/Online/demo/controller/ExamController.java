package com.Online.demo.controller;

import com.Online.demo.dto.ExamResultResponse;
import com.Online.demo.dto.SubmitExamRequest;
import com.Online.demo.service.ExamResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/exam")
public class ExamController {
    private final ExamResultService examResultService;
    @PostMapping("/submit")
    public ResponseEntity<ExamResultResponse> submit(@RequestBody SubmitExamRequest submitExamRequest){

        try{
            ExamResultResponse examResultResponse=examResultService.submitAnswer(submitExamRequest);
            return ResponseEntity.ok(examResultResponse);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

    }
}
