package com.muldum.item.application.service.student.query;

import com.muldum.item.adapter.in.web.dto.UsedBudgetResponse;
import com.muldum.item.application.port.in.command.student.query.LoadUsedBudgetQuery;
import com.muldum.item.application.port.in.usecase.student.query.LoadUsedBudgetUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class LoadUsedBudgetService implements LoadUsedBudgetUseCase {

    @Override
    public UsedBudgetResponse getUsedBudget(LoadUsedBudgetQuery query) {
        // Minimal stub: return example values
        return new UsedBudgetResponse(155000, 500000);
    }
}

