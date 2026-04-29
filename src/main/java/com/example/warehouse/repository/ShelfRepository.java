
package com.example.warehouse.repository;

import com.example.warehouse.entity.Shelf;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShelfRepository extends JpaRepository<Shelf, Long> {
    Optional<Shelf> findByCode(String code);
    List<Shelf> findByWarehouseId(Long warehouseId);
    List<Shelf> findByWarehouseIdAndStatus(Long warehouseId, String status);
    boolean existsByCode(String code);
}
