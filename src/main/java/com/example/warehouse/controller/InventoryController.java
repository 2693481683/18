
package com.example.warehouse.controller;

import com.example.warehouse.dto.InventoryOperationRequest;
import com.example.warehouse.dto.Response;
import com.example.warehouse.entity.InventoryOperation;
import com.example.warehouse.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@Tag(name = "库存管理", description = "库存操作管理接口")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping
    @Operation(summary = "获取所有库存操作记录")
    public ResponseEntity<Response<List<InventoryOperation>>> getAllOperations() {
        List<InventoryOperation> operations = inventoryService.getAll();
        return ResponseEntity.ok(Response.success(operations));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取库存操作记录")
    public ResponseEntity<Response<InventoryOperation>> getOperationById(@PathVariable Long id) {
        InventoryOperation operation = inventoryService.getById(id);
        return ResponseEntity.ok(Response.success(operation));
    }

    @GetMapping("/warehouse/{warehouseId}")
    @Operation(summary = "根据仓库ID获取库存操作记录")
    public ResponseEntity<Response<List<InventoryOperation>>> getOperationsByWarehouse(@PathVariable Long warehouseId) {
        List<InventoryOperation> operations = inventoryService.getByWarehouse(warehouseId);
        return ResponseEntity.ok(Response.success(operations));
    }

    @GetMapping("/goods/{goodsId}")
    @Operation(summary = "根据货物ID获取库存操作记录")
    public ResponseEntity<Response<List<InventoryOperation>>> getOperationsByGoods(@PathVariable Long goodsId) {
        List<InventoryOperation> operations = inventoryService.getByGoods(goodsId);
        return ResponseEntity.ok(Response.success(operations));
    }

    @GetMapping("/type/{type}")
    @Operation(summary = "根据类型获取库存操作记录")
    public ResponseEntity<Response<List<InventoryOperation>>> getOperationsByType(@PathVariable String type) {
        List<InventoryOperation> operations = inventoryService.getByType(type);
        return ResponseEntity.ok(Response.success(operations));
    }

    @PostMapping
    @Operation(summary = "创建库存操作")
    public ResponseEntity<Response<InventoryOperation>> createOperation(@Valid @RequestBody InventoryOperationRequest request) {
        InventoryOperation created = inventoryService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除库存操作记录")
    public ResponseEntity<Response<Void>> deleteOperation(@PathVariable Long id) {
        inventoryService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }
}
