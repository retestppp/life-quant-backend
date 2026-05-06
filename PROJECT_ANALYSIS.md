# Life Quant Backend 프로젝트 분석

## 1. 프로젝트 개요

`life-quant`는 운동 기록, 식단 기록, 개인 신체 정보, AI 분석 기능을 제공하는 Spring Boot 백엔드 프로젝트입니다.

현재 저장소 기준으로는 백엔드가 중심이며, 프론트엔드는 `src/main/resources/templates` 안의 간단한 HTML 템플릿만 존재합니다. 별도의 React, Vue, Next.js 같은 SPA 프론트엔드 프로젝트는 이 작업공간에서는 확인되지 않았습니다.

## 2. 기술 스택

| 영역 | 사용 기술 |
| --- | --- |
| Backend | Spring Boot 3.2.5 |
| Language | Java 21 설정 |
| Build | Gradle 8.7 Wrapper |
| Persistence | MyBatis |
| Database | MariaDB, PostgreSQL 프로필 존재 |
| AI 연동 | OpenAI Chat Completions API 호출 구조 |
| View | Spring MVC Template HTML |
| Test | JUnit 5, Mockito, MockMvc, MyBatis Test |

## 3. 주요 디렉터리 구조

```text
life-quant-backend
├── build.gradle
├── settings.gradle
├── gradlew / gradlew.bat
├── src
│   ├── main
│   │   ├── java/com/example/exercise
│   │   │   ├── ExerciseAiApplication.java
│   │   │   ├── config
│   │   │   ├── controller
│   │   │   ├── mapper
│   │   │   ├── model
│   │   │   └── service
│   │   └── resources
│   │       ├── application.yml
│   │       ├── mapper
│   │       ├── mybatis
│   │       └── templates
│   └── test
│       └── java/com/example/exercise
```

## 4. 백엔드 구조

백엔드는 전형적인 Controller, Service, Mapper 구조입니다.

| 계층 | 역할 |
| --- | --- |
| Controller | HTTP API 요청 처리 |
| Service | 비즈니스 로직 처리 |
| Mapper Interface | MyBatis XML과 Java 메서드 연결 |
| Mapper XML | SQL 쿼리 정의 |
| Model | API 요청/응답 및 DB 매핑 객체 |
| Config | CORS, OpenAI RestTemplate, MyBatis 관련 설정 |

## 5. 아키텍처 구성도

```mermaid
flowchart TB
    User[사용자 / 브라우저]
    Frontend[프론트엔드 앱<br/>localhost:8080 또는 9080 예상]
    Template[Spring MVC Templates<br/>index.html / loginPage.html]

    Backend[Spring Boot Backend<br/>life-quant<br/>Port 9081]

    ExerciseController[ExerciseController<br/>/api/exercise]
    DietController[DietController<br/>/api/diet]
    PersonController[PersonInfoController<br/>/api/personInfo]
    BotController[CustomBotController<br/>/api/bot/chat]

    ExerciseService[ExerciseService]
    DietService[DietService]
    PersonService[PersonInfoService]

    ExerciseMapper[ExerciseMapper<br/>ExerciseRecord.xml]
    DietMapper[DietMapper<br/>DietRecord.xml]
    PersonMapper[PersonInfoMapper<br/>PersonInfo.xml]

    DB[(MariaDB / PostgreSQL<br/>AI_EXERCISE Schema)]
    OpenAI[OpenAI API<br/>Chat Completions]

    User --> Frontend
    User --> Template

    Frontend -->|CORS 허용| Backend
    Template --> Backend

    Backend --> ExerciseController
    Backend --> DietController
    Backend --> PersonController
    Backend --> BotController

    ExerciseController --> ExerciseService
    DietController --> DietService
    DietController --> PersonService
    PersonController --> PersonService

    ExerciseService --> ExerciseMapper
    DietService --> DietMapper
    PersonService --> PersonMapper

    ExerciseMapper --> DB
    DietMapper --> DB
    PersonMapper --> DB

    BotController -->|RestTemplate| OpenAI
```

## 6. 주요 API 목록

