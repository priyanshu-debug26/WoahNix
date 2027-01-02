package com.woahnix_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class PreferencesDTO {
    private String theme;
    private boolean compactDensity;
    private List<String> interests;
}
