package com.muldum.item.application.port.in.usecase.student.query;

import com.muldum.item.adapter.in.web.dto.UsedBudgetResponse;
import com.muldum.item.application.port.in.command.student.query.LoadUsedBudgetQuery;

public interface LoadUsedBudgetUseCase {
    UsedBudgetResponse getUsedBudget(LoadUsedBudgetQuery query);
}

