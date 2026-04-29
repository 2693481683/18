
package com.example.warehouse.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReminderDTO {
    private Long id;
    private String type;
    private String typeName;
    private Long userId;
    private String userName;
    private Long relatedId;
    private String title;
    private String content;
    private String status;
    private String priority;
    private LocalDateTime createdAt;
    private LocalDateTime readAt;
}
