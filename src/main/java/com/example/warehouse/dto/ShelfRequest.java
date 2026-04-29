
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ShelfRequest {
    private String code;

    @NotNull(message = "仓库ID不能为空")
    private Long warehouseId;

    @NotNull(message = "行号不能为空")
    @Positive(message = "行号必须为正数")
    private Integer rowNumber;

    @NotNull(message = "列号不能为空")
    @Positive(message = "列号必须为正数")
    private Integer colNumber;

    @NotNull(message = "层数不能为空")
    @Positive(message = "层数必须为正数")
    private Integer levelNumber;

    @NotNull(message = "容量不能为空")
    @Positive(message = "容量必须为正数")
    private Integer capacity;
}