### 운동 기록 API

Base URL: `/api/exercise`

| Method | Path | 설명 |
| --- | --- | --- |
| GET | `/testTDD` | 테스트 문자열 반환 |
| GET | `/getExercises` | 전체 운동 기록 조회 |
| GET | `/getExercisesWithDates` | 기간별 운동 기록 조회 |
| GET | `/getExercisesListSize` | 운동 기록 개수 조회 |
| POST | `/addExerciseRecord` | 운동 기록 추가 |
| PUT | `/updateExerciseRecord` | 운동 기록 수정 |
| POST | `/deleteExerciseRecord` | 운동 기록 삭제 |

### 식단 기록 API

Base URL: `/api/diet`

| Method | Path | 설명 |
| --- | --- | --- |
| GET/ANY | `/testTDD` | 테스트 문자열 반환 |
| GET/ANY | `/getDiets` | 전체 식단 기록 조회 |
| GET/ANY | `/getDietsWithDates` | 기간별 식단 기록 조회 |
| POST | `/addDietRecord` | 식단 기록 추가 |
| PUT | `/modifyDietRecord` | 식단 기록 수정 |
| POST | `/deleteDietRecord` | 식단 기록 삭제 |
| GET/ANY | `/getDietRecordTrafficLight` | 섭취 칼로리 상태 색상 반환 |
| GET/ANY | `/getDietDateCal` | 일자별 칼로리 합계 조회 |

### 개인정보 API

Base URL: `/api/personInfo`

| Method | Path | 설명 |
| --- | --- | --- |
| GET | `/getPersonInfos` | 전체 개인정보 조회 |
| GET | `/getPersonInfosListSize` | 개인정보 개수 조회 |
| POST | `/addPersonInfo` | 개인정보 추가 |
| PUT | `/updatePersonInfo` | 개인정보 수정 |
| POST | `/deletePersonInfo` | 개인정보 삭제 |

### AI 분석 API

Base URL: `/api/bot/chat`

| Method | Path | 설명 |
| --- | --- | --- |
| GET | `/analysisExercise` | 운동 관련 프롬프트 분석 |
| GET | `/analysisDiet` | 식단 관련 프롬프트 분석 |
| GET | `/analysisPersonInfo` | 개인정보 관련 프롬프트 분석 |

## 7. 운동 기록 생성 시퀀스

```mermaid
sequenceDiagram
    autonumber
    actor Client as 클라이언트
    participant Controller as ExerciseController
    participant Service as ExerciseService
    participant Mapper as ExerciseMapper
    participant XML as ExerciseRecord.xml
    participant DB as Database

    Client->>Controller: POST /api/exercise/addExerciseRecord
    Controller->>Controller: RequestBody를 ExerciseRecord로 변환
    Controller->>Service: insertExerciseRecord(exerciseRecord)
    Service->>Mapper: insertExerciseRecord(exerciseRecord)
    Mapper->>XML: insertExerciseRecord SQL 실행
    XML->>DB: SELECT MAX(id) + 1
    DB-->>XML: 신규 id 반환
    XML->>DB: INSERT INTO exercise_record
    DB-->>XML: insert 결과 반환
    XML-->>Mapper: 처리 결과 반환
    Mapper-->>Service: 처리 결과 반환
    Service-->>Controller: 처리 결과 반환
    Controller-->>Client: exerciseRecord.id 반환
```

## 8. 식단 트래픽 라이트 조회 시퀀스

