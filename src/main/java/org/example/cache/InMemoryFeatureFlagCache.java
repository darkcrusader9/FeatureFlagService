package org.example.cache;

import org.example.model.FeatureFlag;
import java.util.concurrent.ConcurrentHashMap;


public class InMemoryFeatureFlagCache implements FeatureFlagCache{
    private final ConcurrentHashMap<String, FeatureFlag> cache = new ConcurrentHashMap<>();

    @Override
    public FeatureFlag get(String key) {
        return cache.get(key);
    }

    @Override
    public void put(String key, FeatureFlag flag) {
        cache.put(key, flag);
    }
}
