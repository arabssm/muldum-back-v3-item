package com.muldum.item.application.port.out;

import com.muldum.item.adapter.out.persistence.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<ItemEntity, Long> {
}
