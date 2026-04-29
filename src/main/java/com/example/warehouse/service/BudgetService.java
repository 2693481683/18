
package com.example.warehouse.service;

import com.example.warehouse.dto.BudgetRequest;
import com.example.warehouse.entity.Budget;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.BudgetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BudgetService {
    @Autowired
    private BudgetRepository budgetRepository;

    public Budget getById(Long id) {
        return budgetRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "预算不存在"));
    }

    public List<Budget> getAll() {
        return budgetRepository.findAll();
    }

    public List<Budget> getByWarehouse(Long warehouseId) {
        return budgetRepository.findByWarehouseId(warehouseId);
    }

    public List<Budget> getByCategory(String category) {
        return budgetRepository.findByCategory(category);
    }

    public Budget getByWarehouseAndCategory(Long warehouseId, String category, String period, 
                                            Integer year, Integer month) {
        return budgetRepository.findByWarehouseIdAndCategoryAndPeriodAndPeriodYearAndPeriodMonth(
                warehouseId, category, period, year, month).orElse(null);
    }

    public Budget create(BudgetRequest request) {
        Budget existing = getByWarehouseAndCategory(request.getWarehouseId(), request.getCategory(),
                request.getPeriod(), request.getPeriodYear(), request.getPeriodMonth());
        if (existing != null) {
            throw new BusinessException(400, "该仓库该类别同期预算已存在");
        }
        Budget budget = new Budget();
        budget.setWarehouseId(request.getWarehouseId());
        budget.setCategory(request.getCategory());
        budget.setDescription(request.getDescription());
        budget.setAmount(request.getAmount());
        budget.setUsedAmount(BigDecimal.ZERO);
        budget.setPeriod(request.getPeriod());
        budget.setPeriodYear(request.getPeriodYear());
        budget.setPeriodMonth(request.getPeriodMonth());
        budget.setThresholdPercent(request.getThresholdPercent() != null ? 
                request.getThresholdPercent() : BigDecimal.valueOf(80));
        budget.setStatus("ACTIVE");
        return budgetRepository.save(budget);
    }

    public Budget update(Long id, BudgetRequest request) {
        Budget existing = budgetRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "预算不存在"));
        if (request.getCategory() != null) existing.setCategory(request.getCategory());
        if (request.getDescription() != null) existing.setDescription(request.getDescription());
        if (request.getAmount() != null) existing.setAmount(request.getAmount());
        if (request.getThresholdPercent() != null) existing.setThresholdPercent(request.getThresholdPercent());
        return budgetRepository.save(existing);
    }

    public void delete(Long id) {
        if (!budgetRepository.existsById(id)) {
            throw new BusinessException(404, "预算不存在");
        }
        budgetRepository.deleteById(id);
    }

    public boolean checkBudget(Long warehouseId, String category, BigDecimal amount) {
        Budget budget = getByWarehouseAndCategory(warehouseId, category, "MONTHLY", 
                java.time.LocalDateTime.now().getYear(), java.time.LocalDateTime.now().getMonthValue());
        if (budget == null) {
            budget = getByWarehouseAndCategory(warehouseId, category, "YEARLY", 
                    java.time.LocalDateTime.now().getYear(), null);
        }
        if (budget == null) {
            throw new BusinessException(400, "未配置该类别的预算");
        }
        BigDecimal used = budget.getUsedAmount();
        BigDecimal total = budget.getAmount();
        BigDecimal remaining = total.subtract(used);
        if (amount.compareTo(remaining) > 0) {
            return false;
        }
        return true;
    }

    public boolean checkThreshold(Long warehouseId, String category) {
        Budget budget = getByWarehouseAndCategory(warehouseId, category, "MONTHLY", 
                java.time.LocalDateTime.now().getYear(), java.time.LocalDateTime.now().getMonthValue());
        if (budget == null) {
            budget = getByWarehouseAndCategory(warehouseId, category, "YEARLY", 
                    java.time.LocalDateTime.now().getYear(), null);
        }
        if (budget == null) {
            return false;
        }
        BigDecimal used = budget.getUsedAmount();
        BigDecimal total = budget.getAmount();
        BigDecimal threshold = total.multiply(budget.getThresholdPercent()).divide(BigDecimal.valueOf(100));
        return used.compareTo(threshold) >= 0;
    }

    public Budget useBudget(Long warehouseId, String category, BigDecimal amount) {
        Budget budget = getByWarehouseAndCategory(warehouseId, category, "MONTHLY", 
                java.time.LocalDateTime.now().getYear(), java.time.LocalDateTime.now().getMonthValue());
        if (budget == null) {
            budget = getByWarehouseAndCategory(warehouseId, category, "YEARLY", 
                    java.time.LocalDateTime.now().getYear(), null);
        }
        if (budget == null) {
            throw new BusinessException(400, "未配置该类别的预算");
        }
        BigDecimal newUsed = budget.getUsedAmount().add(amount);
        if (newUsed.compareTo(budget.getAmount()) > 0) {
            throw new BusinessException(400, "预算不足");
        }
        budget.setUsedAmount(newUsed);
        return budgetRepository.save(budget);
    }
}
