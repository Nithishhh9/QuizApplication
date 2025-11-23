package com.min2.QuizApplication.Controller;

import com.min2.QuizApplication.Model.Question;
import com.min2.QuizApplication.Service.QuizServc;
import com.min2.QuizApplication.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizServc quizService;

    @RequestMapping("/")
    public String Welcome() {
        return "Welcome to Quiz Application";
    }

    @PostMapping("/save")
    public ResponseEntity<Question> SaveQuestion(@RequestBody Question question) {
        return quizService.saveQuestion(question);
    }

    @GetMapping("/questions")
    public List<Question> GetQuestion() {
        return quizService.getQuestions();
    }

    @GetMapping("/question/{Id}")
    public Question GetQuestionById(@PathVariable int Id) {
        return quizService.getQuestionById(Id);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQByCate(@PathVariable String category) {
        return quizService.getQbyCate(category);
    }

    @PutMapping("/update/{Id}")
    public ResponseEntity<Question> UpdateQuestion(@RequestBody Question question, @PathVariable int Id) {
        return quizService.UpdateQues(question, Id);
    }

    @DeleteMapping("/delete/{Id}")
    public  ResponseEntity<?> DeleteQuestion(@PathVariable int Id) {
        Question q=quizService.getQuestionById(Id);

        if(q!=null){
            quizService.DeleteQues(Id);
            return new ResponseEntity<>("Deleted Sucessfully",HttpStatus.OK);
        }
        else{
            return new  ResponseEntity<>("Product Not Found",HttpStatus.NOT_FOUND);
        }
    }


}