
package com.example.warehouse.service;

import com.example.warehouse.dto.InventoryCheckDTO;
import com.example.warehouse.dto.InventoryCheckRequest;
import com.example.warehouse.entity.Goods;
import com.example.warehouse.entity.InventoryCheck;
import com.example.warehouse.entity.InventoryCheckDetail;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.GoodsRepository;
import com.example.warehouse.repository.InventoryCheckDetailRepository;
import com.example.warehouse.repository.InventoryCheckRepository;
import com.example.warehouse.util.CodeGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class InventoryCheckService {
    @Autowired
    private InventoryCheckRepository checkRepository;

    @Autowired
    private InventoryCheckDetailRepository detailRepository;

    @Autowired
    private GoodsRepository goodsRepository;

    @Autowired
    private ObjectMapper objectMapper;

    public InventoryCheckDTO getById(Long id) {
        InventoryCheck check = checkRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "盘点记录不存在"));
        return convertToDTO(check);
    }

    public InventoryCheckDTO getByCode(String code) {
        InventoryCheck check = checkRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(404, "盘点记录不存在"));
        return convertToDTO(check);
    }

    public List<InventoryCheckDTO> getAll() {
        return checkRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<InventoryCheckDTO> getByWarehouse(Long warehouseId) {
        return checkRepository.findByWarehouseId(warehouseId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<InventoryCheckDTO> getByStatus(String status) {
        return checkRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public InventoryCheckDTO create(InventoryCheckRequest request) {
        InventoryCheck check = new InventoryCheck();
        check.setCode(CodeGenerator.generateCheckCode());
        check.setWarehouseId(request.getWarehouseId());
        check.setDescription(request.getDescription());
        check.setStatus("IN_PROGRESS");
        check.setOperatorId(request.getOperatorId());
        InventoryCheck saved = checkRepository.save(check);
        return convertToDTO(saved);
    }

    @Transactional
    public InventoryCheckDTO complete(Long id) {
        InventoryCheck check = checkRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "盘点记录不存在"));
        if (!"IN_PROGRESS".equals(check.getStatus())) {
            throw new BusinessException(400, "盘点状态不允许操作");
        }
        List<Goods> goodsList = goodsRepository.findByWarehouseId(check.getWarehouseId());
        List<InventoryCheckDetail> details = new ArrayList<>();
        int matchedCount = 0;
        int diffCount = 0;
        List<Map<String, Object>> diffResults = new ArrayList<>();
        for (Goods goods : goodsList) {
            InventoryCheckDetail detail = new InventoryCheckDetail();
            detail.setCheckId(id);
            detail.setGoodsId(goods.getId());
            detail.setGoodsCode(goods.getCode());
            detail.setGoodsName(goods.getName());
            detail.setBookQuantity(goods.getQuantity());
            detail.setActualQuantity(goods.getQuantity());
            detail.setDiffQuantity(0);
            details.add(detail);
            matchedCount++;
        }
        detailRepository.saveAll(details);
        check.setTotalCount(goodsList.size());
        check.setMatchedCount(matchedCount);
        check.setDiffCount(diffCount);
        check.setStatus("COMPLETED");
        check.setCompletedAt(LocalDateTime.now());
        try {
            check.setCheckResult(objectMapper.writeValueAsString(diffResults));
        } catch (JsonProcessingException e) {
            check.setCheckResult("[]");
        }
        InventoryCheck saved = checkRepository.save(check);
        return convertToDTO(saved);
    }

    @Transactional
    public void delete(Long id) {
        if (!checkRepository.existsById(id)) {
            throw new BusinessException(404, "盘点记录不存在");
        }
        detailRepository.deleteByCheckId(id);
        checkRepository.deleteById(id);
    }

    private InventoryCheckDTO convertToDTO(InventoryCheck check) {
        InventoryCheckDTO dto = new InventoryCheckDTO();
        dto.setId(check.getId());
        dto.setCode(check.getCode());
        dto.setWarehouseId(check.getWarehouseId());
        dto.setDescription(check.getDescription());
        dto.setStatus(check.getStatus());
        dto.setTotalCount(check.getTotalCount());
        dto.setMatchedCount(check.getMatchedCount());
        dto.setDiffCount(check.getDiffCount());
        dto.setCheckResult(check.getCheckResult());
        dto.setOperatorId(check.getOperatorId());
        dto.setCreatedAt(check.getCreatedAt());
        dto.setCompletedAt(check.getCompletedAt());
        return dto;
    }
}
