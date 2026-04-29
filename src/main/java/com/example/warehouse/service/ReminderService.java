
package com.example.warehouse.service;

import com.example.warehouse.dto.ReminderDTO;
import com.example.warehouse.entity.Reminder;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.repository.ReminderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReminderService {
    @Autowired
    private ReminderRepository reminderRepository;

    private static final Map<String, String> TYPE_NAMES = Map.of(
            "LOW_STOCK", "库存短缺",
            "MAINTENANCE_DUE", "设备维保到期",
            "APPROVAL_PENDING", "审批待办",
            "OUTBOUND", "货物出库通知",
            "FAULT", "故障报警"
    );

    public ReminderDTO getById(Long id) {
        Reminder reminder = reminderRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "提醒不存在"));
        return convertToDTO(reminder);
    }

    public List<ReminderDTO> getByUser(Long userId) {
        return reminderRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ReminderDTO> getUnreadByUser(Long userId) {
        return reminderRepository.findByUserIdAndStatus(userId, "UNREAD").stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public int getUnreadCount(Long userId) {
        return reminderRepository.countByUserIdAndStatus(userId, "UNREAD");
    }

    public Reminder create(String type, Long userId, Long relatedId, String title, String content, String priority) {
        Reminder reminder = new Reminder();
        reminder.setType(type);
        reminder.setUserId(userId);
        reminder.setRelatedId(relatedId);
        reminder.setTitle(title);
        reminder.setContent(content);
        reminder.setStatus("UNREAD");
        reminder.setPriority(priority != null ? priority : "MEDIUM");
        return reminderRepository.save(reminder);
    }

    public ReminderDTO markAsRead(Long id) {
        Reminder reminder = reminderRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "提醒不存在"));
        reminder.setStatus("READ");
        reminder.setReadAt(LocalDateTime.now());
        Reminder saved = reminderRepository.save(reminder);
        return convertToDTO(saved);
    }

    public void delete(Long id) {
        if (!reminderRepository.existsById(id)) {
            throw new BusinessException(404, "提醒不存在");
        }
        reminderRepository.deleteById(id);
    }

    public void deleteByRelatedId(Long relatedId) {
        List<Reminder> reminders = reminderRepository.findAll().stream()
                .filter(r -> relatedId.equals(r.getRelatedId()))
                .collect(Collectors.toList());
        reminderRepository.deleteAll(reminders);
    }

    private ReminderDTO convertToDTO(Reminder reminder) {
        ReminderDTO dto = new ReminderDTO();
        dto.setId(reminder.getId());
        dto.setType(reminder.getType());
        dto.setTypeName(TYPE_NAMES.getOrDefault(reminder.getType(), reminder.getType()));
        dto.setUserId(reminder.getUserId());
        dto.setRelatedId(reminder.getRelatedId());
        dto.setTitle(reminder.getTitle());
        dto.setContent(reminder.getContent());
        dto.setStatus(reminder.getStatus());
        dto.setPriority(reminder.getPriority());
        dto.setCreatedAt(reminder.getCreatedAt());
        dto.setReadAt(reminder.getReadAt());
        return dto;
    }
}
