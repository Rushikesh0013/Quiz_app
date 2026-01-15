package com.example.quizapp.controller;

import com.example.quizapp.dto.QuizQuestionDto;
import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/questions")
    public List<QuizQuestionDto> getQuestions() {
        return quizService.getQuestions();
    }

    @PostMapping("/question")
    public String addQuestion(@RequestBody QuizQuestion question) {
        quizService.addQuestion(question);
        return "Question added";
    }

    @PostMapping("/submit")
    public Map<String, Integer> submitQuiz(
            @RequestBody Map<String, Map<Integer, String>> body) {
        return quizService.submitQuiz(body.get("answers"));
    }
}
