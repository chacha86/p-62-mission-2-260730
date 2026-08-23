package com.mysite.sbb.question.controller;

import com.mysite.sbb.CommonUtil;
import com.mysite.sbb.answer.AnswerForm;
import com.mysite.sbb.answer.service.AnswerService;
import com.mysite.sbb.answer.entity.Answer;
import com.mysite.sbb.question.QuestionForm;
import com.mysite.sbb.question.entity.Question;
import com.mysite.sbb.question.service.QuestionService;
import com.mysite.sbb.user.entity.SiteUser;
import com.mysite.sbb.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

@RequestMapping("/question")
@RequiredArgsConstructor //questionRepostiory에 객체 주입
@Controller
public class QuestionController {

    private final QuestionService questionService;
    private final UserService userService;
    private final CommonUtil commonUtil;
    private final AnswerService answerService;


    @GetMapping("/list")
    public String list(
            Model model,
            @RequestParam(value="page", defaultValue = "0") int page,
            @RequestParam(value = "kw", defaultValue="") String kw
    ) {
        Page<Question> paging = this.questionService.getList(page, kw);
        model.addAttribute("paging", paging);
        model.addAttribute("kw", kw);
        return "question_list";
    }


    @GetMapping(value = "/detail/{id}")
    public String detail(
            Model model,
            @PathVariable("id") Integer id,
            AnswerForm answerForm,
            @RequestParam(value = "answerPage", defaultValue = "0") int answerPage
            ) {
        Question question = this.questionService.getQuestion(id);
        this.questionService.increaserViewContent(question); //조회수 증가
        model.addAttribute("question", question);

        // 질문 본문을 마크다운 -> HTML로 미리 변환하여 모델에 담는다
        model.addAttribute("questionContentHtml", commonUtil.markdown(question.getContent()));

        //답변 페이징 목록
        Page<Answer> answerPaging = this.answerService.getList(question, answerPage);
        model.addAttribute("answerPaging", answerPaging);

        //현재 페이지의 답변들만 마크다운 변환
        Map<Integer, String> answerContentMap = new HashMap<>();
        for (Answer answer : question.getAnswerList()) {
            answerContentMap.put(answer.getId(), commonUtil.markdown(answer.getContent()));
        }
        model.addAttribute("answerContentMap", answerContentMap);

        return "question_detail";
    }

    @PreAuthorize("isAuthenticated()") //로그인한 경우에만 실행
//해당 메서드는 로그인한 사용자만 호출 가능
    @GetMapping("/create")
    public String questionCreate(QuestionForm questionForm){
        return "question_form";
    }

    @PreAuthorize("isAuthenticated()")
//적용된 메서드가 로그아웃 상태에서 호출되면
//로그인 페이지로 강제 이동
    @PostMapping("/create")
    public String questionCreate(
            @Valid QuestionForm questionForm,
            BindingResult bindingResult,
            Principal principal) {
        if (bindingResult.hasErrors()) {
            return "question_form";
        }

        SiteUser siteUser = this.userService.getUser(principal.getName());
        this.questionService.create(questionForm.getSubject(), questionForm.getContent(), siteUser);
        return "redirect:/question/list";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String questionModify(
            QuestionForm questionForm,
            @PathVariable("id") Integer id,
            Principal principal) {

        Question question = this.questionService.getQuestion(id);
        if(!question.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"수정 권한이 없습니다");
        }

        questionForm.setSubject(question.getSubject());
        questionForm.setContent(question.getContent());
        return "question_form";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String questionModify(
            @Valid QuestionForm questionForm,
            BindingResult bindingResult,
            Principal principal,
            @PathVariable("id") Integer id) {

        if(bindingResult.hasErrors()){
            return "question_form";
        }

        Question question = this.questionService.getQuestion(id);

        if(!question.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다");
        }
        this.questionService.modify(question, questionForm.getSubject(), questionForm.getContent());
        return String.format("redirect:/question/detail/%s", id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String questionDelete(
            Principal principal,
            @PathVariable("id") Integer id
    ) {
        Question question = this.questionService.getQuestion(id);
        if(!question.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"삭제 권한이 없습니다");
        }
        this.questionService.delete(question);
        return "redirect:/";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String questionVote(
            Principal principal,
            @PathVariable("id") Integer id
    ){
        Question question = this.questionService.getQuestion(id);
        SiteUser siteUser = this.userService.getUser(principal.getName());

        this.questionService.vote(question,siteUser);
        return String.format("redirect:/question/detail/%s", id);
    }
}
