package com.min2.QuizApplication.Repository;

import com.min2.QuizApplication.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizRepo extends JpaRepository<Question,Integer> {

    List<Question> findByCategory(String category);


    void deleteById(int Id);
}
