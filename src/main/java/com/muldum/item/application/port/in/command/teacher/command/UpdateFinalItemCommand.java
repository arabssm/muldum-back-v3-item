package com.muldum.item.application.port.in.command.teacher.command;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UpdateFinalItemCommand {
    private final String itemId;
    private final String itemName;
    private final Integer itemPrice;
    private final Integer itemCount;
}

