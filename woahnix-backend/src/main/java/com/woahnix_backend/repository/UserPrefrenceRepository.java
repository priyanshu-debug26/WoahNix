package com.woahnix_backend.repository;

import com.woahnix_backend.model.UserPreference;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserPrefrenceRepository extends MongoRepository<UserPreference, String> {
}