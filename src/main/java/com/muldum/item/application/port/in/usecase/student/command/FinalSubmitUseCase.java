package com.muldum.item.application.port.in.usecase.student.command;

import com.muldum.item.adapter.in.web.dto.ItemResponse;
import com.muldum.item.application.port.in.command.student.command.FinalSubmitCommand;

public interface FinalSubmitUseCase {
    ItemResponse finalSubmit(FinalSubmitCommand command);
}

