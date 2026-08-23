package com.back.p62mission1260730;

import com.back.p62mission1260730.answer.Answer;
import com.back.p62mission1260730.answer.AnswerRepository;
import com.back.p62mission1260730.question.Question;
import com.back.p62mission1260730.question.QuestionRepository;
import com.back.p62mission1260730.question.QuestionService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class P62Mission1260730ApplicationTests {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private AnswerRepository answerRepository;

    @Test
    @DisplayName("대량 데이터")
    void t0() {
        for (int i = 1; i <= 300; i++) {
            String subject = String.format("테스트 데이터입니다:[%03d]", i);
            String content = "내용무";
            this.questionService.create(subject, content, null);
        }
    }

    @Test
    @DisplayName("질문 데이터 저장하기")
    void t1() {
        Question q1 = new Question();
        q1.setSubject("sbb가 무엇인가요?");
        q1.setContent("sbb에 대해서 알고 싶습니다.");
        q1.setCreateDate(LocalDateTime.now());
        this.questionRepository.save(q1);  // 첫번째 질문 저장

        Question q2 = new Question();
        q2.setSubject("스프링부트 모델 질문입니다.");
        q2.setContent("id는 자동으로 생성되나요?");
        q2.setCreateDate(LocalDateTime.now());
        this.questionRepository.save(q2);  // 두번째 질문 저장
    }

    @Test
    @DisplayName("findAll 메서드")
    void t2() {
        List<Question> all = this.questionRepository.findAll();

        assertEquals(2, all.size());

        Question q= all.get(0);
        assertEquals("sbb가 무엇인가요?", q.getSubject());
    }

    @Test
    @DisplayName("findById 메서드")
    void t3() {
        Optional<Question> oq = this.questionRepository.findById(1);

        if(oq.isPresent()){
            Question q = oq.get();
            assertEquals("sbb가 무엇인가요?", q.getSubject());
        }
    }

    @Test
    @DisplayName("findBySubject 메서드")
    void t4() {
        Question q= this.questionRepository.findBySubject("sbb가 무엇인가요?");

        assertEquals(1, q.getId());
    }

    @Test
    @DisplayName("findBySubjectAndContent 메서드")
    void t5() {
        Question q= this.questionRepository.findBySubjectAndContent("sbb가 무엇인가요?","sbb에 대해서 알고 싶습니다.");

        assertEquals(1, q.getId());
    }

    @Test
    @DisplayName("findBySubjectLike 메서드")
    void t6() {
        List<Question> qList= this.questionRepository.findBySubjectLike("sbb가 무엇인가요?");
        Question q = qList.get(0);

        assertEquals(1, q.getId());
    }

    @Test
    @DisplayName("질문 데이터 수정하기")
    void t7() {
        Optional<Question> oq = this.questionRepository.findById(1);

        assertTrue(oq.isPresent());
        Question q = oq.get();
        q.setSubject("수정된 제목");
        this.questionRepository.save(q);
    }

    @Test
    @DisplayName("질문 데이터 삭제하기")
    void t8() {
        assertEquals(2, this.questionRepository.count());
        Optional<Question> oq = this.questionRepository.findById(1);
        assertTrue(oq.isPresent());
        Question q = oq.get();
        this.questionRepository.delete(q);
        assertEquals(1, this.questionRepository.count());
    }

    @Test
    @DisplayName("답변 데이터 저장하기")
    void t9() {
        Optional<Question> oq = this.questionRepository.findById(2);
        assertTrue(oq.isPresent());
        Question q = oq.get();

        Answer a = new Answer();
        a.setContent("네 자동으로 생성됩니다.");
        a.setQuestion(q);
        a.setCreateDate(LocalDateTime.now());

        this.answerRepository.save(a);
    }

    @Test
    @DisplayName("답변 데이터 조회하기")
    void t10() {
        Optional<Answer> oa = this.answerRepository.findById(1);

        assertTrue(oa.isPresent());
        Answer a = oa.get();
        assertEquals(2, a.getQuestion().getId());
    }

    @Transactional
    @Test
    @DisplayName("질문 데이터를 통해 답변 데이터 찾기")
    void t11() {
        Optional<Question> oq = this.questionRepository.findById(2);
        assertTrue(oq.isPresent());
        Question q = oq.get();

        List<Answer> answerList = q.getAnswerList();

        assertEquals(1, answerList.size());
        assertEquals("네 자동으로 생성됩니다.", answerList.get(0).getContent());
    }
}
