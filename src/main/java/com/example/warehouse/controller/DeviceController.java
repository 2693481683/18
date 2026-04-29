
package com.example.warehouse.controller;

import com.example.warehouse.dto.DeviceDTO;
import com.example.warehouse.dto.DeviceRequest;
import com.example.warehouse.dto.Response;
import com.example.warehouse.service.DeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
@Tag(name = "设备管理", description = "设备信息管理接口")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @GetMapping
    @Operation(summary = "获取所有设备")
    public ResponseEntity<Response<List<DeviceDTO>>> getAllDevices() {
        List<DeviceDTO> devices = deviceService.getAll();
        return ResponseEntity.ok(Response.success(devices));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取设备")
    public ResponseEntity<Response<DeviceDTO>> getDeviceById(@PathVariable Long id) {
        DeviceDTO device = deviceService.getById(id);
        return ResponseEntity.ok(Response.success(device));
    }

    @GetMapping("/warehouse/{warehouseId}")
    @Operation(summary = "根据仓库ID获取设备")
    public ResponseEntity<Response<List<DeviceDTO>>> getDevicesByWarehouse(@PathVariable Long warehouseId) {
        List<DeviceDTO> devices = deviceService.getByWarehouse(warehouseId);
        return ResponseEntity.ok(Response.success(devices));
    }

    @GetMapping("/type/{type}")
    @Operation(summary = "根据类型获取设备")
    public ResponseEntity<Response<List<DeviceDTO>>> getDevicesByType(@PathVariable String type) {
        List<DeviceDTO> devices = deviceService.getByType(type);
        return ResponseEntity.ok(Response.success(devices));
    }

    @GetMapping("/maintenance-due")
    @Operation(summary = "获取需要维保的设备")
    public ResponseEntity<Response<List<DeviceDTO>>> getMaintenanceDueDevices() {
        List<DeviceDTO> devices = deviceService.getMaintenanceDueDevices();
        return ResponseEntity.ok(Response.success(devices));
    }

    @PostMapping
    @Operation(summary = "创建设备")
    public ResponseEntity<Response<DeviceDTO>> createDevice(@Valid @RequestBody DeviceRequest request) {
        DeviceDTO created = deviceService.create(request);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新设备")
    public ResponseEntity<Response<DeviceDTO>> updateDevice(@PathVariable Long id, @Valid @RequestBody DeviceRequest request) {
        DeviceDTO updated = deviceService.update(id, request);
        return ResponseEntity.ok(Response.success("更新成功", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除设备")
    public ResponseEntity<Response<Void>> deleteDevice(@PathVariable Long id) {
        deviceService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "更新设备状态")
    public ResponseEntity<Response<DeviceDTO>> updateStatus(@PathVariable Long id, @RequestParam String status) {
        DeviceDTO updated = deviceService.updateStatus(id, status);
        return ResponseEntity.ok(Response.success("更新成功", updated));
    }
}
