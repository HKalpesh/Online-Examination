package com.Online.demo.dto;

import lombok.Data;

@Data
public class QuestionResult {
    int questionId;
    String studentAnswer;
    String correctAnswer;
}
