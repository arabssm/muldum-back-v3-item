package com.muldum.item.application.port.in.usecase.teacher.command;

import com.muldum.item.adapter.in.web.dto.ItemActionResponse;
import com.muldum.item.application.port.in.command.teacher.command.RejectItemsCommand;

public interface RejectItemsUseCase {
    ItemActionResponse rejectItems(RejectItemsCommand command);
}

