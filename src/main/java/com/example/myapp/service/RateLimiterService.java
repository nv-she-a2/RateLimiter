package com.example.myapp.service;

import com.example.myapp.enums.RateLimitType;
import com.example.myapp.enums.UserTier;
import com.example.myapp.factory.RateLimiterFactory;
import com.example.myapp.limiter.RateLimiter;
import com.example.myapp.model.RateLimitConfig;
import com.example.myapp.model.User;

import java.util.HashMap;
import java.util.Map;

public class RateLimiterService {
    private final Map<UserTier, RateLimiter> rateLimiters = new HashMap<>();

    public RateLimiterService() {
        rateLimiters.put(
                UserTier.FREE,
                RateLimiterFactory.create(
                        RateLimitType.TOKEN_BUCKET,
                        new RateLimitConfig(10, 60)
                )
        );
        rateLimiters.put(
                UserTier.PREMIUM,
                RateLimiterFactory.create(
                        RateLimitType.FIXED_WINDOW,
                        new RateLimitConfig(100, 60)
                )
        );
    }

    public boolean allowRequest(User user) {
        RateLimiter limiter = rateLimiters.get(user.getTier());
        if (limiter == null) {
            throw new IllegalArgumentException("No limiter configured for tier: " + user.getTier());
        }
        return limiter.allowRequest(user.getUserId());
    }
}
