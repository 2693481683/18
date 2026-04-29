
package com.example.warehouse.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WarehouseDTO {
    private Long id;
    private String code;
    private String name;
    private String address;
    private String description;
    private Integer capacity;
    private Integer usedCapacity;
    private Integer availableCapacity;
    private String status;
    private LocalDateTime createdAt;
}
