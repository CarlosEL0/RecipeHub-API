package com.recipehub.api.features.user.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private LocalDateTime dateRegister;
}