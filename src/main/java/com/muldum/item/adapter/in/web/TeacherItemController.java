package com.muldum.item.adapter.in.web;

import com.muldum.item.adapter.in.web.dto.*;
import com.muldum.item.application.port.in.command.teacher.command.ApproveItemsCommand;
import com.muldum.item.application.port.in.command.teacher.command.RegisterDeliveryNumberCommand;
import com.muldum.item.application.port.in.command.teacher.command.RejectItemsCommand;
import com.muldum.item.application.port.in.command.teacher.command.UpdateFinalItemCommand;
import com.muldum.item.application.port.in.command.teacher.query.LoadTeacherItemsQuery;
import com.muldum.item.application.port.in.usecase.teacher.command.RegisterDeliveryNumberUseCase;
import com.muldum.item.application.port.in.usecase.teacher.command.RejectItemsUseCase;
import com.muldum.item.application.port.in.usecase.teacher.command.UpdateFinalItemUseCase;
import com.muldum.item.application.port.in.usecase.teacher.query.LoadTeacherItemsUseCase;
import com.muldum.item.application.port.in.usecase.teacher.command.ApproveItemsUseCase;
import com.muldum.item.application.port.in.usecase.teacher.query.GenerateApprovedXlsxUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tch/items")
public class TeacherItemController {

    private final LoadTeacherItemsUseCase loadTeacherItemsUseCase;
    private final GenerateApprovedXlsxUseCase generateApprovedXlsxUseCase;
    private final ApproveItemsUseCase approveItemsUseCase;
    private final RejectItemsUseCase rejectItemsUseCase;
    private final RegisterDeliveryNumberUseCase registerDeliveryNumberUseCase;
    private final UpdateFinalItemUseCase updateFinalItemUseCase;

    @GetMapping("/xlsx")
    public ResponseEntity<InputStreamResource> downloadApprovedXlsx() {
        InputStreamResource resource = generateApprovedXlsxUseCase.generateApprovedItemsXlsx();
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=approved_items.xlsx");
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }

    @GetMapping("/")
    public ResponseEntity<List<TeacherItemResponse>> getPendingItems() {
        List<TeacherItemResponse> resp = loadTeacherItemsUseCase.findItems(LoadTeacherItemsQuery.builder().build());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/approved")
    public ResponseEntity<List<TeacherItemResponse>> getApprovedItems() {
        List<TeacherItemResponse> resp = loadTeacherItemsUseCase.findItems(
                LoadTeacherItemsQuery.builder().status(null).build());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/not-approved")
    public ResponseEntity<List<TeacherItemResponse>> getNotApprovedItems() {
        List<TeacherItemResponse> resp = loadTeacherItemsUseCase.findItems(LoadTeacherItemsQuery.builder().build());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/rejected")
    public ResponseEntity<List<TeacherItemResponse>> getRejectedItems() {
        List<TeacherItemResponse> resp = loadTeacherItemsUseCase.findItems(
                LoadTeacherItemsQuery.builder().status(null).build());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{teamId}")
    public ResponseEntity<List<TeacherItemResponse>> getItemsByTeam(@PathVariable Long teamId) {
        List<TeacherItemResponse> resp = loadTeacherItemsUseCase.findItems(
                LoadTeacherItemsQuery.builder().teamId(teamId).build());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{teamId}/not-approved")
    public ResponseEntity<List<TeacherItemResponse>> getNotApprovedByTeam(@PathVariable Long teamId) {
        List<TeacherItemResponse> resp = loadTeacherItemsUseCase.findItems(
                LoadTeacherItemsQuery.builder().teamId(teamId).build());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{teamId}/approved")
    public ResponseEntity<List<TeacherItemResponse>> getApprovedByTeam(@PathVariable Long teamId) {
        List<TeacherItemResponse> resp = loadTeacherItemsUseCase.findItems(
                LoadTeacherItemsQuery.builder().teamId(teamId).build());
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{teamId}/rejected")
    public ResponseEntity<List<TeacherItemResponse>> getRejectedByTeam(@PathVariable Long teamId) {
        List<TeacherItemResponse> resp = loadTeacherItemsUseCase.findItems(
                LoadTeacherItemsQuery.builder().teamId(teamId).build());
        return ResponseEntity.ok(resp);
    }

    @PatchMapping("/reject")
    public ResponseEntity<ItemActionResponse> rejectItems(@RequestBody List<RejectItemRequest> requests) {
        ItemActionResponse resp = rejectItemsUseCase.rejectItems(RejectItemsCommand.builder().requests(requests).build());
        return ResponseEntity.ok(resp);
    }

    @PatchMapping("/submit")
    public ResponseEntity<ItemActionResponse> approveItems(@RequestBody List<ApproveItemRequest> requests) {
        ItemActionResponse resp = approveItemsUseCase.approveItems(ApproveItemsCommand.builder().requests(requests).build());
        return ResponseEntity.ok(resp);
    }

    @PatchMapping("/delivery_num")
    public ResponseEntity<DeliveryNumberResponse> registerDelivery(@RequestBody DeliveryNumberRequest request) {
        DeliveryNumberResponse resp = registerDeliveryNumberUseCase.registerDelivery(RegisterDeliveryNumberCommand.builder()
                .itemId(request.getItemId())
                .deliveryNumber(request.getDeliveryNumber())
                .build());
        return ResponseEntity.ok(resp);
    }

    @PatchMapping("/{itemId}")
    public ResponseEntity<ItemActionResponse> updateFinalItem(@PathVariable String itemId,
                                                              @RequestBody UpdateItemRequest request) {
        ItemActionResponse resp = updateFinalItemUseCase.updateItem(UpdateFinalItemCommand.builder()
                .itemId(itemId)
                .itemName(request.getItemName())
                .itemPrice(request.getItemPrice())
                .itemCount(request.getItemCount())
                .build());
        return ResponseEntity.ok(resp);
    }
}

