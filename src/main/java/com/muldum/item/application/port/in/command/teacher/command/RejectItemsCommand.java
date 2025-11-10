package com.muldum.item.application.port.in.command.teacher.command;

import com.muldum.item.adapter.in.web.dto.RejectItemRequest;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class RejectItemsCommand {
    private final List<RejectItemRequest> requests;
}

