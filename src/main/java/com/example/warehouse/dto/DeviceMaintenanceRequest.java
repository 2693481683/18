
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class DeviceMaintenanceRequest {
    @NotNull(message = "设备ID不能为空")
    private Long deviceId;

    @NotBlank(message = "维保类型不能为空")
    private String type;

    private String description;

    @NotNull(message = "操作人ID不能为空")
    private Long operatorId;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal cost;
}
