package com.muldum.item.application.service.student.query;

import com.muldum.item.adapter.in.web.dto.ProductPreviewResponse;
import com.muldum.item.application.port.in.command.student.query.PreviewProductCommand;
import com.muldum.item.application.port.in.usecase.student.query.PreviewProductUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PreviewProductService implements PreviewProductUseCase {

    @Override
    public ProductPreviewResponse previewProduct(PreviewProductCommand command) {
        // Minimal stub: return values derived from link
        String link = command.getProductLink();
        String name = "Unknown Product";
        Integer price = 0;
        String image = null;
        if (link != null && !link.isBlank()) {
            name = "Preview for " + (link.length() > 30 ? link.substring(0, 30) + "..." : link);
            price = 10000;
            image = "https://image.example.com/preview.png";
        }
        return new ProductPreviewResponse(name, price, image);
    }
}
