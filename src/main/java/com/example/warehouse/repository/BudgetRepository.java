
package com.example.warehouse.repository;

import com.example.warehouse.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    List<Budget> findByWarehouseId(Long warehouseId);
    List<Budget> findByCategory(String category);
    List<Budget> findByWarehouseIdAndCategory(Long warehouseId, String category);
    Optional<Budget> findByWarehouseIdAndCategoryAndPeriodAndPeriodYearAndPeriodMonth(
            Long warehouseId, String category, String period, Integer periodYear, Integer periodMonth);
}
