package com.muldum.item.application.port.in.command.student.query;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoadStatusesQuery {
    private final Long requesterUserId;
}

