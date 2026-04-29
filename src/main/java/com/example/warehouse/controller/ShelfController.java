
package com.example.warehouse.controller;

import com.example.warehouse.dto.Response;
import com.example.warehouse.dto.ShelfRequest;
import com.example.warehouse.entity.Shelf;
import com.example.warehouse.service.ShelfService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shelves")
@Tag(name = "货架管理", description = "货架信息管理接口")
public class ShelfController {

    @Autowired
    private ShelfService shelfService;

    @GetMapping
    @Operation(summary = "获取所有货架")
    public ResponseEntity<Response<List<Shelf>>> getAllShelves() {
        List<Shelf> shelves = shelfService.getAll();
        return ResponseEntity.ok(Response.success(shelves));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取货架")
    public ResponseEntity<Response<Shelf>> getShelfById(@PathVariable Long id) {
        Shelf shelf = shelfService.getById(id);
        return ResponseEntity.ok(Response.success(shelf));
    }

    @GetMapping("/warehouse/{warehouseId}")
    @Operation(summary = "根据仓库ID获取货架")
    public ResponseEntity<Response<List<Shelf>>> getShelvesByWarehouse(@PathVariable Long warehouseId) {
        List<Shelf> shelves = shelfService.getByWarehouse(warehouseId);
        return ResponseEntity.ok(Response.success(shelves));
    }

    @PostMapping
    @Operation(summary = "创建货架")
    public ResponseEntity<Response<Shelf>> createShelf(@Valid @RequestBody ShelfRequest request) {
        Shelf created = shelfService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新货架")
    public ResponseEntity<Response<Shelf>> updateShelf(@PathVariable Long id, @Valid @RequestBody ShelfRequest request) {
        Shelf updated = shelfService.update(id, request);
        return ResponseEntity.ok(Response.success("更新成功", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除货架")
    public ResponseEntity<Response<Void>> deleteShelf(@PathVariable Long id) {
        shelfService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }
}
