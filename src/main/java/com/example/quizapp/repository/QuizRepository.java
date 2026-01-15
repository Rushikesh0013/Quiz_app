package com.example.quizapp.repository;

import com.example.quizapp.model.QuizQuestion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class QuizRepository {

    private JdbcTemplate jdbcTemplate;

    public QuizRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void addQuestion(QuizQuestion q) {
        String sql = "INSERT INTO quiz_question VALUES (NULL,?,?,?,?,?,?)";
        jdbcTemplate.update(
                sql,
                q.getQuestion(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD(),
                q.getCorrectOption()
        );
    }

    public List<QuizQuestion> getAllQuestions() {
        String sql = "SELECT * FROM quiz_question";
        return jdbcTemplate.query(sql, (rs, i) -> {
            QuizQuestion q = new QuizQuestion();
            q.setId(rs.getInt("id"));
            q.setQuestion(rs.getString("question"));
            q.setOptionA(rs.getString("option_a"));
            q.setOptionB(rs.getString("option_b"));
            q.setOptionC(rs.getString("option_c"));
            q.setOptionD(rs.getString("option_d"));
            q.setCorrectOption(rs.getString("correct_option"));
            return q;
        });
    }

    public QuizQuestion getById(int id) {
        String sql = "SELECT * FROM quiz_question WHERE id=?";
        return jdbcTemplate.queryForObject(sql, (rs, i) -> {
            QuizQuestion q = new QuizQuestion();
            q.setId(rs.getInt("id"));
            q.setQuestion(rs.getString("question"));
            q.setOptionA(rs.getString("option_a"));
            q.setOptionB(rs.getString("option_b"));
            q.setOptionC(rs.getString("option_c"));
            q.setOptionD(rs.getString("option_d"));
            q.setCorrectOption(rs.getString("correct_option"));
            return q;
        }, id);
    }
}
