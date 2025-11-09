package com.muldum.item.adapter.out.persistence.mapper;

import com.muldum.item.adapter.out.persistence.entity.ViewJpaEntity;
import com.muldum.item.domain.UserId;
import com.muldum.item.domain.View;
import org.springframework.stereotype.Component;

@Component
public class ViewMapper {

    public View mapToDomainEntity(ViewJpaEntity viewJpaEntity) {
        return new View(
                viewJpaEntity.getId(),
                new UserId(viewJpaEntity.getViewer()),
                viewJpaEntity.getViewedItemId(),
                viewJpaEntity.getWatchedAt()
        );
    }

    public ViewJpaEntity mapToJpaEntity(View view) {
        return new ViewJpaEntity(
                view.getId(),
                view.getViewer().getValue(),
                view.getViewedItemId(),
                view.getWatchedAt()
        );
    }
}
