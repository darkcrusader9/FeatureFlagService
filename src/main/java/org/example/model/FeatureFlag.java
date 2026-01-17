package org.example.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class FeatureFlag {
    private final String name;
    private boolean enabled;
    private int rolloutPercentage; // 0 - 100
    private Set<String> allowedUsers;
    private Set<String> deniedUsers;

    public FeatureFlag(String name, boolean enabled, int rolloutPercentage,
                       Set<String> allowedUsers, Set<String> deniedUsers) {
        this.name = name;
        this.enabled = enabled;
        this.rolloutPercentage = rolloutPercentage;
        this.allowedUsers = allowedUsers;
        this.deniedUsers = deniedUsers;
    }
}
