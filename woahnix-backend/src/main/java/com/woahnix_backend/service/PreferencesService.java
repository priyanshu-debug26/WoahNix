package com.woahnix_backend.service;

import com.woahnix_backend.dto.PreferencesDTO;
import com.woahnix_backend.model.UserPreference;
import com.woahnix_backend.repository.UserPrefrenceRepository;
import org.springframework.stereotype.Service;

@Service
public class PreferencesService {
    private final UserPrefrenceRepository userPrefrenceRepository;

    public PreferencesService(UserPrefrenceRepository userPrefrenceRepository) {
        this.userPrefrenceRepository = userPrefrenceRepository;
    }

    public UserPreference updatePreferences(String userId, PreferencesDTO dto){
        UserPreference pref = userPrefrenceRepository.findById(userId)
                .orElseGet(() -> {
                    UserPreference fresh = new UserPreference();
                    fresh.setUserId(userId);
                    return fresh;
                });

        pref.setTheme(dto.getTheme());
        pref.setInterests(dto.getInterests());
        pref.setCompactDensity(dto.isCompactDensity());

        return userPrefrenceRepository.save(pref);
    }
}
