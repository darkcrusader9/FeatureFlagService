package org.example.strategy;

import org.example.model.FeatureFlag;
import org.example.model.UserContext;

public interface EvaluationStrategy {
    Boolean evaluate(FeatureFlag flag, UserContext user);
}
