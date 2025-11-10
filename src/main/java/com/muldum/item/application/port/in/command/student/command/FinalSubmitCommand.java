package com.muldum.item.application.port.in.command.student.command;

import com.muldum.item.domain.UserId;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FinalSubmitCommand {
    private final UserId requesterUserId;
    private final Long teamId;
}

