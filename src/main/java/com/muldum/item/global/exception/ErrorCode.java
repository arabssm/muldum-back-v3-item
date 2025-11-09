package com.muldum.item.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // Common
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "C001", "유효하지 않은 입력 값입니다."),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "C002", "허용되지 않은 메소드입니다."),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C003", "서버 내부 오류가 발생했습니다."),

    // Item
    ITEM_NOT_FOUND(HttpStatus.NOT_FOUND, "I001", "해당 물품 요청을 찾을 수 없습니다."),
    INVALID_REJECTION_STATE(HttpStatus.BAD_REQUEST, "I002", "반려할 수 없는 상태입니다."),
    INVALID_APPROVAL_STATE(HttpStatus.BAD_REQUEST, "I003", "승인할 수 없는 상태입니다.");


    private final HttpStatus status;
    private final String code;
    private final String message;
}
