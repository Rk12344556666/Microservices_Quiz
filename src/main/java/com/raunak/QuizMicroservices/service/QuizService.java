package com.raunak.QuizMicroservices.service;


import com.raunak.QuizMicroservices.Dao.QuizDao;
import com.raunak.QuizMicroservices.Feign.Quizinterface;
import com.raunak.QuizMicroservices.Model.Question;
import com.raunak.QuizMicroservices.Model.QuestionWrapper;
import com.raunak.QuizMicroservices.Model.Quiz;
import com.raunak.QuizMicroservices.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;
@Autowired
Quizinterface quizinterface;

    public ResponseEntity<String> createQuiz(String category, Integer numQ, String title) {
     List<Integer> questions =quizinterface.generateQuestion(category,numQ).getBody();
   Quiz quiz=new Quiz();
   quiz.setTitle(title);
   quiz.setQuestionsID(questions);
   quizDao.save(quiz);
        return new ResponseEntity<>("Quiz created sucessfully", HttpStatus.CREATED);
    }


    public ResponseEntity<List<QuestionWrapper>> getQuizquestion(Integer id) {
      Quiz quiz=quizDao.findById(id).get();

      List<Integer>questionsId=quiz.getQuestionsID();

     List<QuestionWrapper> querstions=quizinterface.getQuestionFromId(questionsId).getBody();


        return new ResponseEntity<>(querstions, HttpStatus.OK);

    }

    public ResponseEntity<Integer> calculateQuizScore(Integer id, List<Response> response) {
         ResponseEntity<Integer>score = quizinterface.CalculatorScore(response);

        return score;

    }
}
