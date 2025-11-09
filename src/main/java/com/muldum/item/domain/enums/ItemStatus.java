package com.muldum.item.domain.enums;

import com.muldum.item.global.exception.BusinessException;
import com.muldum.item.global.exception.ErrorCode;

public enum ItemStatus {
    PENDING{
        @Override
        public ItemStatus reject() {
            return REJECTED;
        }

        @Override
        public ItemStatus approve() {
            return APPROVED;
        }
    },
    INTEMP {
        @Override
        public ItemStatus reject() {
            return DELETED;
        }

        @Override
        public ItemStatus approve() {
            return PENDING;
        }
    },
    APPROVED,
    REJECTED,
    DELETED;

    public ItemStatus reject() {
        throw new BusinessException(ErrorCode.INVALID_REJECTION_STATE);
    }

    public ItemStatus approve() {
        throw new BusinessException(ErrorCode.INVALID_APPROVAL_STATE);
    }
}
