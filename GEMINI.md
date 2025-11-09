# Muldum Item Service 개발 가이드

이 문서는 `item` 마이크로서비스의 개발 원칙과 아키텍처, 규칙을 정의합니다. 모든 개발자는 이 문서를 숙지하고 준수해야 합니다.

---

## 0. 절대 원칙

- 절대 도메인을 수정하지 마시오 (domain.md)
- 절대 DB 스키마를 수정하지 마시오 (domain.md)
- 절대 API 명세서를 어기지 마시오 (api.md)

---

## 1. 핵심 원칙

- **SOLID 원칙:** 모든 코드는 SOLID 원칙을 준수하여 유연하고 유지보수하기 쉽게 작성합니다.
- **객체지향 생활 체조 원칙:** 코드의 복잡도를 낮추고 가독성을 높이기 위해 객체지향 생활 체조 원칙을 따릅니다.
- **함수 최대 깊이:** 함수의 최대 깊이는 **2**를 넘지 않도록 구현하여 코드의 복잡성을 제어합니다.

---

## 2. 헥사고날 아키텍처 (Hexagonal Architecture)

우리 프로젝트는 헥사고날 아키텍처(Ports & Adapters)를 엄격하게 따릅니다. 이는 비즈니스 로직을 외부 기술로부터 분리하여 유연하고 테스트하기 쉬운 코드를 만들기 위함입니다.

### 2.1. 아키텍처 규칙

- **의존성 규칙:** 의존성 방향은 항상 **외부(Adapter) -> 내부(Application) -> 가장 내부(Domain)** 로 향해야 합니다.
  - `domain`은 다른 어떤 레이어에도 의존성을 가지지 않습니다.
  - `application`은 `domain`에만 의존합니다.
  - `adapter`는 `application`의 Port(Use Case)에 의존합니다.
- **레이어별 책임:**
  - **Domain (도메인):** 핵심 비즈니스 로직과 데이터를 포함합니다. 순수한 Java 객체(POJO)로 구성됩니다.
  - **Application (애플리케이션):** Use Case를 정의하고 도메인 객체를 사용하여 비즈니스 흐름을 조정합니다.
  - **Adapter (어댑터):** 외부 세계와의 상호작용을 담당합니다. (예: Web API, 데이터베이스 연동)
  - **Infrastructure (인프라):** 프레임워크 설정, Bean 등록 등 프로젝트의 기반 환경을 구성합니다.

### 2.2. 레이어별 상세 가이드

#### **Domain Layer**

- **Immutable Domain Objects (불변 도메인 객체):**
  - 도메인 객체(`ItemRequest`, `ProductInfo` 등)는 **불변(Immutable)**으로 설계해야 합니다.
  - 상태를 변경하는 메서드(`changeStatus`, `approveItemRequest` 등)는 `this`의 상태를 바꾸는 대신, 변경된 상태를 가진 **새로운 객체를 생성하여 반환**해야 합니다.
  - 예: `public ItemRequest approveItemRequest() { return new ItemRequest(...); }`- **Rich Domain Model (풍부한 도메인 모델):**
  - 비즈니스 로직은 Service 레이어가 아닌 **도메인 객체 안에** 최대한 구현합니다.
  - 상태 변경, 유효성 검증 등 해당 데이터와 밀접하게 관련된 행위는 도메인 메서드로 제공해야 합니다.
- **No Framework Dependencies (프레임워크 의존성 금지):**
  - Domain 레이어는 Spring, JPA 등 외부 프레임워크에 대한 어떠한 의존성도 가져서는 안 됩니다. `@Entity`, `@Table` 등의 어노테이션 사용을 금지합니다.

#### **Application Layer**

- **Use Cases (Inbound Ports):**
  - 모든 Use Case는 `application/port/in` 패키지에 **인터페이스(Interface)**로 정의합니다.
  - Use Case 인터페이스는 특정 기술에 의존하지 않는 순수한 비즈니스 흐름을 나타내야 합니다.
