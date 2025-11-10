package com.muldum.item.application.service.teacher.query;

import com.muldum.item.application.port.in.usecase.teacher.query.GenerateApprovedXlsxUseCase;
import org.springframework.core.io.InputStreamResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;

@Service
@Transactional(readOnly = true)
public class GenerateApprovedXlsxService implements GenerateApprovedXlsxUseCase {

    @Override
    public InputStreamResource generateApprovedItemsXlsx() {
        // Return empty XLSX stream as a stub
        byte[] empty = new byte[0];
        return new InputStreamResource(new ByteArrayInputStream(empty));
    }
}