```mermaid
sequenceDiagram
    autonumber
    actor Client as 클라이언트
    participant Controller as DietController
    participant PersonService as PersonInfoService
    participant DietService as DietService
    participant PersonMapper as PersonInfoMapper
    participant DietMapper as DietMapper
    participant DB as Database

    Client->>Controller: GET /api/diet/getDietRecordTrafficLight?startDate&endDate&id
    Controller->>PersonService: getAdjsutCalory(id)
    PersonService->>PersonMapper: getPersonInfo(id)
    PersonMapper->>DB: SELECT person_info
    DB-->>PersonMapper: PersonInfo 반환
    PersonMapper-->>PersonService: PersonInfo 반환
    PersonService->>PersonService: BMR 기반 권장 칼로리 계산
    PersonService-->>Controller: adjustCalory 반환

    Controller->>DietService: getDietToTalCaloryWithDates(startDate, endDate)
    DietService->>DietMapper: getDietToTalCaloryWithDates(startDate, endDate)
    DietMapper->>DB: 기간 내 diet_cal 합계 조회
    DB-->>DietMapper: totalCalory 반환
    DietMapper-->>DietService: totalCalory 반환
    DietService-->>Controller: totalCalory 반환

    Controller->>Controller: totalCalory와 adjustCalory 비교
    Controller-->>Client: yellow / green / red 반환
```

## 9. AI 분석 요청 시퀀스

```mermaid
sequenceDiagram
    autonumber
    actor Client as 클라이언트
    participant Controller as CustomBotController
    participant Request as ChatGPTRequest
    participant RestTemplate as RestTemplate
    participant OpenAI as OpenAI Chat Completions API

    Client->>Controller: GET /api/bot/chat/analysisExercise?prompt=...
    Controller->>Request: new ChatGPTRequest(model, prompt)
    Request-->>Controller: messages 배열 생성
    Controller->>RestTemplate: postForObject(apiURL, request, ChatGPTResponse.class)
    RestTemplate->>OpenAI: POST /v1/chat/completions
    OpenAI-->>RestTemplate: ChatGPTResponse
    RestTemplate-->>Controller: ChatGPTResponse
    Controller->>Controller: choices[0].message.content 추출
    Controller-->>Client: AI 분석 결과 문자열 반환
```

## 10. 프론트엔드 분석

현재 백엔드 저장소 안에서 확인되는 프론트엔드 파일은 다음 두 개입니다.

| 파일 | 설명 |
| --- | --- |
| `src/main/resources/templates/index.html` | Bootstrap 기반 로그인 폼 |
| `src/main/resources/templates/loginPage.html` | Bootstrap 기반 로그인 폼 |

두 파일은 거의 동일하며, 실제 서비스 화면이라기보다는 Spring Security 로그인 테스트용 템플릿에 가깝습니다.

다만 `WebConfig`에서 다음 origin을 허용하고 있어 별도 프론트엔드 앱을 붙이려 한 구조로 보입니다.

```text
http://localhost:8080
http://192.168.75.111:8080
http://localhost:9080
http://192.168.75.111:9080
```

## 11. 설정 분석

### application.yml

주요 설정:

- 서버 포트: `9081`
- MyBatis mapper XML 경로: `classpath*:/mapper/*.xml`
- MariaDB 프로필: `mariadb`
- PostgreSQL 프로필: `postgres`
- OpenAI API Key: `${OPENAI_API_KEY}`
- Actuator env endpoint 노출 설정 존재

주의할 점:

- `/actuator/env` 노출은 운영 환경에서 민감 정보 노출 위험이 있습니다.
- PostgreSQL 프로필이 있지만 mapper SQL에는 MariaDB 문법이 다수 포함되어 있습니다.

## 12. 발견된 주요 이슈

### 12.1 Java 버전 불일치

`build.gradle`은 Java 21을 요구합니다.

```gradle
java {
    sourceCompatibility = '21'
}
```

하지만 현재 확인한 실행 환경은 Java 17입니다.

```text
java version "17.0.12"
```

따라서 `./gradlew.bat test` 실행 시 다음 오류로 컴파일이 실패했습니다.

```text
error: invalid source release: 21
```

해결 방법:

1. JDK 21 설치 후 `JAVA_HOME`을 JDK 21로 설정
2. 프로젝트를 Java 17 기준으로 낮출 수 있다면 `sourceCompatibility = '17'`로 변경

### 12.2 하드코딩된 API Key

`OpenAIConfig`에 하드코딩된 키가 존재합니다.

```java
private final String openAiKey2 = "...";
```

이 값은 즉시 제거하고, 이미 외부에 노출된 키라면 폐기 후 재발급하는 것이 안전합니다.

