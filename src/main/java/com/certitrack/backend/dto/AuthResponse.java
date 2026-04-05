package com.certitrack.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String message;
    private boolean status;
    private String name;
    private String role;

    public AuthResponse(String message, boolean status) {
        this.message = message;
        this.status = status;
    }
}
