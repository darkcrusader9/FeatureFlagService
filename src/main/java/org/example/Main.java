package org.example;

import org.example.cache.FeatureFlagCache;
import org.example.cache.InMemoryFeatureFlagCache;
import org.example.model.FeatureFlag;
import org.example.model.UserContext;
import org.example.repository.FeatureFlagRepository;
import org.example.repository.InMemoryFeatureFlagRepository;
import org.example.service.FeatureFlagService;

import java.util.Set;

public class Main {
    public static void main(String[] args) {
        FeatureFlagCache cache = new InMemoryFeatureFlagCache();
        FeatureFlagRepository repo = new InMemoryFeatureFlagRepository();

        FeatureFlagService service = FeatureFlagService.getInstance(cache, repo);

        FeatureFlag flag = new FeatureFlag(
                "NEW_CHECKOUT",
                true,
                30,
                Set.of("user123"),
                Set.of("user999")
        );

        service.createOrUpdateFlag(flag);

        System.out.println(service.isFeatureEnabled("NEW_CHECKOUT",
                new UserContext("user123"))); // true
    }
}