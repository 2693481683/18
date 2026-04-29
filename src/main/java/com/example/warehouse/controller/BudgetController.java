
package com.example.warehouse.controller;

import com.example.warehouse.dto.BudgetRequest;
import com.example.warehouse.dto.Response;
import com.example.warehouse.entity.Budget;
import com.example.warehouse.service.BudgetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/budgets")
@Tag(name = "预算管理", description = "预算配置和管理接口")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @GetMapping
    @Operation(summary = "获取所有预算")
    public ResponseEntity<Response<List<Budget>>> getAllBudgets() {
        List<Budget> budgets = budgetService.getAll();
        return ResponseEntity.ok(Response.success(budgets));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取预算")
    public ResponseEntity<Response<Budget>> getBudgetById(@PathVariable Long id) {
        Budget budget = budgetService.getById(id);
        return ResponseEntity.ok(Response.success(budget));
    }

    @GetMapping("/warehouse/{warehouseId}")
    @Operation(summary = "根据仓库ID获取预算")
    public ResponseEntity<Response<List<Budget>>> getBudgetsByWarehouse(@PathVariable Long warehouseId) {
        List<Budget> budgets = budgetService.getByWarehouse(warehouseId);
        return ResponseEntity.ok(Response.success(budgets));
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "根据类别获取预算")
    public ResponseEntity<Response<List<Budget>>> getBudgetsByCategory(@PathVariable String category) {
        List<Budget> budgets = budgetService.getByCategory(category);
        return ResponseEntity.ok(Response.success(budgets));
    }

    @PostMapping
    @Operation(summary = "创建预算")
    public ResponseEntity<Response<Budget>> createBudget(@Valid @RequestBody BudgetRequest request) {
        Budget created = budgetService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新预算")
    public ResponseEntity<Response<Budget>> updateBudget(@PathVariable Long id, @Valid @RequestBody BudgetRequest request) {
        Budget updated = budgetService.update(id, request);
        return ResponseEntity.ok(Response.success("更新成功", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除预算")
    public ResponseEntity<Response<Void>> deleteBudget(@PathVariable Long id) {
        budgetService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }

    @GetMapping("/check")
    @Operation(summary = "检查预算是否充足")
    public ResponseEntity<Response<Boolean>> checkBudget(
            @RequestParam Long warehouseId,
            @RequestParam String category,
            @RequestParam BigDecimal amount) {
        boolean result = budgetService.checkBudget(warehouseId, category, amount);
        return ResponseEntity.ok(Response.success(result));
    }

    @GetMapping("/threshold")
    @Operation(summary = "检查预算是否超阈值")
    public ResponseEntity<Response<Boolean>> checkThreshold(
            @RequestParam Long warehouseId,
            @RequestParam String category) {
        boolean result = budgetService.checkThreshold(warehouseId, category);
        return ResponseEntity.ok(Response.success(result));
    }
}
