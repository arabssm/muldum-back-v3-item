package com.muldum.item.application.service.student.command;

import com.muldum.item.adapter.in.web.dto.ItemResponse;
import com.muldum.item.application.port.in.command.student.command.UpdateTempItemCommand;
import com.muldum.item.application.port.in.usecase.student.command.UpdateTempItemUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UpdateTempItemService implements UpdateTempItemUseCase {

    @Override
    public ItemResponse updateTempItem(UpdateTempItemCommand command) {
        // Minimal stub: pretend update succeeded
        return ItemResponse.success("임시 저장된 물품이 수정되었습니다.");
    }
}

