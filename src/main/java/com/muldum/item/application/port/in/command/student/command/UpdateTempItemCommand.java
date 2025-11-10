package com.muldum.item.application.port.in.command.student.command;

import com.muldum.item.domain.UserId;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UpdateTempItemCommand {
    private final String itemId;
    private final UserId requesterUserId;
    private final String itemName;
    private final Integer itemCount;
    private final Integer itemPrice;
    private final String itemImage;
}

