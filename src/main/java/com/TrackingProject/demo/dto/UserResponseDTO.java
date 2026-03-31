package com.TrackingProject.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class UserResponseDTO {
    @NotBlank
    private String name;

    @NotBlank
    private String email;

    @NotBlank
    private LocalDateTime createdAt;

    @NotBlank
    private boolean consent;
}
