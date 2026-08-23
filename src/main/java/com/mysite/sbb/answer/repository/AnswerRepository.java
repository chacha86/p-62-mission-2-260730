package com.mysite.sbb.answer.repository;

import com.mysite.sbb.answer.entity.Answer;
import com.mysite.sbb.question.entity.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer,Integer> {

    //추가 기능 답변 페이징 정렬
    Page<Answer> findByQuestion(Question question, Pageable pageable);
}
