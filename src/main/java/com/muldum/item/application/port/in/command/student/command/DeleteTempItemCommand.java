package com.muldum.item.application.port.in.command.student.command;

import com.muldum.item.domain.UserId;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DeleteTempItemCommand {
    private final String itemId;
    private final UserId requesterUserId;
}

