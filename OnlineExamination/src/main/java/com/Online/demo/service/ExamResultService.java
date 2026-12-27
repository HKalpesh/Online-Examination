package com.Online.demo.service;

import com.Online.demo.dto.ExamResultResponse;
import com.Online.demo.dto.QuestionResult;
import com.Online.demo.dto.SubmitExamRequest;
import com.Online.demo.entity.ExamResult;
import com.Online.demo.entity.Question;
import com.Online.demo.entity.Student;
import com.Online.demo.repository.ExamRepo;
import com.Online.demo.repository.QuestionRepo;
import com.Online.demo.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor

public class ExamResultService {

    private final QuestionRepo questionRepo;
    private final StudentRepo studentRepo;
    private final ExamRepo examRepo;
    public ExamResultResponse submitAnswer(SubmitExamRequest submitExamRequest){
        Student student=studentRepo.findById(submitExamRequest.getStudentId())
                .orElseThrow(()-> new IllegalArgumentException("Id not found"));

        int score =0;
        List<QuestionResult> questionResults=new ArrayList<>();
        for(Map.Entry<Integer,String> entry:submitExamRequest.getAnswer().entrySet()){

            Question question= questionRepo.findById(entry.getKey())
                    .orElseThrow(()-> new IllegalArgumentException("no question found"));
            if(entry.getValue().equals(question.getCorrectAnswer())){
                score++;
            }
            QuestionResult questionResult=new QuestionResult();
            questionResult.setQuestionId(entry.getKey());
            questionResult.setStudentAnswer(entry.getValue());
            questionResult.setCorrectAnswer(question.getCorrectAnswer());
            questionResults.add(questionResult);

        }
        int totalQuestion=submitExamRequest.getAnswer().size();
        ExamResult examResult=new ExamResult();
        examResult.setStudent(student);
        examResult.setScore(score);
        examResult.setTotalMarks(totalQuestion);
        examRepo.save(examResult);

        ExamResultResponse response = new ExamResultResponse();
        response.setStudentId(student.getId());
        response.setScore(score);
        response.setTotalQuestion(totalQuestion);
        response.setDetails(questionResults);
        return response;
    }
}
