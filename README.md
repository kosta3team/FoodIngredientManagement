# 🥬 FoodIngredientManagement

프랜차이즈 **본사(HQ)와 직영점(Store)** 사이의 식재료 흐름을 한곳에서 관리하는 웹 애플리케이션입니다.
식재료 등록부터 발주, 재고, 폐기, 폐기 통계까지 역할별로 나누어 처리합니다.

## 📌 주요 기능

### 본사 (HQ / HQ_ADMIN)

| 구분 | 내용 |
| --- | --- |
| 식재료 관리 | 식재료 목록·상세 조회, 등록, 수정, 삭제 (카테고리·하위 카테고리, 이미지 업로드) |
| 발주 관리 | 전 직영점 발주 목록·상세 조회, 발주 상태 변경 |
| 재고 관리 | 전 직영점 재고 목록·상세 조회, 입고 배치(batch)별 조회 |
| 폐기 관리 | 직영점 폐기 신청 목록 조회, 승인·반려 |
| 폐기 통계 | 폐기 요약, 일별 폐기 합계, 식재료별 폐기 비용, 폐기 유형 비율, 매장별 폐기 비용 순위 |
| 계정 생성 | 신규 사용자 계정 생성 (**HQ_ADMIN 전용**) |

### 직영점 (STORE)

| 구분 | 내용 |
| --- | --- |
| 발주 관리 | 발주 요청, 발주 목록·상세 조회, 품목 추가, 진행 상태 확인 |
| 재고 관리 | 매장 재고 목록·상세 조회 |
| 폐기 관리 | 재고 폐기 신청, 폐기 목록 조회, 신청 취소, 승인 정보 확인 |

## 🛠 기술 스택

| 분류 | 기술 |
| --- | --- |
| Language | Java 21 |
| Framework | Spring Boot 4.0.8, Spring Security, Spring Data JPA |
| Persistence | MyBatis 4.0.1, PageHelper 4.0.0 |
| View | Thymeleaf, thymeleaf-extras-springsecurity6, JavaScript, CSS |
| Database | MariaDB 10.6 |
| Build | Maven (Maven Wrapper 포함) |
| Infra | Docker, Docker Compose, AWS EC2 |
| Etc | Lombok |

> 단순 조회·저장은 JPA, 검색·통계처럼 복잡한 쿼리는 MyBatis(`resources/mappers/*.xml`)로 처리합니다.
> 

## 🔐 권한 구조

로그인은 이메일과 비밀번호를 사용하며 (`/loginView`), 사용자의 `role` 값에 따라 접근 가능한 메뉴가 달라집니다.

| Role | 설명 | 접근 범위 |
| --- | --- | --- |
| `HQ_ADMIN` | 본사 관리자 | 본사 기능 + 계정 생성(`/join`, `/hq/admin/**`) |
| `HQ` | 본사 직원 | `/hq/**`, `/api/*/hq/**` |
| `STORE` | 직영점 직원 | `/store/**`, `/api/*/store/**` |

## 📁 프로젝트 구조

```
FoodIngredientManagement
├── src/main/java/kr/swdl/foodingredientmanagement
│   ├── controller          # 화면 Controller / REST Controller
│   │   ├── request         # 요청 DTO
│   │   └── response        # 응답 DTO
│   ├── dto                 # 계층 간 전달 DTO
│   ├── exception           # 커스텀 예외 (BusinessException 등)
│   ├── repository          # JPA Repository, MyBatis Mapper 인터페이스
│   │   ├── entitiy         # JPA Entity
│   │   └── vo              # MyBatis 조회 결과 VO
│   ├── security            # Spring Security 설정, 인증 사용자 처리
│   └── service             # 비즈니스 로직
├── src/main/resources
│   ├── mappers             # MyBatis XML
│   ├── static              # css, js
│   ├── templates           # Thymeleaf (disposal, ingredient, inventory, order, user, error, fragment)
│   ├── team                # 팀 코드 컨벤션 문서
│   └── application.yaml
└── src/test                # Service / Repository 테스트
```

## 📝 협업 규칙

패키지 구조, 계층별 역할, 네이밍 규칙 등은 `src/main/resources/team/CodeConventionAndRule.txt`를 따릅니다.

- 화면 요청은 `Controller`, REST API는 `RestController`로 분리
- 요청은 Request DTO, 응답은 Response DTO 사용
- 비즈니스 로직은 Service 계층에 작성

## 📄 License

MIT License © 2026 kosta3team
