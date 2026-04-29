
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ApprovalRequest {
    @NotBlank(message = "审批类型不能为空")
    private String type;

    @NotNull(message = "申请用户ID不能为空")
    private Long requestUserId;

    private Long relatedId;

    private String reason;

    @NotNull(message = "金额不能为空")
    @Positive(message = "金额必须为正数")
    private BigDecimal amount;

    private Integer maxLevel;
}
