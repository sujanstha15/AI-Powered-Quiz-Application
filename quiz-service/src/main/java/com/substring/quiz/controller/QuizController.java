package com.substring.quiz.controller;

import com.substring.quiz.dto.QuizDto;
import com.substring.quiz.services.QuizService;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }
    //create quiz
    @PostMapping
    public ResponseEntity<QuizDto>  create(@RequestBody QuizDto quizDto){
        return new ResponseEntity<>(quizService.create(quizDto), HttpStatus.CREATED);
    }

    //update
    @PutMapping("/{quizId}")
    public ResponseEntity<QuizDto> update(@PathVariable String quizId, @RequestBody QuizDto quizDto){
        return new ResponseEntity<>(quizService.update(quizId, quizDto), HttpStatus.OK);
    }

    //delete
    @DeleteMapping("/{quizId}")
    public ResponseEntity<Void> delete(@PathVariable("quizId") String quizId){
        quizService.delete(quizId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    //get all
    @GetMapping
    public ResponseEntity<List<QuizDto>> finalAll(){
        return new ResponseEntity<>(quizService.findAll(), HttpStatus.OK);
    }

    //get by id
    @GetMapping("/{quizId}")
    public ResponseEntity<QuizDto> findById(@PathVariable("quizId") String quizId){
        return new ResponseEntity<>(quizService.findById(quizId), HttpStatus.OK);
    }

    //get by category
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<QuizDto>> findByCategory(@PathVariable("categoryId") String categoryId){
    return new ResponseEntity<>(quizService.findByCategory(categoryId), HttpStatus.OK);
    }




}
