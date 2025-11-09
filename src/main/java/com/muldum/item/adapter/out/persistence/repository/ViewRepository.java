package com.muldum.item.adapter.out.persistence.repository;

import com.muldum.item.adapter.out.persistence.entity.ViewJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ViewRepository extends JpaRepository<ViewJpaEntity, Integer> {
}
