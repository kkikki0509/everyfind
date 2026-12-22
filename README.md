# Project: EveryFind

## 프로젝트 개요
- 목표: 대학생 커뮤니티 '에브리타임'에서 아이디어를 얻어, 교내 분실물과 습득물을 따로 관리하고 유사도 기반 매칭 후보를 추천하는 대학 전용 웹 애플리케이션 구현

## 기술 스택
- Backend: Java, Spring Boot, Spring MVC, Spring Security, Spring Data JPA
- Database: MySQL
- Frontend: HTML5, CSS3, JavaScript, Thymeleaf

## 회고록(상세 설명)
[회고록 보기](https://github.com/kkikki0509/Project-Retrospective/blob/2c95d1b8288a81d93178f4f1e38a6b357d531618/EveryFind%20Project.md)

## 주요 기능 및 구현
- 회원가입 및 학교 이메일 인증
  - 6자리 난수 인증번호 생성 및 검증 (실제 메일 발송 대신 콘솔 출력으로 대체, `Map`·`Set`으로 임시 상태 관리)
  - 인증된 이메일의 도메인을 추출해 `schools` 테이블과 매핑하고, 비밀번호는 해시 처리하여 저장
  - 버튼 비활성화·입력 잠금 외에 서버에서 인증 완료 여부를 재검증하고 가입 후 인증 상태 제거

- 로그인 및 접근 제어
  - Spring Security 기반 로그인·로그아웃 적용
  - 세션 기반 로그인 환경에서 CSRF 토큰을 활용해 요청의 위조 여부를 검증
  - 게시물 조회는 같은 학교 소속으로 제한하고, 수정·삭제·매칭 확정은 작성자 본인 여부 검증

- 분실물·습득물 게시판 CRUD
  - Fetch API를 활용해 등록·조회·수정·삭제 및 목록 갱신 처리

- 자동 매칭 후보 추천
  - 같은 학교의 습득물을 대상으로, 분실일이 습득일보다 늦지 않은 항목만 후보로 필터링
  - 카테고리, 장소(완전·부분 일치), 특징, 제목을 기준으로 유사도 점수 계산
  - 점수가 높은 상위 3개 후보 추천

- 매칭 확정
  - 사용자가 추천 후보 목록에서 매칭을 직접 확정하면 분실물 상태를 `LOST`에서 `FOUND`로 변경

## 주요 실행 화면

### 회원가입 및 이메일 인증
<img width="959" height="450" alt="image" src="https://github.com/user-attachments/assets/6dbf1732-8d57-45c6-8d79-287719f8fbd7" />

### 자동 매칭 후보 추천 (`LOST`)
<img width="1920" height="1032" alt="image" src="https://github.com/user-attachments/assets/9f579841-26fe-43bc-bfee-c8536c9b58b8" />

### 매칭 확정 후 상태 변경 (`FOUND`)
<img width="1920" height="1032" alt="image" src="https://github.com/user-attachments/assets/a90a6a5f-376f-4a53-82d0-279845a195c5" />


## DB 구조
| 테이블명 | 주요 컬럼 |
| --- | --- |
| `schools` | `school_id`(PK), `school_name`, `email_domain` |
| `members` | `member_id`(PK), `member_name`, `member_email`, `member_pw`, `school_id`(FK) |
| `lost_items` | `lost_item_id`(PK), `title`, `category`, `lost_place`, `lost_date`, `feature`, `current_status`, `created_at`, `member_id`(FK) | 
| `found_items` | `found_item_id`(PK), `title`, `category`, `found_place`, `found_date`, `feature`, `created_at`, `member_id`(FK) | 

## 프로젝트 상태
- 회원가입·이메일 인증, 로그인·로그아웃, 분실물·습득물 CRUD, 자동 매칭 후보 추천 및 상태 변경 등 핵심 기능을 구현한 상태입니다.
- 추후 실제 이메일 발송 기능 연동, DB 기반 인증 상태 저장 및 만료 시간 관리, 유사 단어 분석 및 AI를 활용한 매칭 정확도 개선, 인터페이스 기반 매칭 점수 계산 구조 개선, 게시글 사진 첨부 기능 추가 등을 보완할 예정입니다.
