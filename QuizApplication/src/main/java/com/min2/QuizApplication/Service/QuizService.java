package com.min2.QuizApplication.Service;

import com.min2.QuizApplication.Model.Question;
import com.min2.QuizApplication.Repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class QuizService implements QuizServc{
    @Autowired
    QuizRepo quizrepo;


    public ResponseEntity<Question> saveQuestion(Question question) {
        Question q1=quizrepo.save(question);
        return new ResponseEntity<>(q1,HttpStatus.CREATED);
    }

    public List<Question> getQuestions() {
        return quizrepo.findAll();
    }

    public Question getQuestionById(int Id) {
        return quizrepo.findById(Id).orElse(null);
    }


    public ResponseEntity<List<Question>> getQbyCate(String category) {
        List<Question> q1=quizrepo.findByCategory(category);

        return new ResponseEntity<>(q1,HttpStatus.OK);
    }

    public ResponseEntity<Question> UpdateQues(Question question, int Id) {
        question.setId(Id);
        return new ResponseEntity<>(quizrepo.save(question), HttpStatus.OK);
    }


    public void DeleteQues(int Id) {
        quizrepo.deleteById(Id);
    }
}
