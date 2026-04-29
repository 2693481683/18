
package com.example.warehouse.service;

import com.example.warehouse.dto.WarehouseDTO;
import com.example.warehouse.dto.WarehouseRequest;
import com.example.warehouse.entity.Warehouse;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.WarehouseRepository;
import com.example.warehouse.util.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WarehouseService {
    @Autowired
    private WarehouseRepository warehouseRepository;

    public WarehouseDTO getById(Long id) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "仓库不存在"));
        return convertToDTO(warehouse);
    }

    public WarehouseDTO getByCode(String code) {
        Warehouse warehouse = warehouseRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(404, "仓库不存在"));
        return convertToDTO(warehouse);
    }

    public List<WarehouseDTO> getAll() {
        return warehouseRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public WarehouseDTO create(WarehouseRequest request) {
        if (request.getCode() != null && warehouseRepository.existsByCode(request.getCode())) {
            throw new BusinessException(400, "仓库编码已存在");
        }
        Warehouse warehouse = new Warehouse();
        warehouse.setCode(request.getCode() != null ? request.getCode() : CodeGenerator.generateWarehouseCode());
        warehouse.setName(request.getName());
        warehouse.setAddress(request.getAddress());
        warehouse.setDescription(request.getDescription());
        warehouse.setCapacity(request.getCapacity());
        warehouse.setUsedCapacity(0);
        warehouse.setStatus("NORMAL");
        Warehouse saved = warehouseRepository.save(warehouse);
        return convertToDTO(saved);
    }

    public WarehouseDTO update(Long id, WarehouseRequest request) {
        Warehouse existing = warehouseRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "仓库不存在"));
        if (request.getCode() != null && !existing.getCode().equals(request.getCode()) &&
            warehouseRepository.existsByCode(request.getCode())) {
            throw new BusinessException(400, "仓库编码已存在");
        }
        if (request.getCode() != null) existing.setCode(request.getCode());
        if (request.getName() != null) existing.setName(request.getName());
        if (request.getAddress() != null) existing.setAddress(request.getAddress());
        if (request.getDescription() != null) existing.setDescription(request.getDescription());
        if (request.getCapacity() != null) existing.setCapacity(request.getCapacity());
        Warehouse saved = warehouseRepository.save(existing);
        return convertToDTO(saved);
    }

    public void delete(Long id) {
        if (!warehouseRepository.existsById(id)) {
            throw new BusinessException(404, "仓库不存在");
        }
        warehouseRepository.deleteById(id);
    }

    private WarehouseDTO convertToDTO(Warehouse warehouse) {
        WarehouseDTO dto = new WarehouseDTO();
        dto.setId(warehouse.getId());
        dto.setCode(warehouse.getCode());
        dto.setName(warehouse.getName());
        dto.setAddress(warehouse.getAddress());
        dto.setDescription(warehouse.getDescription());
        dto.setCapacity(warehouse.getCapacity());
        dto.setUsedCapacity(warehouse.getUsedCapacity());
        dto.setAvailableCapacity(warehouse.getCapacity() - warehouse.getUsedCapacity());
        dto.setStatus(warehouse.getStatus());
        dto.setCreatedAt(warehouse.getCreatedAt());
        return dto;
    }
}
