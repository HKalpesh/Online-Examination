package com.Online.demo.repository;

import com.Online.demo.entity.ExamResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamRepo extends JpaRepository<ExamResult, Integer> {
    List<ExamResult> findByStudent_Id(int id);
}
