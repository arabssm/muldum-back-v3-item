package com.muldum.item.application.port.out;

import com.muldum.item.domain.ItemRequest;
import java.util.List;

public interface LoadItemPort {
    List<ItemRequest> findItemsByTeamId(Long teamId);
}
