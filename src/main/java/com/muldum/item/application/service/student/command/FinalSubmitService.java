package com.muldum.item.application.service.student.command;

import com.muldum.item.adapter.in.web.dto.ItemResponse;
import com.muldum.item.application.port.in.command.student.command.FinalSubmitCommand;
import com.muldum.item.application.port.in.usecase.student.command.FinalSubmitUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FinalSubmitService implements FinalSubmitUseCase {

    @Override
    public ItemResponse finalSubmit(FinalSubmitCommand command) {
        // Minimal stub: pretend final submit succeeded
        return ItemResponse.success("최종 제출이 완료되었습니다.");
    }
}

