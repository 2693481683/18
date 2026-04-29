
package com.example.warehouse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class WarehouseRequest {
    private String code;

    @NotBlank(message = "仓库名称不能为空")
    private String name;

    private String address;
    private String description;

    @NotNull(message = "仓库容量不能为空")
    @Positive(message = "仓库容量必须为正数")
    private Integer capacity;
}
