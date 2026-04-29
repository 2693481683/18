
package com.example.warehouse.repository;

import com.example.warehouse.entity.InventoryCheck;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryCheckRepository extends JpaRepository<InventoryCheck, Long> {
    Optional<InventoryCheck> findByCode(String code);
    List<InventoryCheck> findByWarehouseId(Long warehouseId);
    List<InventoryCheck> findByStatus(String status);
    boolean existsByCode(String code);
}
