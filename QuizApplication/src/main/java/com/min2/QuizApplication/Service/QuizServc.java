package com.min2.QuizApplication.Service;

import com.min2.QuizApplication.Model.Question;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface QuizServc {

    ResponseEntity<Question> saveQuestion(Question question);

    List<Question> getQuestions();

    Question getQuestionById(int id);

    ResponseEntity<List<Question>> getQbyCate(String category);

    ResponseEntity<Question> UpdateQues(Question question, int id);

    void DeleteQues(int id);
}
