
package com.example.warehouse.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ApprovalDTO {
    private Long id;
    private String code;
    private String type;
    private Long requestUserId;
    private String requestUserName;
    private Long relatedId;
    private String reason;
    private BigDecimal amount;
    private String status;
    private Integer currentLevel;
    private Integer maxLevel;
    private Long approvedBy;
    private String approvedByName;
    private LocalDateTime approvedAt;
    private String rejectedReason;
    private LocalDateTime createdAt;
}
