
package com.example.warehouse.repository;

import com.example.warehouse.entity.DeviceMaintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceMaintenanceRepository extends JpaRepository<DeviceMaintenance, Long> {
    Optional<DeviceMaintenance> findByCode(String code);
    List<DeviceMaintenance> findByDeviceId(Long deviceId);
    List<DeviceMaintenance> findByStatus(String status);
    boolean existsByCode(String code);
}
