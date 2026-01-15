package com.example.quizapp.service;

import com.example.quizapp.dto.QuizQuestionDto;
import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {

    private QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public void addQuestion(QuizQuestion q) {
        quizRepository.addQuestion(q);
    }

    public List<QuizQuestionDto> getQuestions() {
        List<QuizQuestion> list = quizRepository.getAllQuestions();
        List<QuizQuestionDto> result = new ArrayList<>();

        for (QuizQuestion q : list) {
            QuizQuestionDto dto = new QuizQuestionDto();
            dto.setId(q.getId());
            dto.setQuestion(q.getQuestion());
            dto.setOptions(List.of(
                    q.getOptionA(),
                    q.getOptionB(),
                    q.getOptionC(),
                    q.getOptionD()
            ));
            result.add(dto);
        }
        return result;
    }

    public Map<String, Integer> submitQuiz(Map<Integer, String> answers) {
        int score = 0;
        int total = answers.size();

        for (Integer id : answers.keySet()) {
            QuizQuestion q = quizRepository.getById(id);
            if (q.getCorrectOption().equalsIgnoreCase(answers.get(id))) {
                score++;
            }
        }

        Map<String, Integer> map = new HashMap<>();
        map.put("score", score);
        map.put("total", total);
        return map;
    }
}
