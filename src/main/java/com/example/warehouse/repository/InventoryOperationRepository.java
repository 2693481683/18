
package com.example.warehouse.repository;

import com.example.warehouse.entity.InventoryOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryOperationRepository extends JpaRepository<InventoryOperation, Long> {
    Optional<InventoryOperation> findByCode(String code);
    List<InventoryOperation> findByWarehouseId(Long warehouseId);
    List<InventoryOperation> findByGoodsId(Long goodsId);
    List<InventoryOperation> findByType(String type);
    List<InventoryOperation> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
    boolean existsByCode(String code);
}
