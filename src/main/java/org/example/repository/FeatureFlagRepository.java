package org.example.repository;

import org.example.model.FeatureFlag;

public interface FeatureFlagRepository {
    FeatureFlag get(String flagName);
    void save(FeatureFlag flag);
}
