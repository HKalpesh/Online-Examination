package com.Online.demo.repository;

import com.Online.demo.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepo extends JpaRepository<Question,Integer> {
//    boolean findById(int id);
}
