package com.raunak.QuizMicroservices.Feign;

import com.raunak.QuizMicroservices.Model.QuestionWrapper;
import com.raunak.QuizMicroservices.Model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTIONSERVICE")
public interface Quizinterface {

    @GetMapping("question/generate")
    public ResponseEntity<List<Integer>> generateQuestion(@RequestParam String  category, @RequestParam Integer numq);

    @PostMapping("question/getquestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionids);

    @PostMapping("question/calculate")
    public ResponseEntity<Integer>  CalculatorScore(@RequestBody List<Response>responses);
}
