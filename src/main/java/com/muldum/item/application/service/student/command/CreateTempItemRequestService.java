package com.muldum.item.application.service.student.command;

import com.muldum.item.adapter.in.web.dto.ItemResponse;
import com.muldum.item.application.port.in.command.student.command.CreateTempItemRequestCommand;
import com.muldum.item.application.port.in.usecase.student.command.CreateTempItemRequestUseCase;
import com.muldum.item.application.port.out.LoadUserPort;
import com.muldum.item.application.port.out.SaveItemPort;
import com.muldum.item.domain.ItemRequest;
import com.muldum.item.domain.ProductInfo;
import com.muldum.item.domain.RequestDetails;
import com.muldum.item.domain.enums.ItemSource;
import com.muldum.item.domain.enums.ItemStatus;
import com.muldum.item.domain.enums.TeamType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateTempItemRequestService implements CreateTempItemRequestUseCase {

    private final SaveItemPort saveItemPort;
    private final LoadUserPort loadUserPort; // Assuming this port exists to get user/team info

    @Override
    public ItemResponse createTempItemRequest(CreateTempItemRequestCommand command) {
        // In a real scenario, you would fetch teamId and teamType based on requesterUserId
        // For now, using dummy values or fetching from a placeholder
        // Assuming LoadUserPort can provide team information
        Long teamId = loadUserPort.loadUserTeamId(command.getRequesterUserId());
        TeamType teamType = loadUserPort.loadUserTeamType(command.getRequesterUserId());

        ProductInfo productInfo = ProductInfo.builder()
                .name(command.getItemName())
                .quantity(command.getItemCount())
                .price(String.valueOf(command.getItemPrice())) // Convert Integer to String for ProductInfo price
                .link(command.getItemImage())
                .itemSource(ItemSource.OTHER) // Default to OTHER for now, can be determined by link later
                .description(null) // No direct reason field in new API
                .build();

        RequestDetails requestDetails = RequestDetails.builder()
                .reason(null) // No direct reason field in new API
                .build();

        ItemRequest itemRequest = ItemRequest.builder()
                .id(UUID.randomUUID().toString()) // Generate a unique ID
                .teamId(teamId)
                .requesterUserId(command.getRequesterUserId())
                .productInfo(productInfo)
                .status(ItemStatus.INTEMP) // Set status to INTEMP for temporary storage
                .teamType(teamType)
                .requestDetails(requestDetails)
                .build();

        saveItemPort.saveItem(itemRequest);

        return ItemResponse.success("임시 저장이 완료되었습니다.");
    }
}
