package com.raunak.QuizMicroservices.Model;

import lombok.Data;

@Data
public class QuizDto {

    private String category;
    private  Integer numQ;
    private String title;

}
