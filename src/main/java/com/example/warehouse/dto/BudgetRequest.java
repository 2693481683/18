
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BudgetRequest {
    @NotNull(message = "仓库ID不能为空")
    private Long warehouseId;

    @NotBlank(message = "预算类别不能为空")
    private String category;

    private String description;

    @NotNull(message = "预算金额不能为空")
    @Positive(message = "预算金额必须为正数")
    private BigDecimal amount;

    @NotBlank(message = "预算周期不能为空")
    private String period;

    @NotNull(message = "预算年份不能为空")
    private Integer periodYear;

    private Integer periodMonth;

    private BigDecimal thresholdPercent;
}
