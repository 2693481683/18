
package com.example.warehouse.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String name;
    private String phone;
    private String email;
    private String role;
    private Boolean enabled;
    private LocalDateTime createdAt;
}
