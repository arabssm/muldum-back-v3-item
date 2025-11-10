package com.muldum.item.application.port.in.usecase.teacher.command;

import com.muldum.item.adapter.in.web.dto.DeliveryNumberResponse;
import com.muldum.item.application.port.in.command.teacher.command.RegisterDeliveryNumberCommand;

public interface RegisterDeliveryNumberUseCase {
    DeliveryNumberResponse registerDelivery(RegisterDeliveryNumberCommand command);
}

