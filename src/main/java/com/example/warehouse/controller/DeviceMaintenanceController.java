
package com.example.warehouse.controller;

import com.example.warehouse.dto.DeviceMaintenanceRequest;
import com.example.warehouse.dto.Response;
import com.example.warehouse.entity.DeviceMaintenance;
import com.example.warehouse.service.DeviceMaintenanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
@Tag(name = "设备维保", description = "设备维保管理接口")
public class DeviceMaintenanceController {

    @Autowired
    private DeviceMaintenanceService maintenanceService;

    @GetMapping
    @Operation(summary = "获取所有维保记录")
    public ResponseEntity<Response<List<DeviceMaintenance>>> getAllMaintenances() {
        List<DeviceMaintenance> maintenances = maintenanceService.getAll();
        return ResponseEntity.ok(Response.success(maintenances));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取维保记录")
    public ResponseEntity<Response<DeviceMaintenance>> getMaintenanceById(@PathVariable Long id) {
        DeviceMaintenance maintenance = maintenanceService.getById(id);
        return ResponseEntity.ok(Response.success(maintenance));
    }

    @GetMapping("/device/{deviceId}")
    @Operation(summary = "根据设备ID获取维保记录")
    public ResponseEntity<Response<List<DeviceMaintenance>>> getMaintenancesByDevice(@PathVariable Long deviceId) {
        List<DeviceMaintenance> maintenances = maintenanceService.getByDevice(deviceId);
        return ResponseEntity.ok(Response.success(maintenances));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "根据状态获取维保记录")
    public ResponseEntity<Response<List<DeviceMaintenance>>> getMaintenancesByStatus(@PathVariable String status) {
        List<DeviceMaintenance> maintenances = maintenanceService.getByStatus(status);
        return ResponseEntity.ok(Response.success(maintenances));
    }

    @PostMapping
    @Operation(summary = "创建维保任务")
    public ResponseEntity<Response<DeviceMaintenance>> createMaintenance(@Valid @RequestBody DeviceMaintenanceRequest request) {
        DeviceMaintenance created = maintenanceService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PatchMapping("/{id}/complete")
    @Operation(summary = "完成维保")
    public ResponseEntity<Response<DeviceMaintenance>> completeMaintenance(
            @PathVariable Long id,
            @RequestParam LocalDateTime endTime,
            @RequestParam BigDecimal cost) {
        DeviceMaintenance updated = maintenanceService.complete(id, endTime, cost);
        return ResponseEntity.ok(Response.success("维保完成", updated));
    }

    @PostMapping("/fault")
    @Operation(summary = "报告设备故障")
    public ResponseEntity<Response<DeviceMaintenance>> reportFault(
            @RequestParam Long deviceId,
            @RequestParam Long operatorId,
            @RequestParam String description) {
        DeviceMaintenance created = maintenanceService.reportFault(deviceId, operatorId, description);
        return ResponseEntity.ok(Response.success("故障报告成功", created));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除维保记录")
    public ResponseEntity<Response<Void>> deleteMaintenance(@PathVariable Long id) {
        maintenanceService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }
}
