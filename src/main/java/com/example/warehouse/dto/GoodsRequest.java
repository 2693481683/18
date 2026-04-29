
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class GoodsRequest {
    private String code;

    @NotBlank(message = "货物名称不能为空")
    private String name;

    @NotBlank(message = "货物类别不能为空")
    private String category;

    private String description;

    @NotNull(message = "单价不能为空")
    @Positive(message = "单价必须为正数")
    private BigDecimal price;

    @NotNull(message = "数量不能为空")
    @Positive(message = "数量必须为正数")
    private Integer quantity;

    @NotNull(message = "最低库存不能为空")
    private Integer minStock;

    @NotNull(message = "最高库存不能为空")
    private Integer maxStock;

    private String unit;

    private Long shelfId;

    @NotNull(message = "仓库ID不能为空")
    private Long warehouseId;
}
