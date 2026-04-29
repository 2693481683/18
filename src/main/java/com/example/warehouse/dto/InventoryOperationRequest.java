
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class InventoryOperationRequest {
    @NotBlank(message = "操作类型不能为空")
    private String type;

    @NotNull(message = "货物ID不能为空")
    private Long goodsId;

    @NotNull(message = "仓库ID不能为空")
    private Long warehouseId;

    @NotNull(message = "操作数量不能为空")
    @Positive(message = "操作数量必须为正数")
    private Integer quantity;

    @NotNull(message = "单价不能为空")
    private BigDecimal unitPrice;

    private String remark;

    @NotNull(message = "操作人ID不能为空")
    private Long operatorId;

    private Long approvalId;
}
