package com.Online.demo.dto;

import lombok.Data;

import java.util.Map;

@Data
public class SubmitExamRequest {
    private int studentId;
    private Map<Integer,String> answer;
}
