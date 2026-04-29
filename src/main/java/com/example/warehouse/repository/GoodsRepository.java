
package com.example.warehouse.repository;

import com.example.warehouse.entity.Goods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GoodsRepository extends JpaRepository<Goods, Long> {
    Optional<Goods> findByCode(String code);
    List<Goods> findByWarehouseId(Long warehouseId);
    List<Goods> findByCategory(String category);
    List<Goods> findByWarehouseIdAndCategory(Long warehouseId, String category);
    List<Goods> findByQuantityLessThan(Integer quantity);
    boolean existsByCode(String code);
}
