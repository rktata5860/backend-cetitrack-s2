package com.certitrack.backend.dto;

import lombok.Data;

@Data
public class GoogleLoginRequest {
    private String name;
    private String email;
}
