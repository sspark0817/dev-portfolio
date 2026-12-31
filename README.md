# 박수성 · 개발 포트폴리오

Java로 주문 입력을 검증하고, JavaScript로 웹 게임의 사용자 입력을 처리했습니다. 현재는 한글 악보의 코드 위치를 계산하고 초성으로 곡을 찾는 Android 앱 MyGuitar를 개발하고 있습니다.

[GitHub](https://github.com/sspark0817)　·　[Java 협업](cases/kiosk/)　·　[웹 게임](cases/clicker/)　·　[Android 개발](cases/myguitar/)

## 프로젝트

| 프로젝트 | 해결하려는 문제 | 내 역할과 확인 가능한 근거 |
|---|---|---|
| [Mini Kiosk](cases/kiosk/) · 팀 | 유효한 메뉴 번호를 어떻게 알려줄까? | Java 주문 모듈 구현과 유지보수. [범위 검사](https://github.com/esae-dev/oss-team-project/pull/19/files)부터 [오류 안내 개선](https://github.com/esae-dev/oss-team-project/pull/41/files)까지 본인 계정 PR 9건 병합 |
| [Kingdom Clicker](cases/clicker/) · 개인 | 전투 영역을 누를 때 공격과 메뉴 조작을 어떻게 구분할까? | JavaScript 전투 카드 이벤트 처리. [변경 이력](https://github.com/sspark0817/kingdom-clicker/commit/a4221e18bf0fe10bba584d5c8c42c1980d202060)과 [입력 경로 검사](cases/clicker/check-input.cjs) |
| [MyGuitar](cases/myguitar/) · 개발 중 | 한글 악보를 확대해도 코드와 가사를 함께 표시하려면? | Kotlin·Compose로 코드 위치 미리보기와 초성 검색 구현. 320~1280dp 모의 창과 Room 재개방 등 자동 테스트 16건 통과 |

## 먼저 볼 사례 · 입력 오류를 고칠 수 있는 안내

메뉴가 네 개인데 5번을 입력하면 어떤 메시지를 보여줘야 할까요? Mini Kiosk에서 잘못된 번호라는 안내에 **현재 선택 가능한 범위**를 추가했습니다. 메뉴 개수가 달라져도 코드에 고정된 숫자를 다시 입력할 필요가 없습니다.

[코드 변경 비교](https://github.com/esae-dev/oss-team-project/pull/41/files) · [경계값과 옵션 검증 8건](cases/kiosk/KioskChecks.java)

## 검증 범위

키오스크 검사 8건과 웹 게임 이벤트 분기 3건은 포트폴리오를 정리하며 추가한 재현 검사입니다. 프로젝트별 문서에 확인한 코드 버전, 실행 방법과 아직 검증하지 않은 부분을 적었습니다. 사용자 성과와 테스트 통과 건수를 구분했습니다.

AI를 활용해 기존 PR과 코드를 정리하고 재현 검사, MyGuitar 시안, 앱 초기 구현과 테스트·문서를 작성했습니다. 과거 프로젝트의 작업 근거는 당시 커밋과 PR로 연결했습니다.
