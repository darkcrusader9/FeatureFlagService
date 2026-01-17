package org.example.strategy;

import org.example.model.FeatureFlag;
import org.example.model.UserContext;

public class UserTargetingStrategy implements EvaluationStrategy{
    @Override
    public Boolean evaluate(FeatureFlag flag, UserContext user) {
        String userId = user.getUserId();

        if (flag.getDeniedUsers().contains(userId)) {
            return false;
        }
        if (flag.getAllowedUsers().contains(userId)) {
            return true;
        }
        return null;
    }
}
