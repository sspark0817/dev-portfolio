# Kingdom Clicker · 전투와 메뉴 입력 분리

[개인 웹 게임 저장소](https://github.com/sspark0817/kingdom-clicker) · HTML, CSS, JavaScript

전투 영역 안에서 공격과 스테이지 선택을 모두 처리합니다. 같은 영역에서 버튼을 눌렀을 때 공격까지 실행되지 않게 구분해야 합니다.

[이벤트 변경 커밋](https://github.com/sspark0817/kingdom-clicker/commit/a4221e18bf0fe10bba584d5c8c42c1980d202060)에서 전투 카드의 입력 시점을 click에서 pointerdown으로 바꿨습니다. [현재 핸들러](https://github.com/sspark0817/kingdom-clicker/blob/16c39d972d3f697598d85743908e6ecdc3dca17c/script.js#L157-L167)는 버튼 자체와 스테이지 선택 영역의 하위 요소에서 조기 반환합니다. 이 제외 조건은 당시 커밋 전에도 존재했습니다.

## 확인한 결과

[재현 스크립트](check-input.cjs)에서 해당 버전의 이벤트 처리 부분만 분리해 가짜 입력을 전달했습니다. 전투 영역은 공격 1회, 버튼과 스테이지 선택 영역의 자식은 각각 0회였습니다. 세 조건이 모두 통과했습니다.

해당 버전의 script.js를 검토한 뒤 그 파일과 검사 파일을 같은 폴더에 두고 Node.js에서 실행합니다. 검사 파일은 지정한 스크립트의 이벤트 부분을 읽어 실행합니다.

```bash
node check-input.cjs script.js
```

이 검사는 실제 터치 지연이나 클릭 인식률을 측정하지 않습니다. 스테이지 영역 밖 버튼 내부의 아이콘을 눌렀을 때에는 대상이 BUTTON이 아닐 수 있어 실제 DOM에서 추가 확인이 필요합니다.

[저장 로직](https://github.com/sspark0817/kingdom-clicker/blob/16c39d972d3f697598d85743908e6ecdc3dca17c/script.js#L763-L781)은 수동 저장과 자동 저장에 서로 다른 localStorage 키를 씁니다. 다음 검증 대상으로 손상된 저장 데이터 복구를 선정했습니다.
