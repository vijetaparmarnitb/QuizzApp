package com.demo.quizzapp.service;

import com.demo.quizzapp.model.Question;
import com.demo.quizzapp.dao.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try{
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch(Exception e){
            e.printStackTrace();
        }
         return new ResponseEntity<>(questionDao.findAll(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try{
         return new ResponseEntity<>(questionDao.getQuestionsByCategory(category),HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return  new ResponseEntity<>(questionDao.getQuestionsByCategory(category),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionDao.save(question);
        return new ResponseEntity<>("success",HttpStatus.CREATED);
    }

    public String deleteQuestionById(int id) {
        questionDao.deleteById(id);
        return "deleted";
    }

//    public String updateQuestionByDF(String difficultyLevel) {
//       // questionDao.save(difficultyLevel);
//        S save = questionDao.save(difficultyLevel);
//        return "Updated";
//    }
}
