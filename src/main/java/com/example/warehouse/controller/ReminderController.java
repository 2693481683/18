
package com.example.warehouse.controller;

import com.example.warehouse.dto.ReminderDTO;
import com.example.warehouse.dto.Response;
import com.example.warehouse.entity.Reminder;
import com.example.warehouse.service.ReminderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reminders")
@Tag(name = "待办提醒", description = "待办提醒管理接口")
public class ReminderController {

    @Autowired
    private ReminderService reminderService;

    @GetMapping("/user/{userId}")
    @Operation(summary = "获取用户的所有提醒")
    public ResponseEntity<Response<List<ReminderDTO>>> getRemindersByUser(@PathVariable Long userId) {
        List<ReminderDTO> reminders = reminderService.getByUser(userId);
        return ResponseEntity.ok(Response.success(reminders));
    }

    @GetMapping("/user/{userId}/unread")
    @Operation(summary = "获取用户的未读提醒")
    public ResponseEntity<Response<List<ReminderDTO>>> getUnreadReminders(@PathVariable Long userId) {
        List<ReminderDTO> reminders = reminderService.getUnreadByUser(userId);
        return ResponseEntity.ok(Response.success(reminders));
    }

    @GetMapping("/user/{userId}/unread-count")
    @Operation(summary = "获取用户未读提醒数量")
    public ResponseEntity<Response<Integer>> getUnreadCount(@PathVariable Long userId) {
        int count = reminderService.getUnreadCount(userId);
        return ResponseEntity.ok(Response.success(count));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取提醒")
    public ResponseEntity<Response<ReminderDTO>> getReminderById(@PathVariable Long id) {
        ReminderDTO reminder = reminderService.getById(id);
        return ResponseEntity.ok(Response.success(reminder));
    }

    @PostMapping
    @Operation(summary = "创建提醒")
    public ResponseEntity<Response<Reminder>> createReminder(
            @RequestParam String type,
            @RequestParam Long userId,
            @RequestParam(required = false) Long relatedId,
            @RequestParam String title,
            @RequestParam String content,
            @RequestParam(required = false, defaultValue = "MEDIUM") String priority) {
        Reminder created = reminderService.create(type, userId, relatedId, title, content, priority);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PatchMapping("/{id}/read")
    @Operation(summary = "标记为已读")
    public ResponseEntity<Response<ReminderDTO>> markAsRead(@PathVariable Long id) {
        ReminderDTO updated = reminderService.markAsRead(id);
        return ResponseEntity.ok(Response.success("已标记为已读", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除提醒")
    public ResponseEntity<Response<Void>> deleteReminder(@PathVariable Long id) {
        reminderService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }
}
