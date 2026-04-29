
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeviceRequest {
    private String code;

    @NotBlank(message = "设备名称不能为空")
    private String name;

    @NotBlank(message = "设备类型不能为空")
    private String type;

    private String description;

    @NotNull(message = "仓库ID不能为空")
    private Long warehouseId;

    private LocalDateTime purchaseDate;
}
