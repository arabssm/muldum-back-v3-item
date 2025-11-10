package com.muldum.item.application.port.in.command.teacher.command;

import com.muldum.item.domain.UserId;
import com.muldum.item.domain.enums.ItemSource;

public record CreateItemRequestCommand(
        Long name,
        Long teamId,
        UserId requestUserId,
        Integer quantity,
        String price,
        String productLink,
        ItemSource itemSource,
        String description
) { }