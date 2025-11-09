package com.muldum.item.adapter.out.persistence.repository;

import com.muldum.item.adapter.out.persistence.entity.ItemJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<ItemJpaEntity, String> {
    List<ItemJpaEntity> findByTeamId(Long teamId);
}
