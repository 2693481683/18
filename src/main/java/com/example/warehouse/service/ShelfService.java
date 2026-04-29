
package com.example.warehouse.service;

import com.example.warehouse.dto.ShelfRequest;
import com.example.warehouse.entity.Shelf;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.ShelfRepository;
import com.example.warehouse.util.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShelfService {
    @Autowired
    private ShelfRepository shelfRepository;

    public Shelf getById(Long id) {
        return shelfRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "货架不存在"));
    }

    public Shelf getByCode(String code) {
        return shelfRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(404, "货架不存在"));
    }

    public List<Shelf> getAll() {
        return shelfRepository.findAll();
    }

    public List<Shelf> getByWarehouse(Long warehouseId) {
        return shelfRepository.findByWarehouseId(warehouseId);
    }

    public Shelf create(ShelfRequest request) {
        if (request.getCode() != null && shelfRepository.existsByCode(request.getCode())) {
            throw new BusinessException(400, "货架编码已存在");
        }
        Shelf shelf = new Shelf();
        shelf.setCode(request.getCode() != null ? request.getCode() : CodeGenerator.generateShelfCode());
        shelf.setWarehouseId(request.getWarehouseId());
        shelf.setRowNumber(request.getRowNumber());
        shelf.setColNumber(request.getColNumber());
        shelf.setLevelNumber(request.getLevelNumber());
        shelf.setCapacity(request.getCapacity());
        shelf.setUsedCapacity(0);
        shelf.setStatus("NORMAL");
        return shelfRepository.save(shelf);
    }

    public Shelf update(Long id, ShelfRequest request) {
        Shelf existing = shelfRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "货架不存在"));
        if (request.getCode() != null && !existing.getCode().equals(request.getCode()) &&
            shelfRepository.existsByCode(request.getCode())) {
            throw new BusinessException(400, "货架编码已存在");
        }
        if (request.getCode() != null) existing.setCode(request.getCode());
        if (request.getRowNumber() != null) existing.setRowNumber(request.getRowNumber());
        if (request.getColNumber() != null) existing.setColNumber(request.getColNumber());
        if (request.getLevelNumber() != null) existing.setLevelNumber(request.getLevelNumber());
        if (request.getCapacity() != null) existing.setCapacity(request.getCapacity());
        return shelfRepository.save(existing);
    }

    public void delete(Long id) {
        if (!shelfRepository.existsById(id)) {
            throw new BusinessException(404, "货架不存在");
        }
        shelfRepository.deleteById(id);
    }
}
