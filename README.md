# BE14 점프 투 스프링부트 3장 과제 제출용

## 구현 목표 목록

* 내비게이션 바 추가
* 페이징 기능 추가
* 게시물에 번호 지정
* 답변 개수 표시
* 스프링 시큐리티 관련
* 회원 가입 기능 구현
* 로그인 & 로그아웃 기능 구현
* 글쓴이 항목 추가
* 수정 및 삭제 기능 추가
* 추천 기능 추가
* 앵커 기능 추가
* 마크다운 적용
* 검색 기능 추가
* SBB 추가 기능 구현

---

## 구현 클래스

### com.mysite.sbb.answer

* **Answer**: 답변 엔티티 클래스, 질문에 대한 답변 데이터를 저장
* **AnswerController**: 답변 생성, 수정, 삭제, 추천 등의 HTTP 요청을 처리하는 컨트롤러
* **AnswerForm**: 답변 입력 폼 데이터를 검증하기 위한 DTO 클래스
* **AnswerRepository**: 답변 엔티티의 데이터베이스 CRUD 작업을 위한 JPA 리포지토리
* **AnswerService**: 답변 관련 비즈니스 로직을 처리하는 서비스 계층

### com.mysite.sbb.question

* **Question**: 질문 엔티티 클래스, 게시글 데이터를 저장
* **QuestionController**: 질문 목록 조회, 상세 조회, 생성, 수정, 삭제, 추천 등의 HTTP 요청을 처리하는 컨트롤러
* **QuestionForm**: 질문 입력 폼 데이터를 검증하기 위한 DTO 클래스
* **QuestionRepository**: 질문 엔티티의 데이터베이스 CRUD 작업을 위한 JPA 리포지토리
* **QuestionService**: 질문 관련 비즈니스 로직 (페이징, 검색, CRUD, 추천)을 처리하는 서비스 계층

### com.mysite.sbb.user

* **SiteUser**: 사용자 엔티티 클래스, 회원 정보를 저장
* **UserController**: 회원 가입, 로그인 관련 HTTP 요청을 처리하는 컨트롤러
* **UserCreateForm**: 회원 가입 폼 데이터를 검증하기 위한 DTO 클래스
* **UserRepository**: 사용자 엔티티의 데이터베이스 CRUD 작업을 위한 JPA 리포지토리
* **UserRole**: 사용자 권한 (ADMIN, USER)을 정의하는 열거형 (Enum) 클래스
* **UserSecurityService**: Spring Security에서 사용자 인증을 처리하기 위한 UserDetailsService 구현 클래스
* **UserService**: 회원 가입 등 사용자 관련 비즈니스 로직을 처리하는 서비스 계층

### com.mysite.sbb

* **CommonUtil**: 마크다운 변환 등 공통으로 사용되는 유틸리티 메서드를 제공하는 클래스
* **DataNotFoundException**: 데이터를 찾을 수 없을 때 발생시키는 커스텀 예외 클래스
* **HelloController**: 테스트용 간단한 컨트롤러
* **HelloLombok**: Lombok 테스트용 클래스
* **MainController**: 루트 경로 ("/")를 질문 목록 페이지로 리다이렉트하는 메인 컨트롤러
* **SbbApplication**: Spring Boot 애플리케이션의 시작점이 되는 메인 클래스
* **SbbRunner**: 애플리케이션 시작 시 초기 데이터를 생성하는 CommandLineRunner 구현 클래스
* **SecurityConfig**: Spring Security 설정 (인증, 인가, 비밀번호 암호화 등)을 정의하는 클래스

---

## 구현 HTML 템플릿

* **answer_form.html**: 답변 작성 및 수정을 위한 폼 템플릿
* **form_errors.html**: 폼 검증 오류 메시지를 표시하기 위한 공통 템플릿
* **layout.html**: 모든 페이지에 공통으로 적용되는 레이아웃 템플릿 (Bootstrap, CSS, JS 포함)
* **login_form.html**: 로그인 폼 템플릿
* **navbar.html**: 네비게이션 바 템플릿 (로고, 로그인/로그아웃, 회원가입 링크 포함)
* **question_detail.html**: 질문 상세 페이지 템플릿 (질문 내용, 답변 목록, 답변 작성 폼 포함)
* **question_form.html**: 질문 작성 및 수정을 위한 폼 템플릿
* **question_list.html**: 질문 목록 페이지 템플릿 (페이징, 검색, 게시물 번호, 답변 개수 표시)
* **signup_form.html**: 회원 가입 폼 템플릿