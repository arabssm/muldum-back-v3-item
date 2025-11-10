package com.muldum.item.adapter.out.persistence;

import com.muldum.item.application.port.out.LoadUserPort;
import com.muldum.item.domain.UserId;
import com.muldum.item.domain.enums.TeamType;
import org.springframework.stereotype.Component;

@Component
public class LoadUserPersistenceAdapter implements LoadUserPort {

    @Override
    public Long loadUserTeamId(UserId userId) {
        // Minimal stub: return a default team id. Replace with real lookup later.
        return 100L;
    }

    @Override
    public TeamType loadUserTeamType(UserId userId) {
        // Minimal stub: return a default team type. Replace with real lookup later.
        return TeamType.MAJOR;
    }
}

