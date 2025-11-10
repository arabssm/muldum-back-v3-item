package com.muldum.item.application.port.in.usecase.teacher.query;

import com.muldum.item.adapter.in.web.dto.TeacherItemResponse;
import com.muldum.item.application.port.in.command.teacher.query.LoadTeacherItemsQuery;

import java.util.List;

public interface LoadTeacherItemsUseCase {
    List<TeacherItemResponse> findItems(LoadTeacherItemsQuery query);
}
