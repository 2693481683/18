
package com.example.warehouse.service;

import com.example.warehouse.dto.DeviceMaintenanceRequest;
import com.example.warehouse.entity.Device;
import com.example.warehouse.entity.DeviceMaintenance;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.DeviceMaintenanceRepository;
import com.example.warehouse.repository.DeviceRepository;
import com.example.warehouse.util.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeviceMaintenanceService {
    @Autowired
    private DeviceMaintenanceRepository maintenanceRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    public DeviceMaintenance getById(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "维保记录不存在"));
    }

    public DeviceMaintenance getByCode(String code) {
        return maintenanceRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(404, "维保记录不存在"));
    }

    public List<DeviceMaintenance> getAll() {
        return maintenanceRepository.findAll();
    }

    public List<DeviceMaintenance> getByDevice(Long deviceId) {
        return maintenanceRepository.findByDeviceId(deviceId);
    }

    public List<DeviceMaintenance> getByStatus(String status) {
        return maintenanceRepository.findByStatus(status);
    }

    @Transactional
    public DeviceMaintenance create(DeviceMaintenanceRequest request) {
        Device device = deviceRepository.findById(request.getDeviceId())
                .orElseThrow(() -> new BusinessException(404, "设备不存在"));
        DeviceMaintenance maintenance = new DeviceMaintenance();
        maintenance.setCode(CodeGenerator.generateMaintenanceCode());
        maintenance.setDeviceId(request.getDeviceId());
        maintenance.setType(request.getType());
        maintenance.setDescription(request.getDescription());
        maintenance.setStatus("PENDING");
        maintenance.setOperatorId(request.getOperatorId());
        maintenance.setStartTime(request.getStartTime());
        DeviceMaintenance saved = maintenanceRepository.save(maintenance);
        return saved;
    }

    @Transactional
    public DeviceMaintenance complete(Long id, LocalDateTime endTime, java.math.BigDecimal cost) {
        DeviceMaintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "维保记录不存在"));
        if (!"PENDING".equals(maintenance.getStatus())) {
            throw new BusinessException(400, "维保状态不允许操作");
        }
        maintenance.setStatus("COMPLETED");
        maintenance.setEndTime(endTime);
        maintenance.setCost(cost);
        Device device = deviceRepository.findById(maintenance.getDeviceId()).orElse(null);
        if (device != null) {
            device.setLastMaintenanceDate(endTime);
            device.setNextMaintenanceDate(endTime.plusMonths(3));
            device.setMaintenanceCount(device.getMaintenanceCount() + 1);
            device.setStatus("RUNNING");
            deviceRepository.save(device);
        }
        return maintenanceRepository.save(maintenance);
    }

    @Transactional
    public DeviceMaintenance reportFault(Long deviceId, Long operatorId, String description) {
        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new BusinessException(404, "设备不存在"));
        device.setStatus("FAULT");
        device.setFaultCount(device.getFaultCount() + 1);
        deviceRepository.save(device);
        DeviceMaintenance maintenance = new DeviceMaintenance();
        maintenance.setCode(CodeGenerator.generateMaintenanceCode());
        maintenance.setDeviceId(deviceId);
        maintenance.setType("REPAIR");
        maintenance.setDescription(description);
        maintenance.setStatus("PENDING");
        maintenance.setOperatorId(operatorId);
        return maintenanceRepository.save(maintenance);
    }

    public void delete(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new BusinessException(404, "维保记录不存在");
        }
        maintenanceRepository.deleteById(id);
    }
}
