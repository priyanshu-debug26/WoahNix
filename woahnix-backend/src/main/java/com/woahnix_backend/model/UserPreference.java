package com.woahnix_backend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "user_preference")
public class UserPreference {
    @Id
    private String userId;

    private String theme;
    private boolean compactDensity;
    private List<String> interests;
}
