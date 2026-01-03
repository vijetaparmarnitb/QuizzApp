package com.demo.quizzapp.service;

import com.demo.quizzapp.dao.QuestionDao;
import com.demo.quizzapp.dao.QuizDao;
import com.demo.quizzapp.model.Question;
import com.demo.quizzapp.model.QuestionWrapper;
import com.demo.quizzapp.model.Quiz;
import com.demo.quizzapp.model.Response;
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
    QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> question= questionDao.findRandomQuestionByCategory(category,numQ);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestion(question);
        quizDao.save(quiz);
        return new ResponseEntity<>("Success..Greate Job", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
        Optional<Quiz> quiz= quizDao.findById(id);
        List<Question> questionsFromDb = quiz.get().getQuestion();
        List<QuestionWrapper> questionForUser= new ArrayList<>();
        for(Question q : questionsFromDb){
            QuestionWrapper qw= new QuestionWrapper(q.getId(), q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOptions4());
            questionForUser.add(qw);
        }
        return new ResponseEntity<>(questionForUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(int id, List<Response> responses) {
        Optional<Quiz> quiz=quizDao.findById(id);
        List<Question> questions= quiz.get().getQuestion();
        int  result=0;
        int i=0;
        for(Response response: responses){
            if(response.getResponse().equals(questions.get(i).getRightAnswer()))
                result++;
            i++;
        }
        return new ResponseEntity<>(result,HttpStatus.OK);
    }
}
