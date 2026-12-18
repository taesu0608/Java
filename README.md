# Java Lab

Java 개념 실험, 알고리즘 구현, 코딩테스트 풀이를 모아두는 개인 실험 저장소.

## 1. 구조

```
src/
├─ concept/            Java 언어 개념 실험
│  ├─ basic/           foreach, iterator, regex, literal, enum, String
│  ├─ keyword/         final, record, 예약어 vs 키워드
│  ├─ oop/             상속·다운캐스팅, 중첩/익명 클래스, 함수형 인터페이스
│  ├─ generics/
│  ├─ exception/
│  ├─ copy/            얕은/깊은/방어적 복사
│  ├─ concurrency/     스레드, volatile, interrupt, synchronized 락 실험
│  └─ network/         채팅 서버
├─ library/            표준 라이브러리 (collections, optional, stream, lang)
├─ designpattern/
│  └─ proxy/           employee(정적 프록시), dynamic(JDK 동적 프록시)
├─ algorithm/
│  ├─ sorting/
│  ├─ graph/           BFS, Dijkstra, Bellman-Ford, Floyd-Warshall, Kruskal, Union-Find
│  ├─ hash/ · tree/(TreeSet 포함) · recursion/
│  └─ BackTracking, Bitmask
└─ codingtest/
   ├─ baekjoon/        noXXXX = 문제 번호
   ├─ leetcode/
   ├─ nypc/
   └─ pasttest/        기업 기출
```

## 2. 작성 규칙

### 2-1. 넘버링
숫자 넘버링 사이 `-`로 상하관계 표현 (예: `2`, `2-1`, `2-1-1`)

### 2-2. 패키지명
소문자로 작성 (`concept.concurrency`, `codingtest.baekjoon`)

### 2-3. 설명 위치
각 멤버의 설명은 해당 scope 상단에 작성

## 3. 실행

IntelliJ에서 `src`가 소스 루트. 각 파일의 `main` 옆 ▶ 로 실행. 빌드 결과(`out/`)는 git에서 제외.
