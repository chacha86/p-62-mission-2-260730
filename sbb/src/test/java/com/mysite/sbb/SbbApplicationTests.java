package com.mysite.sbb;

import com.mysite.sbb.answer.Answer;
import com.mysite.sbb.answer.AnswerRepository;
import com.mysite.sbb.question.Question;
import com.mysite.sbb.question.QuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class SbbApplicationTests {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    private Question q1;
    private Question q2;
    private Answer a1;

    @BeforeEach
    void setUp() {
        this.answerRepository.deleteAll();
        this.questionRepository.deleteAll();

        q1 = this.questionRepository.save(new Question(
                "SBB가 무엇인가요?",
                "SBB에 대해서 알고 싶어서 글을 썼습니다."
        ));
        q2 = this.questionRepository.save(new Question(
                "스프링부트 모델 질문입니다.",
                "id는 자동으로 생성되나요?"
        ));
        a1 = new Answer(
                "네, 자동으로 생성됩니다.",
                q2
        );
        q2.addAnswer(a1);
    }

    @Test
    @Transactional
    void testJpa() {
        Optional<Question> oq = this.questionRepository.findById(2);
        assertTrue(oq.isPresent());
        Question q = oq.get();

        List<Answer> answers = q.getAnswers();
        assertEquals(1, answers.size());
        assertEquals(a1.getContent(), answers.getFirst().getContent());
    }
}
