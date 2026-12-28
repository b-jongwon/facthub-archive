# FactHub — AI 팩트체크 커뮤니티

- 활동 ID: ACT-007
- 분류: 개인 프로토타입·풀스택 개발
- 기간: 2026-06 종합/텀 프로젝트 보고서 검토, 2026-07-25 대화, 07-28~31 Git
- 상태: 서비스 소스·CI 구성 확인, 운영 상태 미확인
- 본인 역할·공동 작업: 개인 저장소. 본인 명의 12/12 커밋 확인. 사용자 요구와 AI 개발 도구를 활용한 구현 분담은 추가 확인.
- 기술 스택: Java 21, Spring Boot, Spring Security, JPA, MySQL, Flyway, React/TypeScript/Vite, TanStack Query, Axios, Google Gemini, Docker Compose, Nginx, GitHub Actions, EC2 배포 구성

## 문제와 프로젝트 목적

커뮤니티 게시글의 핵심 주장을 AI와 공개 출처로 분석해 근거, 출처, 신뢰도를 함께 보는 팩트체크 서비스 프로토타입 구현.

## 의사결정과 작업 흐름

1. 2026-06-02 텀 프로젝트 보고서 관련 대화에서 FactHub의 JUnit5/Spring Boot Test/TestRestTemplate 기반 TC01~TC12 회원가입·로그인·게시글·댓글·AI분석·북마크·신고·관리자 처리 테스트 설계 및 보고서 캡처 구조를 검토. 당시 보고서 종료 코드 0 언급은 있으나 실행 캡처·원 PDF를 확보하지 못해 별도 검증 대상. 2025년 중립 토론 플랫폼 기획(ACT-013)과 문제 영역 연관, 같은 프로젝트의 직접 계승인지는 본인 확인 필요.
2. 07/25 실서비스 구축 계획 대화에서 로컬·Docker·서버의 구성을 구분하며 설계. 07/28 백엔드 로직 작성 ae198b2 후 1차 프론트 7362f50. 먼저 서비스 핵심 데이터·API를 구축한 뒤 화면으로 연결.
3. 07/29 AI 분석 기능 프론트 9e04a2e, 필수 기능 DEA4D5C. 이메일 인증·세션 로그인, 게시글/댓글/좋아요/검색·정렬, AI 분석 이력·관리 기능을 연결.
4. 07/29 Docker 구성 24528e4, MySQL SSH 터널용 로컬 포트 a3cfa43, EC2 자동배포 CI 1b22254. 로컬 환경 차이와 배포 재현 문제를 줄이려 Compose와 검증 후 배포 흐름 추가.
5. 07/31 기능 추가·Git Actions 테스트 후 Gemini 모델 및 배포 워크플로 안정화 1e0aa91. 키/DB/메일 값은 환경으로 분리하고 운영 자동 배포는 테스트 성공 시에만 진행하는 구조(README).
6. 코드상 배포 자동화는 있으나 현재 서비스 실운영/접속 가능 여부 및 이용자 데이터는 별도 확인.

## 결과와 증빙 범위

이메일 인증, CRUD·커뮤니티 기능, Gemini 팩트체크·이력, 관리자 기능 및 Docker/Actions 배포 구성 확인. 실서비스 운영 지표·모델 판정 정확도·사용자 수는 미확인. 6월 텀 프로젝트 테스트/보고서 대화 증거를 추가 확보.

## 미확인 및 다음 검증

Gemini 분석 품질/근거 정확도 평가, 실제 배포 URL·CI 성공 이력, 서비스 운영 여부 및 직접 구현 범위 확인.

## 코드·원본 기록

- 새 아카이브: [facthub-archive](https://github.com/b-jongwon/facthub-archive)
- [b-jongwon/Post-proto](https://github.com/b-jongwon/Post-proto) → `facthub/`, 기준 커밋 `1e0aa91f88ee7f872a9371fc875957540d8e41ef` (2026-07-31)
