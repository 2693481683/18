
package com.example.warehouse.controller;

import com.example.warehouse.dto.GoodsDTO;
import com.example.warehouse.dto.GoodsRequest;
import com.example.warehouse.dto.Response;
import com.example.warehouse.service.GoodsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goods")
@Tag(name = "货物管理", description = "货物信息管理接口")
public class GoodsController {

    @Autowired
    private GoodsService goodsService;

    @GetMapping
    @Operation(summary = "获取所有货物")
    public ResponseEntity<Response<List<GoodsDTO>>> getAllGoods() {
        List<GoodsDTO> goods = goodsService.getAll();
        return ResponseEntity.ok(Response.success(goods));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取货物")
    public ResponseEntity<Response<GoodsDTO>> getGoodsById(@PathVariable Long id) {
        GoodsDTO goods = goodsService.getById(id);
        return ResponseEntity.ok(Response.success(goods));
    }

    @GetMapping("/warehouse/{warehouseId}")
    @Operation(summary = "根据仓库ID获取货物")
    public ResponseEntity<Response<List<GoodsDTO>>> getGoodsByWarehouse(@PathVariable Long warehouseId) {
        List<GoodsDTO> goods = goodsService.getByWarehouse(warehouseId);
        return ResponseEntity.ok(Response.success(goods));
    }

    @GetMapping("/low-stock")
    @Operation(summary = "获取库存短缺的货物")
    public ResponseEntity<Response<List<GoodsDTO>>> getLowStockGoods() {
        List<GoodsDTO> goods = goodsService.getLowStockGoods();
        return ResponseEntity.ok(Response.success(goods));
    }

    @PostMapping
    @Operation(summary = "创建货物")
    public ResponseEntity<Response<GoodsDTO>> createGoods(@Valid @RequestBody GoodsRequest request) {
        GoodsDTO created = goodsService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新货物")
    public ResponseEntity<Response<GoodsDTO>> updateGoods(@PathVariable Long id, @Valid @RequestBody GoodsRequest request) {
        GoodsDTO updated = goodsService.update(id, request);
        return ResponseEntity.ok(Response.success("更新成功", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除货物")
    public ResponseEntity<Response<Void>> deleteGoods(@PathVariable Long id) {
        goodsService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }

    @PatchMapping("/{id}/quantity")
    @Operation(summary = "更新货物数量")
    public ResponseEntity<Response<GoodsDTO>> updateQuantity(@PathVariable Long id, @RequestParam Integer quantity) {
        GoodsDTO updated = goodsService.updateQuantity(id, quantity);
        return ResponseEntity.ok(Response.success("更新成功", updated));
    }
}
