 package com.muldum.item.application.port.in.command.teacher.query;

import com.muldum.item.domain.enums.ItemStatus;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoadTeacherItemsQuery {
    private final Long teamId;
    private final ItemStatus status; // optional filter
}

