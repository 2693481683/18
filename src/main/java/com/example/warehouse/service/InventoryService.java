
package com.example.warehouse.service;

import com.example.warehouse.dto.InventoryOperationRequest;
import com.example.warehouse.entity.Goods;
import com.example.warehouse.entity.InventoryOperation;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.GoodsRepository;
import com.example.warehouse.repository.InventoryOperationRepository;
import com.example.warehouse.util.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryService {
    @Autowired
    private InventoryOperationRepository operationRepository;

    @Autowired
    private GoodsRepository goodsRepository;

    public InventoryOperation getById(Long id) {
        return operationRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "库存操作记录不存在"));
    }

    public InventoryOperation getByCode(String code) {
        return operationRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(404, "库存操作记录不存在"));
    }

    public List<InventoryOperation> getAll() {
        return operationRepository.findAll();
    }

    public List<InventoryOperation> getByWarehouse(Long warehouseId) {
        return operationRepository.findByWarehouseId(warehouseId);
    }

    public List<InventoryOperation> getByGoods(Long goodsId) {
        return operationRepository.findByGoodsId(goodsId);
    }

    public List<InventoryOperation> getByType(String type) {
        return operationRepository.findByType(type);
    }

    @Transactional
    public InventoryOperation create(InventoryOperationRequest request) {
        Goods goods = goodsRepository.findById(request.getGoodsId())
                .orElseThrow(() -> new BusinessException(404, "货物不存在"));
        InventoryOperation operation = new InventoryOperation();
        operation.setCode(CodeGenerator.generateOperationCode());
        operation.setType(request.getType());
        operation.setGoodsId(request.getGoodsId());
        operation.setWarehouseId(request.getWarehouseId());
        operation.setQuantity(request.getQuantity());
        operation.setUnitPrice(request.getUnitPrice());
        operation.setTotalAmount(request.getUnitPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        operation.setRemark(request.getRemark());
        operation.setOperatorId(request.getOperatorId());
        operation.setApprovalId(request.getApprovalId());
        operation.setStatus("COMPLETED");
        if ("IN".equals(request.getType())) {
            goods.setQuantity(goods.getQuantity() + request.getQuantity());
        } else if ("OUT".equals(request.getType())) {
            if (goods.getQuantity() < request.getQuantity()) {
                throw new BusinessException(400, "库存不足");
            }
            goods.setQuantity(goods.getQuantity() - request.getQuantity());
        }
        goodsRepository.save(goods);
        return operationRepository.save(operation);
    }

    public void delete(Long id) {
        if (!operationRepository.existsById(id)) {
            throw new BusinessException(404, "库存操作记录不存在");
        }
        operationRepository.deleteById(id);
    }
}
