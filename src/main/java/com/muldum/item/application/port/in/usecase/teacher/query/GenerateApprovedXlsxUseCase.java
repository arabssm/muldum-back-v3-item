package com.muldum.item.application.port.in.usecase.teacher.query;

import org.springframework.core.io.InputStreamResource;

public interface GenerateApprovedXlsxUseCase {
    InputStreamResource generateApprovedItemsXlsx();
}

