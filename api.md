# API 명세서

### StudentItemController

-   **기본 경로:** `/std/item-requests`
-   **공통 제약:** 모든 API는 `ROLE_STUDENT` 권한을 가진 사용자만 호출할 수 있습니다. (JWT Bearer 토큰 필요)

---

#### 1. 팀 물품 목록 조회

-   **`GET /`**
-   **설명:** 학생이 속한 팀의 최종 제출된 물품 요청 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<ItemListResponse>`
        ```json
        [
          {
                            "itemRequestId": "uuid-1",
                            "itemRequestName": "USB-C 타입 허브",
                            "itemRequestPrice": "35000",
                            "itemRequestCount": 1,
                            "itemRequestImage": "https://image.example.com/hub.png",
                            "itemRequestStatus": "PENDING"          }
        ]
        ```

#### 2. 상품 정보 미리보기

-   **`POST /preview`**
-   **설명:** 상품 URL을 전송하여 상품명, 가격, 이미지 등 주요 정보를 가져옵니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   **Body:** `ProductInfoRequest`
        ```json
        {
          "productLink": "https://www.coupang.com/vp/products/..."
        }
        ```
-   **응답:**
    -   `200 OK`
    -   **Body:** `ProductInfoResponse`
        ```json
        {
          "productName": "USB-C 타입 허브",
          "productPrice": 35000,
          "productImage": "https://image.example.com/hub.png"
        }
        ```

#### 3. 임시 저장 물품 목록 조회

-   **`GET /temp`**
-   **설명:** 학생이 최종 제출하지 않고 임시 저장한 물품 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<TempItemListResponse>`
        ```json
        [
          {
                "itemRequestId": "uuid-2",
                "itemRequestName": "기계식 키보드",
                "itemRequestPrice": "120000",
                "itemRequestCount": 1,
                "itemRequestImage": "https://image.example.com/keyboard.png"
          }
        ]
        ```

#### 4. 물품 임시 저장

-   **`POST /temp`**
-   **설명:** 새로운 물품을 임시 저장 목록에 추가합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   **Body:** `TempItemRequest`
        ```json
        {
            "itemRequestName": "무선 마우스",
            "itemRequestQuantity": 1,
            "itemRequestPrice": "45000",
            "itemRequestLink": "https://example.com/mouse",
            "itemRequestReason": "팀 프로젝트에 필요합니다."
        }
        ```
-   **응답:**
    -   `200 OK` / `400 Bad Request`
    -   **Body:** `ItemResponse`
        ```json
        {
          "status": "SUCCESS",
          "message": "임시 저장이 완료되었습니다."
        }
        ```

#### 5. 임시 저장 물품 삭제

-   **`DELETE /temp/{item_request_id}`**
-   **설명:** 임시 저장된 물품 요청을 삭제합니다.
-   **인증:** 필요 (학생)
-   **Request:**
    -   Header: `Authorization: Bearer {token}`
    -   Path Variable: `item_request_id` (물품 요청 ID)
-   **응답:**
    -   `200 OK` / `400 Bad Request`
    -   **Body:** `ItemResponse`
        ```json
        {
          "status": "SUCCESS",
          "message": "임시 저장된 물품이 삭제되었습니다."
        }
        ```

#### 6. 임시 저장 물품 수정

-   **`PATCH /temp/{item_request_id}`**
-   **설명:** 임시 저장된 물품 요청을 수정합니다.
-   **인증:** 필요 (학생)
-   **Request:**
    -   Header: `Authorization: Bearer {token}`
    -   Path Variable: `item_request_id` (물품 요청 ID)
    -   **Body:** `TempItemRequest`
    -   **예시:**
        ```json
        {
            "itemRequestName": "무선 마우스 (블랙)",
            "itemRequestQuantity": 1,
            "itemRequestPrice": "48000",
            "itemRequestLink": "https://example.com/mouse_black.png",
            "itemRequestReason": "색상 변경"
        }
        ```
