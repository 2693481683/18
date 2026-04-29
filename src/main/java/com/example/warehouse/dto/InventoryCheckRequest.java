
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventoryCheckRequest {
    @NotNull(message = "仓库ID不能为空")
    private Long warehouseId;

    private String description;

    @NotNull(message = "操作人ID不能为空")
    private Long operatorId;
}
