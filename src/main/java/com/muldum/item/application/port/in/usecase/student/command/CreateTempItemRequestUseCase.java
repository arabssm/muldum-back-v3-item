package com.muldum.item.application.port.in.usecase.student.command;

import com.muldum.item.adapter.in.web.dto.ItemResponse;
import com.muldum.item.application.port.in.command.student.command.CreateTempItemRequestCommand;

public interface CreateTempItemRequestUseCase {
    ItemResponse createTempItemRequest(CreateTempItemRequestCommand command);
}