-   **응답:**
    -   `200 OK` / `400 Bad Request`
    -   **Body:** `ItemResponse`
        ```json
        {
          "status": "SUCCESS",
          "message": "임시 저장된 물품이 수정되었습니다."
        }
        ```

#### 7. 최종 제출 물품 삭제

-   **`DELETE /{item_request_id}`**
-   **설명:** 최종 제출된 물품 요청을 삭제합니다. (교사가 승인하기 전까지만 가능)
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   Path Variable: `item_request_id` (물품 요청 ID)
-   **응답:**
    -   `200 OK` / `400 Bad Request`
    -   **Body:** `ItemResponse`
        ```json
        {
          "status": "SUCCESS",
          "message": "물품 요청이 삭제되었습니다."
        }
        ```

#### 8. 물품 최종 제출

-   **`PATCH /`**
-   **설명:** 임시 저장된 모든 물품 요청을 교사에게 승인 요청하기 위해 최종 제출합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK` / `400 Bad Request`
    -   **Body:** `ItemResponse`
        ```json
        {
          "status": "SUCCESS",
          "message": "최종 제출이 완료되었습니다."
        }
        ```

#### 9. 물품 상태 목록 조회

-   **`GET /statuses`**
-   **설명:** 학생이 요청한 물품들의 현재 상태(승인, 거절, 배송 정보 등) 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<ItemStatusResponse>`
        ```json
        [
          {
            "itemRequestStatus": "APPROVED",
            "deliveryNumber": "123456789012"
          },
          {
            "itemRequestId": "uuid-3",
            "itemRequestName": "모니터 받침대",
            "itemRequestStatus": "REJECTED",
            "deliveryNumber": null
          }
        ]
        ```

#### 10. 팀 예산 사용 현황 조회

-   **`GET /money`**
-   **설명:** 학생이 속한 팀의 총 예산 대비 사용 예산을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK`
    -   **Body:** `UsedBudgetResponse`
        ```json
        {
          "usedBudget": 155000,
          "totalBudget": 500000
        }
        ```

---

### TeacherItemController

-   **기본 경로:** `/tch/item-requests`
-   **공통 제약:** 모든 API는 `ROLE_TEACHER` 권한을 가진 사용자만 호출할 수 있습니다. (JWT Bearer 토큰 필요)

---

#### 1. 승인된 물품 목록 XLSX 다운로드

-   **`GET /xlsx`**
-   **설명:** 승인된 모든 물품 요청 목록을 XLSX(엑셀) 파일 형식으로 다운로드합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK`
    -   **Body:** `InputStreamResource` (XLSX 파일)
    -   Header: `Content-Disposition: attachment; filename=approved_item_requests.xlsx`

#### 2. 전체 승인 대기 물품 목록 조회

-   **`GET /`**
-   **설명:** 모든 팀의 승인 대기 중인 물품 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<TeacherItemResponse>`
        ```json
        [
          {
            "itemRequestId": "uuid-1",
            "studentName": "김학생",
            "teamName": "A팀",
            "itemRequestName": "USB-C 타입 허브",
            "itemRequestPrice": "35000",
            "itemRequestCount": 1,
            "itemRequestImage": "https://image.example.com/hub.png",
            "itemRequestStatus": "PENDING"
          }
        ]
        ```

#### 3. 전체 승인된 물품 목록 조회

-   **`GET /approved`**
-   **설명:** 모든 팀의 승인이 완료된 물품 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<TeacherItemResponse>` (응답 형식은 위와 동일, `itemStatus`가 `APPROVED`)

#### 4. 팀별 전체 물품 목록 조회

