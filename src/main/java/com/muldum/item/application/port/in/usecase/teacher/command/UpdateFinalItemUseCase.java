package com.muldum.item.application.port.in.usecase.teacher.command;

import com.muldum.item.adapter.in.web.dto.ItemActionResponse;
import com.muldum.item.application.port.in.command.teacher.command.UpdateFinalItemCommand;

public interface UpdateFinalItemUseCase {
    ItemActionResponse updateItem(UpdateFinalItemCommand command);
}

