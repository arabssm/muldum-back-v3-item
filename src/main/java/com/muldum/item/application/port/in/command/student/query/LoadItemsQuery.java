package com.muldum.item.application.port.in.command.student.query;

import lombok.Getter;

@Getter
public class LoadItemsQuery {
    private final Long teamId;

    public LoadItemsQuery(Long teamId) {
        this.teamId = teamId;
    }
}
