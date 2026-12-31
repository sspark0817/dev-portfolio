# Mini Kiosk · 주문 입력 검증과 팀 협업

Java 콘솔 키오스크의 주문 모듈을 팀으로 개발했습니다. 제 계정에서 올린 PR 9건이 병합됐습니다. 여기서는 입력 범위 검증과 안내 문구를 바꾼 이력을 중심으로 소개합니다.

## 메뉴가 4개일 때 5번을 누르면

1. [#19](https://github.com/esae-dev/oss-team-project/pull/19/files)에서 메뉴 개수를 받아 1보다 작거나 마지막 번호보다 큰 입력을 거절했습니다.
2. 기존 오류 문구만으로는 어떤 번호를 다시 입력해야 하는지 알 수 없었습니다. [#41](https://github.com/esae-dev/oss-team-project/pull/41/files)에서 현재 메뉴 개수에 맞춰 허용 범위를 표시했습니다.
3. 음료 선택은 [#29](https://github.com/esae-dev/oss-team-project/pull/29/files)의 Option에 두고, [#30](https://github.com/esae-dev/oss-team-project/pull/30/files)에서 음식과 음료를 구분하는 Category를 도입했습니다.

그 밖의 병합 기록은 [메뉴](https://github.com/esae-dev/oss-team-project/pull/11), [주문 필드](https://github.com/esae-dev/oss-team-project/pull/17), [주문 추가](https://github.com/esae-dev/oss-team-project/pull/18), [종료 안내](https://github.com/esae-dev/oss-team-project/pull/39), [영수증](https://github.com/esae-dev/oss-team-project/pull/40)에서 확인할 수 있습니다.

## 다시 검증한 내용

포트폴리오 정리 과정에서 [독립 실행 검사](KioskChecks.java)를 추가했습니다. 원 프로젝트의 당시 테스트 이력과 구분합니다.

| 검사 | 결과 |
|---|---|
| 메뉴 4개에서 0·5 거부, 1·4 허용 | 4/4 |
| 잘못 입력하면 1번부터 4번까지 표시 | 1/1 |
| 선택값 1·2·3을 HOT·ICED·INVALID로 처리 | 3/3 |

OpenJDK 21에서 총 8개를 확인했습니다. 결제·전체 주문 흐름이나 실제 입력 실수 감소는 검증 범위에 포함하지 않았습니다.

### 재현

[확인한 팀 저장소 버전](https://github.com/esae-dev/oss-team-project/tree/8eefd7fdfe86c19d8992e287d2b9e8a276dbcc80)의 InputCheck.java와 Option.java를 KioskChecks.java 옆에 놓고 JDK 21에서 실행합니다.

```bash
javac -encoding UTF-8 InputCheck.java Option.java KioskChecks.java
java KioskChecks
```

다음 개선 과제는 입력값 판정과 콘솔 출력을 분리해 출력 캡처 없이 규칙을 검증할 수 있게 만드는 것입니다.
