package org.example.strategy;

import org.example.model.FeatureFlag;
import org.example.model.UserContext;

//✔ Deterministic rollout
//✔ Same user → same decision
public class PercentageRolloutStrategy implements EvaluationStrategy{
    @Override
    public Boolean evaluate(FeatureFlag flag, UserContext user) {
        int hash = Math.abs(user.getUserId().hashCode() % 100);
        return hash < flag.getRolloutPercentage();
    }
}
