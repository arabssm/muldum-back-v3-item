# 물품 요청 도메인 (ItemRequest Domain) - 코드 기반 분석

이 문서는 `co.kr.muldum.domain` 패키지의 실제 도메인 모델 코드를 기반으로 물품 요청(ItemRequest) 도메인을 설명합니다.

## 1. 핵심 엔티티 및 객체

### 1.1. `ItemRequest` (물품 요청)
물품 요청 하나를 나타내는 가장 중심이 되는 엔티티입니다. 데이터베이스의 `item_requests` 테이블과 매핑됩니다.

-   **`id` (String):** 요청의 고유 식별자. Snowflake 알고리즘을 통해 생성됩니다.
-   **`teamId` (Long):** 요청이 속한 팀의 ID.
-   **`requesterUserId` (UserId):** 물품을 요청한 사용자의 ID.
-   **`productInfo` (ProductInfo):** 요청된 물품의 상세 정보. JSON 형태로 저장됩니다. (아래 `ProductInfo` 참조)
-   **`status` (ItemStatus):** 요청의 현재 상태. (아래 `ItemStatus` 참조)
-   **`teamType` (TeamType):** 요청이 발생한 팀의 종류 (아래 `TeamType` 참조).
-   **`rejectId` (Integer):** 요청을 거절한 관리자(교사)의 ID.
-   **`requestDetails` (RequestDetails):** 요청과 관련된 추가 정보. JSON 형태로 저장됩니다. (아래 `RequestDetails` 참조)
-   **`createdAt` (LocalDateTime):** 요청 생성 시각.
-   **`updatedAt` (LocalDateTime):** 마지막 수정 시각.
-   **`deliveryNumber` (String):** 승인 후 부여되는 운송장 번호.

### 1.2. `ProductInfo` (물품 정보)
`ItemRequest` 내에 JSON 형태로 포함되는 객체로, 물품 자체의 정보를 담습니다.

-   **`name` (String):** 물품명.
-   **`quantity` (Integer):** 수량.
-   **`price` (String):** 가격.
-   **`link` (String):** 구매 링크.
-   **`image` (String):** 물품 이미지 링크.
-   **`itemSource` (ItemSource):** 물품 정보의 출처 (아래 `ItemSource` 참조).
-   **`description` (String):** 물품에 대한 설명.

### 1.3. `RequestDetails` (요청 상세 정보)
`ItemRequest` 내에 JSON 형태로 포함되는 객체로, 요청의 부가적인 정보를 담습니다.

-   **`reason` (String):** 물품 요청 사유.
-   **`deliveryInfo` (String):** 배송 관련 정보.
-   **`approvalNotes` (String):** 승인과 관련된 메모.

### 1.4. `View` (조회 기록)
교사가 물품 요청을 조회한 기록을 저장하는 엔티티입니다. 데이터베이스의 `views` 테이블과 매핑됩니다.

-   **`id` (Integer):** 조회 기록의 고유 식별자.
-   **`viewer` (UserId):** 물품을 조회한 사용자(교사)의 ID.
-   **`viewedItemId` (String):** 조회된 물품 요청의 ID.
-   **`watchedAt` (LocalDateTime):** 물품을 조회한 시각.
    *이 엔티티는 교사가 특정 물품을 조회한 시간을 기록하여, 물품의 `updatedAt` 또는 `createdAt`과 비교하여 새로운 변경 사항이 있는지 등을 판단하는 데 활용될 수 있습니다.*

## 2. Enum 타입

### 2.1. `ItemStatus` (물품 상태)
물품 요청의 생애 주기를 나타내는 `Enum` 타입입니다.

-   **`PENDING`:** 승인 대기 중. 학생이 최종 제출한 상태.
-   **`INTEMP`:** 임시 저장. 학생이 최종 제출하기 전의 상태.
-   **`APPROVED`:** 승인 완료. 교사가 승인한 상태.
-   **`REJECTED`:** 거절됨. 교사가 거절한 상태.
-   **`DELETED`:** 삭제됨.

### 2.2. `ItemSource` (물품 출처)
물품 정보가 어디에서 왔는지 나타내는 `Enum` 타입입니다. URL을 기반으로 자동으로 결정될 수 있습니다.

-   **`DEVICEMART`:** 디바이스마트.
-   **`ELEVENMARKET`:** 11번가.
-   **`OTHER`:** 기타 출처.

### 2.3. `TeamType` (팀 종류)
팀의 종류를 나타내는 `Enum` 타입입니다.

-   **`NETWORK`:** 네트워크 팀.
-   **`MAJOR`:** 전공 팀.

## 3. 연관 엔티티

### 3.1. `User` (사용자)
시스템의 모든 사용자를 나타내는 엔티티입니다. `ItemRequest`는 `requesterUserId`를 통해 사용자와 관계를 맺습니다.

-   **`id` (Long):** 사용자 고유 ID.
-   **`userType` (UserType):** 사용자 유형 (예: `STUDENT`, `TEACHER`).
-   **`name` (String):** 사용자 이름.
-   **`email` (String):** 사용자 이메일.
-   **`profile` (Map<String, Object>):** 추가적인 프로필 정보 (JSON).

### 3.2. `Team` (팀)
학생들이 소속된 그룹을 나타내는 엔티티입니다. `ItemRequest`는 `teamId`를 통해 팀과 관계를 맺습니다.

-   **`id` (Long):** 팀 고유 ID.
-   **`name` (String):** 팀 이름.
-   **`content` (String):** 팀에 대한 설명.
-   **`type` (TeamType):** 팀의 종류.
-   **`config` (TeamSettings):** 팀 관련 설정 (JSON).

## 4. 도메인 로직 및 흐름 요약

1.  **요청 생성:** 학생(`User`)이 특정 팀(`Team`)에 소속되어 물품을 요청하면 `ItemRequest` 엔티티가 생성됩니다.
2.  **임시 저장:** 처음에는 `status`가 `INTEMP` 상태로 생성되어 학생만 관리할 수 있습니다.
3.  **최종 제출:** 학생이 최종 제출하면 `status`가 `PENDING`으로 변경되어 교사에게 노출됩니다.
4.  **승인/거절:** 교사(`User`)가 `ItemRequest`를 검토하고 `status`를 `APPROVED` 또는 `REJECTED`로 변경합니다. 거절 시 `rejectId`와 `RequestDetails`의 `approvalNotes`에 관련 정보가 기록될 수 있습니다.
5.  **배송 관리:** 승인된 요청에 대해 교사는 `deliveryNumber`를 등록할 수 있습니다.
6.  **정보 저장:** `ItemRequest`에 포함되는 `ProductInfo`와 `RequestDetails`는 별도 테이블이 아닌, 유연한 데이터 관리를 위해 JSON 형태로 `item_requests` 테이블 내에 저장됩니다.
7.  **조회 기록:** 교사가 물품 요청을 조회할 때마다 `View` 엔티티에 기록되어, 교사가 언제 어떤 물품을 확인했는지 추적할 수 있습니다. 이는 물품의 업데이트 여부를 판단하는 데 활용될 수 있습니다.
