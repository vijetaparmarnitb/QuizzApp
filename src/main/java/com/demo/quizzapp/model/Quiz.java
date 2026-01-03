package com.demo.quizzapp.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Quiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private  String title;

    @ManyToMany
    private List<Question> question;

    //primary key
    //title
    //questions
}
