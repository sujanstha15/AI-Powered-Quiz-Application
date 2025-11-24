package com.substring.quiz;

import com.substring.quiz.collection.Quiz;
import com.substring.quiz.repositories.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.UUID;

@SpringBootApplication
public class QuizServiceApplication implements CommandLineRunner {

	@Autowired
	private QuizRepository quizRepository;

	public static void main(String[] args) {
		SpringApplication.run(QuizServiceApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception{
//
//		Quiz quiz= Quiz.builder()
//				.id(UUID.randomUUID().toString())
//				.title("Java basic quiz")
//				.description("This is java basic quiz")
//				.maxMarks(000)
//				.timeLimit(30)
//				.createdBy("Sujan")
//				.noOfQuestions(10)
//				.imageUrl("https://google.com")
//				.live(true)
//				.passingMarks(30)
//				.build();
//
//		Quiz saved =  quizRepository.save(quiz);
//		System.out.println("Quiz saved with " + saved.getId());
	}

}
