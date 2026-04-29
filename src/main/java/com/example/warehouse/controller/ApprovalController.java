
package com.example.warehouse.controller;

import com.example.warehouse.dto.ApprovalDTO;
import com.example.warehouse.dto.ApprovalRequest;
import com.example.warehouse.dto.Response;
import com.example.warehouse.service.ApprovalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/approvals")
@Tag(name = "审批管理", description = "审批流程管理接口")
public class ApprovalController {

    @Autowired
    private ApprovalService approvalService;

    @GetMapping
    @Operation(summary = "获取所有审批记录")
    public ResponseEntity<Response<List<ApprovalDTO>>> getAllApprovals() {
        List<ApprovalDTO> approvals = approvalService.getAll();
        return ResponseEntity.ok(Response.success(approvals));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取审批记录")
    public ResponseEntity<Response<ApprovalDTO>> getApprovalById(@PathVariable Long id) {
        ApprovalDTO approval = approvalService.getById(id);
        return ResponseEntity.ok(Response.success(approval));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "根据用户ID获取审批记录")
    public ResponseEntity<Response<List<ApprovalDTO>>> getApprovalsByUser(@PathVariable Long userId) {
        List<ApprovalDTO> approvals = approvalService.getByRequestUser(userId);
        return ResponseEntity.ok(Response.success(approvals));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "根据状态获取审批记录")
    public ResponseEntity<Response<List<ApprovalDTO>>> getApprovalsByStatus(@PathVariable String status) {
        List<ApprovalDTO> approvals = approvalService.getByStatus(status);
        return ResponseEntity.ok(Response.success(approvals));
    }

    @PostMapping
    @Operation(summary = "创建审批申请")
    public ResponseEntity<Response<ApprovalDTO>> createApproval(@Valid @RequestBody ApprovalRequest request) {
        ApprovalDTO created = approvalService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PatchMapping("/{id}/approve")
    @Operation(summary = "审批通过")
    public ResponseEntity<Response<ApprovalDTO>> approve(@PathVariable Long id, @RequestParam Long approvedBy) {
        ApprovalDTO updated = approvalService.approve(id, approvedBy);
        return ResponseEntity.ok(Response.success("审批通过", updated));
    }

    @PatchMapping("/{id}/reject")
    @Operation(summary = "审批拒绝")
    public ResponseEntity<Response<ApprovalDTO>> reject(
            @PathVariable Long id,
            @RequestParam Long rejectedBy,
            @RequestParam String reason) {
        ApprovalDTO updated = approvalService.reject(id, rejectedBy, reason);
        return ResponseEntity.ok(Response.success("审批拒绝", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除审批记录")
    public ResponseEntity<Response<Void>> deleteApproval(@PathVariable Long id) {
        approvalService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }
}
