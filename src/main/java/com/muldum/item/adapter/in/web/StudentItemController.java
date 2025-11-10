package com.muldum.item.adapter.in.web;

import com.muldum.item.adapter.in.web.dto.*;
import com.muldum.item.adapter.in.web.mapper.StudentItemMapper;
import com.muldum.item.application.port.in.command.student.command.CreateTempItemRequestCommand;
import com.muldum.item.application.port.in.command.student.command.DeleteTempItemCommand;
import com.muldum.item.application.port.in.command.student.command.FinalSubmitCommand;
import com.muldum.item.application.port.in.command.student.command.UpdateTempItemCommand;
import com.muldum.item.application.port.in.command.student.query.*;
import com.muldum.item.application.port.in.usecase.student.command.UpdateTempItemUseCase;
import com.muldum.item.application.port.in.usecase.student.query.*;
import com.muldum.item.application.port.in.usecase.student.command.CreateTempItemRequestUseCase;
import com.muldum.item.application.port.in.usecase.student.command.DeleteTempItemUseCase;
import com.muldum.item.application.port.in.usecase.student.command.FinalSubmitUseCase;
import com.muldum.item.domain.ItemRequest;
import com.muldum.item.global.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/std/items")
public class StudentItemController {

    private final LoadItemUseCase loadItemUseCase;
    private final CreateTempItemRequestUseCase createTempItemRequestUseCase;
    private final PreviewProductUseCase previewProductUseCase;
    private final LoadTempItemsUseCase loadTempItemsUseCase;
    private final DeleteTempItemUseCase deleteTempItemUseCase;
    private final UpdateTempItemUseCase updateTempItemUseCase;
    private final FinalSubmitUseCase finalSubmitUseCase;
    private final LoadStatusesUseCase loadStatusesUseCase;
    private final LoadUsedBudgetUseCase loadUsedBudgetUseCase;
    private final StudentItemMapper studentItemMapper;

    @GetMapping("/")
    public ResponseEntity<List<ItemListResponse>> getTeamItems(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        LoadItemsQuery query = studentItemMapper.toLoadItemsQuery(userDetails.getTeamId());
        List<ItemRequest> itemRequests = loadItemUseCase.findItemsByTeam(query);
        List<ItemListResponse> response = studentItemMapper.toItemListResponses(itemRequests);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/temp")
    public ResponseEntity<ItemResponse> createTempItem(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody TempItemRequest request
    ) {
        CreateTempItemRequestCommand command = studentItemMapper.toCreateTempItemRequestCommand(
                userDetails.getUserId(),
                request
        );
        ItemResponse response = createTempItemRequestUseCase.createTempItemRequest(command);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/preview")
    public ResponseEntity<ProductPreviewResponse> previewProduct(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody ProductPreviewRequest request
    ) {
        PreviewProductCommand command = studentItemMapper.toPreviewProductCommand(request.getProductLink());
        ProductPreviewResponse resp = previewProductUseCase.previewProduct(command);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/temp")
    public ResponseEntity<List<TempItemListResponse>> getTempItems(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        LoadTempItemsQuery query = studentItemMapper.toLoadTempItemsQuery(userDetails.getTeamId());
        List<TempItemListResponse> resp = loadTempItemsUseCase.findTempItems(query);
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/temp/{itemId}")
    public ResponseEntity<ItemResponse> deleteTempItem(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String itemId
    ) {
        DeleteTempItemCommand command = studentItemMapper.toDeleteTempItemCommand(
                userDetails.getUserId(),
                itemId
        );
        ItemResponse resp = deleteTempItemUseCase.deleteTempItem(command);
        return ResponseEntity.ok(resp);
    }

    @PatchMapping("/{itemId}")
    public ResponseEntity<ItemResponse> updateTempItem(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String itemId,
            @RequestBody TempItemRequest request
    ) {
        UpdateTempItemCommand command = studentItemMapper.toUpdateTempItemCommand(
                userDetails.getUserId(),
                itemId,
                request
        );
        ItemResponse resp = updateTempItemUseCase.updateTempItem(command);
        return ResponseEntity.ok(resp);
    }

    @PatchMapping("/")
    public ResponseEntity<ItemResponse> finalSubmit(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        FinalSubmitCommand command = studentItemMapper.toFinalSubmitCommand(
                userDetails.getUserId(),
                userDetails.getTeamId()
        );
        ItemResponse resp = finalSubmitUseCase.finalSubmit(command);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/statuses")
    public ResponseEntity<List<ItemStatusResponse>> getStatuses(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        LoadStatusesQuery query = studentItemMapper.toLoadStatusesQuery(userDetails.getUserId());
        List<ItemStatusResponse> resp = loadStatusesUseCase.findStatuses(query);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/money")
    public ResponseEntity<UsedBudgetResponse> getUsedBudget(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        LoadUsedBudgetQuery query = studentItemMapper.toLoadUsedBudgetQuery(userDetails.getTeamId());
        UsedBudgetResponse resp = loadUsedBudgetUseCase.getUsedBudget(query);
        return ResponseEntity.ok(resp);
    }
}
