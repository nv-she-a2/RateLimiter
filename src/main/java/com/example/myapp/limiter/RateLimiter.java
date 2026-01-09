package com.example.myapp.limiter;

import com.example.myapp.enums.RateLimitType;
import com.example.myapp.model.RateLimitConfig;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class RateLimiter {
    protected final RateLimitConfig config;
    public abstract boolean allowRequest(String userId);
}
