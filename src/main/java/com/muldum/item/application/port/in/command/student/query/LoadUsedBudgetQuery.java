package com.muldum.item.application.port.in.command.student.query;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoadUsedBudgetQuery {
    private final Long teamId;
}

