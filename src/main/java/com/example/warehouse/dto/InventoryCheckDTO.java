
package com.example.warehouse.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class InventoryCheckDTO {
    private Long id;
    private String code;
    private Long warehouseId;
    private String warehouseName;
    private String description;
    private String status;
    private Integer totalCount;
    private Integer matchedCount;
    private Integer diffCount;
    private String checkResult;
    private Long operatorId;
    private String operatorName;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
}
