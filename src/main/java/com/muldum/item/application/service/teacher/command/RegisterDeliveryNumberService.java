package com.muldum.item.application.service.teacher.command;

import com.muldum.item.adapter.in.web.dto.DeliveryNumberResponse;
import com.muldum.item.application.port.in.command.teacher.command.RegisterDeliveryNumberCommand;
import com.muldum.item.application.port.in.usecase.teacher.command.RegisterDeliveryNumberUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RegisterDeliveryNumberService implements RegisterDeliveryNumberUseCase {

    @Override
    public DeliveryNumberResponse registerDelivery(RegisterDeliveryNumberCommand command) {
        // Minimal stub: echo back
        return new DeliveryNumberResponse(command.getItemId(), command.getDeliveryNumber());
    }
}

