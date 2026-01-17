package org.example.service;

import org.example.cache.FeatureFlagCache;
import org.example.model.FeatureFlag;
import org.example.model.UserContext;
import org.example.repository.FeatureFlagRepository;
import org.example.strategy.EvaluationStrategy;
import org.example.strategy.KillSwitchStrategy;
import org.example.strategy.PercentageRolloutStrategy;
import org.example.strategy.UserTargetingStrategy;

import java.util.List;

public class FeatureFlagService {
    private static FeatureFlagService INSTANCE;

    private final FeatureFlagCache cache;
    private final FeatureFlagRepository repository;
    private final List<EvaluationStrategy> strategies;


    private FeatureFlagService(FeatureFlagCache cache,
                               FeatureFlagRepository repository) {
        this.cache = cache;
        this.repository = repository;
        this.strategies = List.of(
                new KillSwitchStrategy(),
                new UserTargetingStrategy(),
                new PercentageRolloutStrategy()
        );
    }

    public static synchronized FeatureFlagService getInstance(
            FeatureFlagCache cache,
            FeatureFlagRepository repository) {
        if (INSTANCE == null) {
            INSTANCE = new FeatureFlagService(cache, repository);
        }
        return INSTANCE;
    }

    public boolean isFeatureEnabled(String flagName, UserContext user) {
        FeatureFlag flag = cache.get(flagName);

        if (flag == null) {
            flag = repository.get(flagName);
            if (flag == null) return false; // fallback default
            cache.put(flagName, flag);
        }

        /*
            We keep evaluation strategies in a list to apply multiple independent decision rules in a prioritized order.
            Each strategy follows the Strategy pattern, and the loop implements a Chain of Responsibility.
            This allows us to short-circuit on hard rules like kill switches,
            keep the system open for extension, and avoid coupling all logic in one place.
         */
        for (EvaluationStrategy strategy : strategies) {
            Boolean result = strategy.evaluate(flag, user);
            if (result != null) {
                return result;
            }
        }
        return false;
    }

    public void createOrUpdateFlag(FeatureFlag flag) {
        repository.save(flag);
        cache.put(flag.getName(), flag);
    }

}
