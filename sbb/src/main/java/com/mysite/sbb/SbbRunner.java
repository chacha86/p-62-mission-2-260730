package com.mysite.sbb;

import com.mysite.sbb.answer.AnswerRepository;
import com.mysite.sbb.question.Question;
import com.mysite.sbb.question.QuestionRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Profile("dev")
public class SbbRunner implements ApplicationRunner {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Override
    @Transactional
    public void run(@NonNull ApplicationArguments args) {
//        init();
    }

    @Transactional
    void init() {
        if (questionRepository.count() > 100) return;
//
//        this.questionRepository.save(new Question(
//                "SBB가 무엇인가요?",
//                "SBB에 대해서 알고 싶어서 글을 썼습니다."
//        ));
//        Question q2 = this.questionRepository.save(new Question(
//                "스프링부트 모델 질문입니다.",
//                "id는 자동으로 생성되나요?"
//        ));
//
//        Answer a1 = new Answer(
//                "네, 자동으로 생성됩니다.",
//                q2
//        );
//        q2.addAnswer(a1);
//        this.answerRepository.save(a1);

        for (int i = 1; i <= 300; i++) {
            String subject = String.format("테스트 데이터: [%03d]", i);
            String content = "냉무";

            this.questionRepository.save(new Question(subject, content, null));
        }
    }
}
