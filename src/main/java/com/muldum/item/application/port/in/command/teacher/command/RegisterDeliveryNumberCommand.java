package com.muldum.item.application.port.in.command.teacher.command;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RegisterDeliveryNumberCommand {
    private final String itemId;
    private final String deliveryNumber;
}

