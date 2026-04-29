
package com.example.warehouse.service;

import com.example.warehouse.dto.GoodsDTO;
import com.example.warehouse.dto.GoodsRequest;
import com.example.warehouse.entity.Goods;
import com.example.warehouse.entity.Warehouse;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.GoodsRepository;
import com.example.warehouse.repository.WarehouseRepository;
import com.example.warehouse.util.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GoodsService {
    @Autowired
    private GoodsRepository goodsRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    public GoodsDTO getById(Long id) {
        Goods goods = goodsRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "货物不存在"));
        return convertToDTO(goods);
    }

    public GoodsDTO getByCode(String code) {
        Goods goods = goodsRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(404, "货物不存在"));
        return convertToDTO(goods);
    }

    public List<GoodsDTO> getAll() {
        return goodsRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<GoodsDTO> getByWarehouse(Long warehouseId) {
        return goodsRepository.findByWarehouseId(warehouseId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<GoodsDTO> getLowStockGoods() {
        return goodsRepository.findAll().stream()
                .filter(g -> g.getQuantity() <= g.getMinStock())
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public GoodsDTO create(GoodsRequest request) {
        if (request.getCode() != null && goodsRepository.existsByCode(request.getCode())) {
            throw new BusinessException(400, "货物编码已存在");
        }
        Warehouse warehouse = warehouseRepository.findById(request.getWarehouseId())
                .orElseThrow(() -> new BusinessException(404, "仓库不存在"));
        if (warehouse.getUsedCapacity() + request.getQuantity() > warehouse.getCapacity()) {
            throw new BusinessException(400, "仓库容量不足");
        }
        Goods goods = new Goods();
        goods.setCode(request.getCode() != null ? request.getCode() : CodeGenerator.generateGoodsCode());
        goods.setName(request.getName());
        goods.setCategory(request.getCategory());
        goods.setDescription(request.getDescription());
        goods.setPrice(request.getPrice());
        goods.setQuantity(request.getQuantity());
        goods.setMinStock(request.getMinStock());
        goods.setMaxStock(request.getMaxStock());
        goods.setUnit(request.getUnit() != null ? request.getUnit() : "件");
        goods.setShelfId(request.getShelfId());
        goods.setWarehouseId(request.getWarehouseId());
        goods.setStatus("IN_STOCK");
        Goods saved = goodsRepository.save(goods);
        warehouse.setUsedCapacity(warehouse.getUsedCapacity() + request.getQuantity());
        warehouseRepository.save(warehouse);
        return convertToDTO(saved);
    }

    @Transactional
    public GoodsDTO update(Long id, GoodsRequest request) {
        Goods existing = goodsRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "货物不存在"));
        if (request.getCode() != null && !existing.getCode().equals(request.getCode()) &&
            goodsRepository.existsByCode(request.getCode())) {
            throw new BusinessException(400, "货物编码已存在");
        }
        if (request.getCode() != null) existing.setCode(request.getCode());
        if (request.getName() != null) existing.setName(request.getName());
        if (request.getCategory() != null) existing.setCategory(request.getCategory());
        if (request.getDescription() != null) existing.setDescription(request.getDescription());
        if (request.getPrice() != null) existing.setPrice(request.getPrice());
        if (request.getMinStock() != null) existing.setMinStock(request.getMinStock());
        if (request.getMaxStock() != null) existing.setMaxStock(request.getMaxStock());
        if (request.getUnit() != null) existing.setUnit(request.getUnit());
        if (request.getShelfId() != null) existing.setShelfId(request.getShelfId());
        Goods saved = goodsRepository.save(existing);
        return convertToDTO(saved);
    }

    @Transactional
    public void delete(Long id) {
        Goods goods = goodsRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "货物不存在"));
        Warehouse warehouse = warehouseRepository.findById(goods.getWarehouseId()).orElse(null);
        if (warehouse != null) {
            warehouse.setUsedCapacity(warehouse.getUsedCapacity() - goods.getQuantity());
            warehouseRepository.save(warehouse);
        }
        goodsRepository.deleteById(id);
    }

    @Transactional
    public GoodsDTO updateQuantity(Long id, Integer quantity) {
        Goods goods = goodsRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "货物不存在"));
        Warehouse warehouse = warehouseRepository.findById(goods.getWarehouseId())
                .orElseThrow(() -> new BusinessException(404, "仓库不存在"));
        int diff = quantity - goods.getQuantity();
        if (warehouse.getUsedCapacity() + diff > warehouse.getCapacity()) {
            throw new BusinessException(400, "仓库容量不足");
        }
        goods.setQuantity(quantity);
        warehouse.setUsedCapacity(warehouse.getUsedCapacity() + diff);
        goodsRepository.save(goods);
        warehouseRepository.save(warehouse);
        return convertToDTO(goods);
    }

    private GoodsDTO convertToDTO(Goods goods) {
        GoodsDTO dto = new GoodsDTO();
        dto.setId(goods.getId());
        dto.setCode(goods.getCode());
        dto.setName(goods.getName());
        dto.setCategory(goods.getCategory());
        dto.setDescription(goods.getDescription());
        dto.setPrice(goods.getPrice());
        dto.setQuantity(goods.getQuantity());
        dto.setMinStock(goods.getMinStock());
        dto.setMaxStock(goods.getMaxStock());
        dto.setUnit(goods.getUnit());
        dto.setShelfId(goods.getShelfId());
        dto.setWarehouseId(goods.getWarehouseId());
        dto.setStatus(goods.getStatus());
        dto.setCreatedAt(goods.getCreatedAt());
        return dto;
    }
}
