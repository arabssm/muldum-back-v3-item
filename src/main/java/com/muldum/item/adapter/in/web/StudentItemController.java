package com.muldum.item.adapter.in.web;

import com.muldum.item.adapter.in.web.dto.ItemListResponse;
import com.muldum.item.application.port.in.CreateItemRequestUseCase;
import com.muldum.item.application.port.in.LoadItemUseCase;
import com.muldum.item.application.port.in.LoadItemsQuery;
import com.muldum.item.domain.ItemRequest;
import com.muldum.item.global.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/std/items")
public class StudentItemController {

    private final LoadItemUseCase loadItemUseCase;
    private final CreateItemRequestUseCase createItemRequestUseCase;

    @GetMapping("/")
    public ResponseEntity<List<ItemListResponse>> getTeamItems(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        LoadItemsQuery query = new LoadItemsQuery(userDetails.getTeamId());
        List<ItemRequest> itemRequests = loadItemUseCase.findItemsByTeam(query);
        List<ItemListResponse> response = itemRequests.stream()
                .map(item -> ItemListResponse.of(
                        item.getId(),
                        item.getProductInfo().getName(),
                        item.getProductInfo().getPrice(),
                        item.getProductInfo().getQuantity(),
                        item.getProductInfo().getImage(),
                        item.getStatus()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
}
