
package com.example.warehouse.repository;

import com.example.warehouse.entity.InventoryCheckDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryCheckDetailRepository extends JpaRepository<InventoryCheckDetail, Long> {
    List<InventoryCheckDetail> findByCheckId(Long checkId);
    void deleteByCheckId(Long checkId);
}
