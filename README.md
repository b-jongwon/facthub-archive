# FactHub 팩트체크 커뮤니티 프로토타입

개인 활동 정리를 위한 2026-12-28 코드 스냅샷입니다. 팀 프로젝트는 기존 출처 및 기여를 그대로 존중합니다.

[프로젝트 목적·개발 흐름·기술 선택·평가 근거](PROJECT_HISTORY.md)

## 원본 소스 및 기준 커밋

- `facthub/` — [b-jongwon/Post-proto](https://github.com/b-jongwon/Post-proto), `1e0aa91f88ee` (2026-07-31)

## 이어서 작업하기

- 각 하위 폴더의 기존 README 및 소스/테스트를 먼저 확인합니다. `SOURCES.json`에 기준 저장소와 커밋이 있습니다.
- 원본 저장소 이력, 인증정보, 실제 사용자/건강 데이터, 데이터셋·모델 가중치, 오디오/영상, 빌드 캐시를 복제하지 않았습니다. 필요한 자료는 원래 사용 권한을 확인한 후 별도로 확보합니다.
- 기존 자동 배포 워크플로는 `archived-ci/`에 보관했습니다. 새 저장소 생성이나 push로 팀 서비스에 배포되지 않도록 했습니다.
- Jupyter 실행 출력·첨부 이미지는 제거하고 코드/마크다운 셀을 보존했습니다.
- 실제 구동 테스트는 이 아카이브 생성 시 새로 수행하지 않았습니다. 기존 문서에 있는 평가 결과와 검증 상태를 확인하세요.
- 새 PC에서 발견한 파일은 원래 출처 ID와 커밋을 대조하고 변경분을 별도 커밋으로 기록하세요.

## 사본 준비 결과

- facthub: excluded / non-source or unsupported asset — 1개
- facthub: included / snapshot — 214개
- facthub: relocated / archived CI definition; not executed in new repository — 1개


## 2026-12-29 · 개발 기록 보완
[검증 결과와 보관 범위](DESKTOP.md) · [출처](DESKTOP_SOURCES.json)


## 수업용 MVC 버전과 개인 서비스의 차이

[초기 Spring MVC 코드](desktop/mvc/README.md)는 분석 도구를 아직 연결하지 않은 단계에서 사용자 요청과 분석 결과 저장을 따로 검증한 사본이다. 가입과 로그인, 게시글과 댓글, 모의 분석, 저장, 신고 처리까지 [12개 테스트](desktop/mvc/TEST_RESULTS.md)를 실행해 모두 통과했다. 이 폴더에서 mvn test로 확인할 수 있다.

수업 이후 개인 프로젝트로 확장하면서 영속 저장과 외부 분석으로 범위를 넓혔다. 분석 제공자가 오류를 반환했을 때 실패 상태를 남기는 문제와 인증 과정이 중요해졌다. 두 버전의 시험 결과는 독립적으로 관리한다.
