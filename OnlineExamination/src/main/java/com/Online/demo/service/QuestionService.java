package com.Online.demo.service;

import com.Online.demo.dto.QuestionRequest;
import com.Online.demo.entity.Question;
import com.Online.demo.repository.QuestionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {
    private final QuestionRepo questionRepo;
    public String addQuestion(QuestionRequest questionRequest){
    Question question= new Question();
        question.setOptionA(questionRequest.getOptionA());
        question.setOptionB(questionRequest.getOptionB());
        question.setOptionC(questionRequest.getOptionC());
        question.setOptionD(questionRequest.getOptionD());
        question.setCorrectAnswer(questionRequest.getCorrectAnswer());
        question.setQuestionText(questionRequest.getQuestionText());

        questionRepo.save(question);


        return "question added successfully";
    }
    public List<Question> getAllQuestions(){
        // i can get the data form the repository but how to get that
    return questionRepo.findAll();
    }


    public String updateQuestion(int id,QuestionRequest questionRequest){
//        if(!questionRepo.existsById(id)){
//            throw new IllegalArgumentException("no question found ");
//        }
//
//       Question question1=questionRepo.findById(id).get();
//        inseted of above if and the get code we can simply write the below code cuase exits by already look for the id
//        so why do findby again
        Question question1 = questionRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("no question found"));
        question1.setOptionA(questionRequest.getOptionA());
        question1.setOptionB(questionRequest.getOptionB());
        question1.setOptionC(questionRequest.getOptionC());
        question1.setOptionD(questionRequest.getOptionD());
        question1.setCorrectAnswer(questionRequest.getCorrectAnswer());
        question1.setQuestionText(questionRequest.getQuestionText());
        questionRepo.save(question1);
        return "question updated successfully";
        // i need to check if the question exist first or not
        // if yes than i will update
        // i should update the question entity and save it into the dp
    }
    public String deleteQuestion(int id){
//        Question question2= questionRepo.deleteById(id)
//                .orElseThrow(()-> new IllegalArgumentException();
        if(!questionRepo.existsById(id)){
            throw new IllegalArgumentException("no id  found ");
        }
        questionRepo.deleteById(id);

    return "deleted successfully";
    }

}
