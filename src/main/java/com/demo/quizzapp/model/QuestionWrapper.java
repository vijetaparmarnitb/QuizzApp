package com.demo.quizzapp.model;

import lombok.Data;

@Data
public class QuestionWrapper {
    private int id;
    private String questionTitle;
    private String option1;
    private String option2;
    private String option3;
    private String options4;

    public QuestionWrapper(int id,String questionTitle, String option1, String option2, String option3, String options4) {
        this.questionTitle = questionTitle;
        this.id = id;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.options4 = options4;
    }
}
