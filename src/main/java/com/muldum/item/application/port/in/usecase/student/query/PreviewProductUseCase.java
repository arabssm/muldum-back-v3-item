package com.muldum.item.application.port.in.usecase.student.query;

import com.muldum.item.adapter.in.web.dto.ProductPreviewResponse;
import com.muldum.item.application.port.in.command.student.query.PreviewProductCommand;

public interface PreviewProductUseCase {
    ProductPreviewResponse previewProduct(PreviewProductCommand command);
}

