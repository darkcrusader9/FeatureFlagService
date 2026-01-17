package org.example.cache;

import org.example.model.FeatureFlag;

public interface FeatureFlagCache {
    FeatureFlag get(String key);
    void put(String key, FeatureFlag flag);
}
