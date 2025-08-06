package com.het.quizapp.dao;


import com.het.quizapp.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionDao extends JpaRepository<Question,Integer> {


    List<Question>findByCategory(String Category)
}
