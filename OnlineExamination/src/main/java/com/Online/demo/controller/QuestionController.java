package com.Online.demo.controller;

import com.Online.demo.dto.QuestionRequest;
import com.Online.demo.entity.Question;
import com.Online.demo.repository.QuestionRepo;
import com.Online.demo.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/question")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;
    private final QuestionRepo questionRepo;
    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody QuestionRequest questionRequest) {
        try {
            String message = questionService.addQuestion(questionRequest);
            return ResponseEntity.ok(message);
        } catch (IllegalArgumentException e) {

            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }

    }
    @GetMapping("")
    public ResponseEntity<List<Question>> getAllQuestions(){

        List<Question> questions=questionService.getAllQuestions();
        return ResponseEntity.ok(questions);

    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateQuestion(@PathVariable int id, @RequestBody QuestionRequest questionRequest){
       try {
           String ret=questionService.updateQuestion(id, questionRequest);
           return ResponseEntity.ok(ret);
       }
       catch (IllegalArgumentException e){
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
       }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable int id){
        try{
            String ret= questionService.deleteQuestion(id);
            return ResponseEntity.ok(ret);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
