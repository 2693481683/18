
package com.example.warehouse.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class GoodsDTO {
    private Long id;
    private String code;
    private String name;
    private String category;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private Integer minStock;
    private Integer maxStock;
    private String unit;
    private Long shelfId;
    private String shelfCode;
    private Long warehouseId;
    private String warehouseName;
    private String status;
    private LocalDateTime createdAt;
}
