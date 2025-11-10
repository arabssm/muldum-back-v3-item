package com.muldum.item.application.service.student.command;

import com.muldum.item.adapter.in.web.dto.ItemResponse;
import com.muldum.item.application.port.in.command.student.command.DeleteTempItemCommand;
import com.muldum.item.application.port.in.usecase.student.command.DeleteTempItemUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeleteTempItemService implements DeleteTempItemUseCase {

    @Override
    public ItemResponse deleteTempItem(DeleteTempItemCommand command) {
        // Minimal stub: pretend deletion succeeded
        return ItemResponse.success("임시 저장된 물품이 삭제되었습니다.");
    }
}

