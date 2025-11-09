package com.muldum.item.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
@AllArgsConstructor
public class View {
    private final Integer id;
    private final UserId viewer;
    private final String viewedItemId;
    private final LocalDateTime watchedAt;
}
