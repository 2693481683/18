
package com.example.warehouse.service;

import com.example.warehouse.dto.DeviceDTO;
import com.example.warehouse.dto.DeviceRequest;
import com.example.warehouse.entity.Device;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.DeviceRepository;
import com.example.warehouse.util.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeviceService {
    @Autowired
    private DeviceRepository deviceRepository;

    public DeviceDTO getById(Long id) {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "设备不存在"));
        return convertToDTO(device);
    }

    public DeviceDTO getByCode(String code) {
        Device device = deviceRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(404, "设备不存在"));
        return convertToDTO(device);
    }

    public List<DeviceDTO> getAll() {
        return deviceRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<DeviceDTO> getByWarehouse(Long warehouseId) {
        return deviceRepository.findByWarehouseId(warehouseId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<DeviceDTO> getByType(String type) {
        return deviceRepository.findByType(type).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<DeviceDTO> getMaintenanceDueDevices() {
        LocalDateTime now = LocalDateTime.now();
        return deviceRepository.findByNextMaintenanceDateBefore(now).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public DeviceDTO create(DeviceRequest request) {
        if (request.getCode() != null && deviceRepository.existsByCode(request.getCode())) {
            throw new BusinessException(400, "设备编码已存在");
        }
        Device device = new Device();
        device.setCode(request.getCode() != null ? request.getCode() : CodeGenerator.generateDeviceCode());
        device.setName(request.getName());
        device.setType(request.getType());
        device.setDescription(request.getDescription());
        device.setWarehouseId(request.getWarehouseId());
        device.setStatus("RUNNING");
        device.setPurchaseDate(request.getPurchaseDate() != null ? request.getPurchaseDate() : LocalDateTime.now());
        device.setLastMaintenanceDate(request.getPurchaseDate());
        device.setNextMaintenanceDate(request.getPurchaseDate() != null ? 
                request.getPurchaseDate().plusMonths(3) : LocalDateTime.now().plusMonths(3));
        device.setMaintenanceCount(0);
        device.setRunningHours(0.0);
        device.setFaultCount(0);
        Device saved = deviceRepository.save(device);
        return convertToDTO(saved);
    }

    public DeviceDTO update(Long id, DeviceRequest request) {
        Device existing = deviceRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "设备不存在"));
        if (request.getCode() != null && !existing.getCode().equals(request.getCode()) &&
            deviceRepository.existsByCode(request.getCode())) {
            throw new BusinessException(400, "设备编码已存在");
        }
        if (request.getCode() != null) existing.setCode(request.getCode());
        if (request.getName() != null) existing.setName(request.getName());
        if (request.getType() != null) existing.setType(request.getType());
        if (request.getDescription() != null) existing.setDescription(request.getDescription());
        if (request.getWarehouseId() != null) existing.setWarehouseId(request.getWarehouseId());
        if (request.getPurchaseDate() != null) existing.setPurchaseDate(request.getPurchaseDate());
        Device saved = deviceRepository.save(existing);
        return convertToDTO(saved);
    }

    public void delete(Long id) {
        if (!deviceRepository.existsById(id)) {
            throw new BusinessException(404, "设备不存在");
        }
        deviceRepository.deleteById(id);
    }

    public DeviceDTO updateStatus(Long id, String status) {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "设备不存在"));
        device.setStatus(status);
        Device saved = deviceRepository.save(device);
        return convertToDTO(saved);
    }

    private DeviceDTO convertToDTO(Device device) {
        DeviceDTO dto = new DeviceDTO();
        dto.setId(device.getId());
        dto.setCode(device.getCode());
        dto.setName(device.getName());
        dto.setType(device.getType());
        dto.setDescription(device.getDescription());
        dto.setWarehouseId(device.getWarehouseId());
        dto.setStatus(device.getStatus());
        dto.setPurchaseDate(device.getPurchaseDate());
        dto.setLastMaintenanceDate(device.getLastMaintenanceDate());
        dto.setNextMaintenanceDate(device.getNextMaintenanceDate());
        dto.setMaintenanceCount(device.getMaintenanceCount());
        dto.setRunningHours(device.getRunningHours());
        dto.setFaultCount(device.getFaultCount());
        dto.setCreatedAt(device.getCreatedAt());
        return dto;
    }
}
