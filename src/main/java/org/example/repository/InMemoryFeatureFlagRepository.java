package org.example.repository;

import org.example.model.FeatureFlag;
import java.util.concurrent.ConcurrentHashMap;


public class InMemoryFeatureFlagRepository implements FeatureFlagRepository{
    private final ConcurrentHashMap<String, FeatureFlag> store = new ConcurrentHashMap<>();
    @Override
    public FeatureFlag get(String flagName) {
        return store.get(flagName);
    }

    @Override
    public void save(FeatureFlag flag) {
        store.put(flag.getName(), flag);
    }
}
