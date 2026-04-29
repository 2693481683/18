
package com.example.warehouse.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeviceDTO {
    private Long id;
    private String code;
    private String name;
    private String type;
    private String description;
    private Long warehouseId;
    private String warehouseName;
    private String status;
    private LocalDateTime purchaseDate;
    private LocalDateTime lastMaintenanceDate;
    private LocalDateTime nextMaintenanceDate;
    private Integer maintenanceCount;
    private Double runningHours;
    private Integer faultCount;
    private LocalDateTime createdAt;
}
