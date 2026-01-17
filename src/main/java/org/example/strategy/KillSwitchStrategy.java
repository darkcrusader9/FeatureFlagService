package org.example.strategy;

import org.example.model.FeatureFlag;
import org.example.model.UserContext;

public class KillSwitchStrategy implements EvaluationStrategy{
    @Override
    public Boolean evaluate(FeatureFlag flag, UserContext user) {
        return flag.isEnabled() ? null : false;
    }
}
