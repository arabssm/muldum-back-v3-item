package com.muldum.item.application.service.teacher.command;

import com.muldum.item.adapter.in.web.dto.TeacherItemResponse;
import com.muldum.item.application.port.in.command.teacher.query.LoadTeacherItemsQuery;
import com.muldum.item.application.port.in.usecase.teacher.query.LoadTeacherItemsUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class LoadTeacherItemsService implements LoadTeacherItemsUseCase {

    @Override
    public List<TeacherItemResponse> findItems(LoadTeacherItemsQuery query) {
        return Collections.emptyList();
    }
}