-   **`GET /{teamId}`**
-   **설명:** 특정 팀(`teamId`)의 모든 물품 요청(상태 무관) 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   Path Variable: `teamId` (팀 ID)
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<TeacherItemResponse>`

#### 5. 전체 승인 대기 물품 목록 조회 (중복 API)

-   **`GET /not-approved`**
-   **설명:** `GET /` 와 동일하게, 승인 대기 중인 모든 물품 요청 목록을 조회합니다.
-   **요청/응답:** `GET /` 와 동일

#### 6. 팀별 승인 대기 물품 목록 조회

-   **`GET /{teamId}/not-approved`**
-   **설명:** 특정 팀(`teamId`)의 승인 대기 중인 물품 요청 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   Path Variable: `teamId` (팀 ID)
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<TeacherItemResponse>`

#### 7. 팀별 승인된 물품 목록 조회

-   **`GET /{teamId}/approved`**
-   **설명:** 특정 팀(`teamId`)의 승인된 물품 요청 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   Path Variable: `teamId` (팀 ID)
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<TeacherItemResponse>`

#### 8. 팀별 거절된 물품 목록 조회

-   **`GET /{teamId}/rejected`**
-   **설명:** 특정 팀(`teamId`)의 거절된 물품 요청 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   Path Variable: `teamId` (팀 ID)
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<TeacherItemResponse>`

#### 9. 전체 거절된 물품 목록 조회

-   **`GET /rejected`**
-   **설명:** 모든 팀의 거절된 물품 요청 목록을 조회합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
-   **응답:**
    -   `200 OK`
    -   **Body:** `List<TeacherItemResponse>`

#### 10. 물품 거절 처리

-   **`PATCH /reject`**
-   **설명:** 하나 이상의 물품 요청을 '거절' 상태로 변경합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   **Body:** `List<RejectItemRequest>`
        ```json
        [
          {
            "itemRequestId": "uuid-2",
            "rejectReason": "예산 초과"
          },
          {
            "itemRequestId": "uuid-5",
            "rejectReason": "중복 요청"
          }
        ]
        ```
-   **응답:**
    -   `200 OK`
    -   **Body:** `ItemActionResponse`
        ```json
        {
          "successCount": 2,
          "failureCount": 0
        }
        ```

#### 11. 물품 승인 처리

-   **`POST /{item_request_id}/submit`**
-   **설명:** 하나 이상의 물품 요청을 '승인' 상태로 변경합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   **Body:** `List<ApproveItemRequest>`
        ```json
        [
          { "itemRequestId": "uuid-1" },
          { "itemRequestId": "uuid-4" }
        ]
        ```
-   **응답:**
    -   `200 OK`
    -   **Body:** `ItemActionResponse`
        ```json
        {
          "successCount": 2,
          "failureCount": 0
        }
        ```

#### 12. 운송장 번호 등록

-   **`PATCH /delivery_num`**
-   **설명:** 승인된 물품 요청에 대해 운송장 번호를 등록합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   **Body:** `DeliveryNumberRequest`
        ```json
        {
          "item_request_id": "uuid-1",
          "delivery_number": "123456789012"
        }
        ```
-   **응답:**
    -   `200 OK`
    -   **Body:** `DeliveryNumberResponse`
        ```json
        {
          "itemRequestId": "uuid-1",
          "deliveryNumber": "123456789012"
        }
        ```

#### 13. 최종 제출 물품 수정

-   **`PATCH /{item_request_id}`**
-   **설명:** 교사가 물품 요청의 이름, 가격, 수량 등을 수정합니다.
-   **요청:**
    -   Header: `Authorization: Bearer <access_token>`
    -   Path Variable: `item_request_id` (물품 요청 ID)
    -   **Body:** `UpdateItemRequest`
        ```json
        {
          "itemRequestName": "USB-C 타입 멀티 허브",
          "itemRequestPrice": "37000",
          "itemRequestCount": 1
        }
        ```
-   **응답:**
    -   `200 OK`
    -   **Body:** `ItemActionResponse`
        ```json
        {
          "successCount": 1,
          "failureCount": 0
        }
        ```