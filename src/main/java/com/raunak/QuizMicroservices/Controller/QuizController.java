package com.raunak.QuizMicroservices.Controller;


import com.raunak.QuizMicroservices.Model.QuestionWrapper;
import com.raunak.QuizMicroservices.Model.QuizDto;
import com.raunak.QuizMicroservices.Model.Response;
import com.raunak.QuizMicroservices.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
   @Autowired
   QuizService quizService;

   @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto){

        return quizService.createQuiz(quizDto.getCategory(),quizDto.getNumQ(),quizDto.getTitle());


    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getquizquestion(@PathVariable  Integer id){
  return quizService.getQuizquestion(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer>quizscore(@PathVariable  Integer id,@RequestBody List<Response> response){

      return  quizService.calculateQuizScore(id,response);


    }
}
