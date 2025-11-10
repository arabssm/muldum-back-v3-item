package com.muldum.item.application.port.out;

import com.muldum.item.domain.UserId;
import com.muldum.item.domain.enums.TeamType;

public interface LoadUserPort {
    Long loadUserTeamId(UserId userId);
    TeamType loadUserTeamType(UserId userId);
}