### 12.3 Actuator env 노출

`application.yml`에서 env endpoint가 노출되어 있습니다.

```yaml
management:
  endpoints:
    web:
      exposure:
        include: env
```

운영 환경에서는 민감 정보 유출 위험이 있으므로 비활성화하거나 인증을 적용해야 합니다.

### 12.4 DTO 기본 생성자 부재

`ExerciseRecord`, `DietRecord`, `PersonInfo`는 `@Builder`와 `@Data`만 사용합니다.

Jackson `@RequestBody` 역직렬화와 MyBatis result mapping을 안정적으로 처리하려면 다음 Lombok 어노테이션 추가를 권장합니다.

```java
@NoArgsConstructor
@AllArgsConstructor
```

### 12.5 DB ID 생성 방식

Mapper XML에서 `MAX(id) + 1` 방식으로 ID를 생성합니다.

```sql
SELECT COALESCE(MAX(id) + 1, 1) FROM exercise_record
```

동시 요청이 발생하면 ID 충돌 가능성이 있습니다. DB의 auto increment, sequence, identity 전략 사용을 권장합니다.

### 12.6 MariaDB와 PostgreSQL 호환성 문제

PostgreSQL 프로필이 존재하지만 SQL에는 MariaDB 함수가 포함되어 있습니다.

예:

- `IFNULL`
- `DATE_FORMAT`
- `CURDATE`
- `INTERVAL ... DAY`

PostgreSQL까지 지원하려면 DB별 mapper 분리 또는 표준 SQL/방언별 쿼리 관리가 필요합니다.

### 12.7 운동 조회 ID 매핑 오류 가능성

`ExerciseRecord.xml`에서 운동 기록 조회 시 다음처럼 `id as num`으로 조회합니다.

```sql
select
    id as num
```

하지만 Java 모델 필드는 `id`입니다. MyBatis camelCase 매핑으로도 `num`은 `id`에 들어가지 않습니다. 따라서 다음처럼 수정하는 것이 자연스럽습니다.

```sql
select
    id
```

### 12.8 테스트의 실제 DB 의존성

Mapper 테스트가 실제 DB를 사용합니다.

```java
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
```

또한 특정 데이터 개수와 특정 이름을 기대합니다. 로컬 DB 상태가 다르면 테스트가 쉽게 실패합니다.

개선 방향:

1. Testcontainers 사용
2. 테스트 전용 schema/data SQL 사용
3. H2 등 인메모리 DB 사용
4. mapper 테스트와 서비스 테스트의 역할 분리

## 13. 개선 우선순위

| 우선순위 | 작업 |
| --- | --- |
| 1 | JDK 21 환경 구성 또는 Java 17로 프로젝트 설정 변경 |
| 2 | 하드코딩된 API Key 제거 및 키 재발급 |
| 3 | Actuator env endpoint 비활성화 |
| 4 | DTO에 기본 생성자 추가 |
| 5 | `ExerciseRecord.xml`의 `id as num` 수정 |
| 6 | DB ID 생성 방식을 auto increment 또는 sequence로 변경 |
| 7 | MariaDB/PostgreSQL 중 실제 대상 DB 확정 |
| 8 | 테스트를 실제 DB 상태에서 분리 |
| 9 | 별도 프론트엔드 프로젝트가 있다면 API 계약 문서화 |

## 14. 결론

이 프로젝트는 운동, 식단, 개인정보를 기록하고 OpenAI를 통해 분석하는 백엔드 API 서버입니다. 구조 자체는 Spring Boot, Service, MyBatis Mapper 계층으로 단순하고 이해하기 쉽습니다.

다만 현재 상태에서는 Java 버전 불일치로 빌드가 막혀 있고, API Key 하드코딩, Actuator env 노출, DB 방언 혼재, 수동 ID 생성 같은 운영 리스크가 있습니다.

우선 빌드 환경을 맞춘 뒤 보안 설정과 DB 매핑 문제를 정리하면, 프론트엔드와 연동 가능한 API 서버로 안정화할 수 있습니다.
