
package com.example.warehouse.repository;

import com.example.warehouse.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {
    Optional<Device> findByCode(String code);
    List<Device> findByWarehouseId(Long warehouseId);
    List<Device> findByType(String type);
    List<Device> findByStatus(String status);
    List<Device> findByNextMaintenanceDateBefore(LocalDateTime date);
    boolean existsByCode(String code);
}
