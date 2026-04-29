
package com.example.warehouse.controller;

import com.example.warehouse.dto.InventoryCheckDTO;
import com.example.warehouse.dto.InventoryCheckRequest;
import com.example.warehouse.dto.Response;
import com.example.warehouse.service.InventoryCheckService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory-check")
@Tag(name = "盘点管理", description = "库存盘点管理接口")
public class InventoryCheckController {

    @Autowired
    private InventoryCheckService checkService;

    @GetMapping
    @Operation(summary = "获取所有盘点记录")
    public ResponseEntity<Response<List<InventoryCheckDTO>>> getAllChecks() {
        List<InventoryCheckDTO> checks = checkService.getAll();
        return ResponseEntity.ok(Response.success(checks));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取盘点记录")
    public ResponseEntity<Response<InventoryCheckDTO>> getCheckById(@PathVariable Long id) {
        InventoryCheckDTO check = checkService.getById(id);
        return ResponseEntity.ok(Response.success(check));
    }

    @GetMapping("/warehouse/{warehouseId}")
    @Operation(summary = "根据仓库ID获取盘点记录")
    public ResponseEntity<Response<List<InventoryCheckDTO>>> getChecksByWarehouse(@PathVariable Long warehouseId) {
        List<InventoryCheckDTO> checks = checkService.getByWarehouse(warehouseId);
        return ResponseEntity.ok(Response.success(checks));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "根据状态获取盘点记录")
    public ResponseEntity<Response<List<InventoryCheckDTO>>> getChecksByStatus(@PathVariable String status) {
        List<InventoryCheckDTO> checks = checkService.getByStatus(status);
        return ResponseEntity.ok(Response.success(checks));
    }

    @PostMapping
    @Operation(summary = "创建盘点任务")
    public ResponseEntity<Response<InventoryCheckDTO>> createCheck(@Valid @RequestBody InventoryCheckRequest request) {
        InventoryCheckDTO created = checkService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PatchMapping("/{id}/complete")
    @Operation(summary = "完成盘点")
    public ResponseEntity<Response<InventoryCheckDTO>> completeCheck(@PathVariable Long id) {
        InventoryCheckDTO updated = checkService.complete(id);
        return ResponseEntity.ok(Response.success("盘点完成", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除盘点记录")
    public ResponseEntity<Response<Void>> deleteCheck(@PathVariable Long id) {
        checkService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }
}
