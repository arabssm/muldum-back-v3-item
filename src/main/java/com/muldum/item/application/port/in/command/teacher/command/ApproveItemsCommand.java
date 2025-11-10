package com.muldum.item.application.port.in.command.teacher.command;

import com.muldum.item.adapter.in.web.dto.ApproveItemRequest;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ApproveItemsCommand {
    private final List<ApproveItemRequest> requests;
}

