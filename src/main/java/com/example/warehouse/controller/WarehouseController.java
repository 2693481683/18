
package com.example.warehouse.controller;

import com.example.warehouse.dto.Response;
import com.example.warehouse.dto.WarehouseDTO;
import com.example.warehouse.dto.WarehouseRequest;
import com.example.warehouse.service.WarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
@Tag(name = "仓库管理", description = "仓库信息管理接口")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @GetMapping
    @Operation(summary = "获取所有仓库")
    public ResponseEntity<Response<List<WarehouseDTO>>> getAllWarehouses() {
        List<WarehouseDTO> warehouses = warehouseService.getAll();
        return ResponseEntity.ok(Response.success(warehouses));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取仓库")
    public ResponseEntity<Response<WarehouseDTO>> getWarehouseById(@PathVariable Long id) {
        WarehouseDTO warehouse = warehouseService.getById(id);
        return ResponseEntity.ok(Response.success(warehouse));
    }

    @PostMapping
    @Operation(summary = "创建仓库")
    public ResponseEntity<Response<WarehouseDTO>> createWarehouse(@Valid @RequestBody WarehouseRequest request) {
        WarehouseDTO created = warehouseService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新仓库")
    public ResponseEntity<Response<WarehouseDTO>> updateWarehouse(@PathVariable Long id, @Valid @RequestBody WarehouseRequest request) {
        WarehouseDTO updated = warehouseService.update(id, request);
        return ResponseEntity.ok(Response.success("更新成功", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除仓库")
    public ResponseEntity<Response<Void>> deleteWarehouse(@PathVariable Long id) {
        warehouseService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }
}