- **Command / Query 객체 사용:**
  - Use Case는 파라미터로 Web Adapter의 DTO를 직접 받지 않고, 목적이 명확한 `Command` 또는 `Query` 객체를 사용합니다.
- **Service (Use Case 구현체):**
  - `application/service` 패키지에 Use Case 구현체를 둡니다.
  - Service의 역할은 **오케스트레이션**입니다.
    1. Outbound Port를 통해 Domain 객체를 조회합니다.
    2. Domain 객체의 비즈니스 메서드를 호출합니다.
    3. 결과를 Outbound Port를 통해 저장/전송합니다.
  - Service가 Domain의 비즈니스 로직을 직접 처리하지 않도록 주의합니다.

#### **Adapter Layer**

- **Inbound Adapters (e.g., Web Controllers):**
  - `adapter/in/web` 패키지에 위치합니다.
  - **Request/Response DTO**를 사용하여 외부와의 통신 데이터를 정의합니다. **절대로 Domain 객체를 API의 입출력으로 직접 노출하지 않습니다.**
  - Controller의 주된 책임은 HTTP 요청을 Use Case의 `Command` 객체로 변환하고, Use Case의 실행 결과를 HTTP 응답(DTO)으로 변환하는 것입니다.
  - 사용자 인증 정보는 `@AuthenticationPrincipal CustomUserDetails`를 통해 일관되게获取합니다. (`X-User-Id`와 같은 커스텀 헤더 사용을 지양합니다.)
- **Outbound Adapters (e.g., Persistence Adapters):**
  - `adapter/out/persistence` 패키지에 위치합니다.
  - Application Layer의 **Outbound Port 인터페이스를 구현**합니다.
  - Domain 객체와 데이터베이스 Entity(JPA `@Entity`) 간의 **매핑**을 책임집니다.
  - **N+1 문제 방지:** JPQL의 `JOIN FETCH`나 `@EntityGraph`를 적극적으로 사용하여 연관된 엔티티를 한 번의 쿼리로 조회해야 합니다.

---

## 3. API 및 통신

- **API 명세 준수:** `api.md` 문서는 API의 **Source of Truth**입니다. 모든 API 개발 및 수정은 `api.md`의 명세를 엄격히 따라야 합니다.
- **RabbitMQ:** 물품 요청(ItemRequest)과 직접적으로 관련되지 않은 다른 도메인(예: 사용자, 팀 정보)의 데이터는 **RabbitMQ**를 통한 비동기 메시징으로 주고받습니다. 관련 내용은 `rabbitmq.md`에 정의합니다.

---

## 4. 코드 스타일 및 기타 규칙

- **Lombok 사용:** `@Getter`, `@AllArgsConstructor` 등 Lombok을 활용하여 보일러플레이트 코드를 줄입니다. 단, `@EqualsAndHashCode`는 엔티티의 고유 식별자(`id`)에만 적용하는 등 신중하게 사용합니다.
- **예외 처리:** `ErrorCode`와 `BusinessException`을 사용하여 비즈니스 예외 상황을 명확하고 일관되게 처리합니다.
- **커밋 메시지:** [Conventional Commits](https://www.conventionalcommits.org/ko/v1.0.0/) 스타일을 따라 커밋 목적을 명확히 합니다. (예: `feat: 물품 임시 저장 기능 추가`, `fix: N+1 문제 해결`)

---

## 5. 참고 자료
- [API 명세서 (api.md)](api.md)
- [RabbitMQ 가이드 (rabbitmq.md)](rabbitmq.md)
- 매 작업을 끝낼때마다 깃에 커밋을 합니다. 커밋 메시지는 아래의 컨벤션을 따릅니다.
- [Conventional Commits](https://www.conventionalcommits.org/ko/v1.0.0/) 스타일을 따라 커밋 목적을 명확히 합니다. (예: `feat: 물품 임시 저장 기능 추가`, `fix: N+1 문제 해결`)
- 도메인 모델에 대한 자세한 내용은 [domain.md](domain.md)를 참고하세요.