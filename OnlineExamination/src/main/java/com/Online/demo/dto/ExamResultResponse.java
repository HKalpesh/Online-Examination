package com.Online.demo.dto;

import lombok.Data;

import java.util.List;

@Data
public class ExamResultResponse {
    int studentId;
    int score;
    int totalQuestion;
    List<QuestionResult> details;

}
