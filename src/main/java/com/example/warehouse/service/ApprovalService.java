
package com.example.warehouse.service;

import com.example.warehouse.dto.ApprovalDTO;
import com.example.warehouse.dto.ApprovalRequest;
import com.example.warehouse.entity.Approval;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.ApprovalRepository;
import com.example.warehouse.util.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApprovalService {
    @Autowired
    private ApprovalRepository approvalRepository;

    public ApprovalDTO getById(Long id) {
        Approval approval = approvalRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "审批记录不存在"));
        return convertToDTO(approval);
    }

    public ApprovalDTO getByCode(String code) {
        Approval approval = approvalRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(404, "审批记录不存在"));
        return convertToDTO(approval);
    }

    public List<ApprovalDTO> getAll() {
        return approvalRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ApprovalDTO> getByRequestUser(Long userId) {
        return approvalRepository.findByRequestUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ApprovalDTO> getByStatus(String status) {
        return approvalRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ApprovalDTO create(ApprovalRequest request) {
        Approval approval = new Approval();
        approval.setCode(CodeGenerator.generateApprovalCode());
        approval.setType(request.getType());
        approval.setRequestUserId(request.getRequestUserId());
        approval.setRelatedId(request.getRelatedId());
        approval.setReason(request.getReason());
        approval.setAmount(request.getAmount());
        approval.setStatus("PENDING");
        approval.setCurrentLevel(1);
        approval.setMaxLevel(request.getMaxLevel() != null ? request.getMaxLevel() : 3);
        Approval saved = approvalRepository.save(approval);
        return convertToDTO(saved);
    }

    public ApprovalDTO approve(Long id, Long approvedBy) {
        Approval approval = approvalRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "审批记录不存在"));
        if (!"PENDING".equals(approval.getStatus())) {
            throw new BusinessException(400, "审批状态不允许操作");
        }
        approval.setCurrentLevel(approval.getCurrentLevel() + 1);
        approval.setApprovedBy(approvedBy);
        approval.setApprovedAt(LocalDateTime.now());
        if (approval.getCurrentLevel() > approval.getMaxLevel()) {
            approval.setStatus("APPROVED");
        }
        Approval saved = approvalRepository.save(approval);
        return convertToDTO(saved);
    }

    public ApprovalDTO reject(Long id, Long rejectedBy, String reason) {
        Approval approval = approvalRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "审批记录不存在"));
        if (!"PENDING".equals(approval.getStatus())) {
            throw new BusinessException(400, "审批状态不允许操作");
        }
        approval.setStatus("REJECTED");
        approval.setApprovedBy(rejectedBy);
        approval.setApprovedAt(LocalDateTime.now());
        approval.setRejectedReason(reason);
        Approval saved = approvalRepository.save(approval);
        return convertToDTO(saved);
    }

    public void delete(Long id) {
        if (!approvalRepository.existsById(id)) {
            throw new BusinessException(404, "审批记录不存在");
        }
        approvalRepository.deleteById(id);
    }

    private ApprovalDTO convertToDTO(Approval approval) {
        ApprovalDTO dto = new ApprovalDTO();
        dto.setId(approval.getId());
        dto.setCode(approval.getCode());
        dto.setType(approval.getType());
        dto.setRequestUserId(approval.getRequestUserId());
        dto.setRelatedId(approval.getRelatedId());
        dto.setReason(approval.getReason());
        dto.setAmount(approval.getAmount());
        dto.setStatus(approval.getStatus());
        dto.setCurrentLevel(approval.getCurrentLevel());
        dto.setMaxLevel(approval.getMaxLevel());
        dto.setApprovedBy(approval.getApprovedBy());
        dto.setApprovedAt(approval.getApprovedAt());
        dto.setRejectedReason(approval.getRejectedReason());
        dto.setCreatedAt(approval.getCreatedAt());
        return dto;
    }
}
