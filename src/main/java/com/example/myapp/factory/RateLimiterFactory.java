package com.example.myapp.factory;

import com.example.myapp.enums.RateLimitType;
import com.example.myapp.limiter.FixedWindowRateLimiter;
import com.example.myapp.limiter.RateLimiter;
import com.example.myapp.limiter.SlidingWindowLogRateLimiter;
import com.example.myapp.limiter.TokenBucketRateLimiter;
import com.example.myapp.model.RateLimitConfig;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RateLimiterFactory {
    private final static Map<RateLimitType, Class<? extends RateLimiter>> rateLimiterMap = new ConcurrentHashMap<>();

    static {
        rateLimiterMap.put(RateLimitType.TOKEN_BUCKET, TokenBucketRateLimiter.class);
        rateLimiterMap.put(RateLimitType.FIXED_WINDOW, FixedWindowRateLimiter.class);
        rateLimiterMap.put(RateLimitType.SLIDING_WINDOW_LOG, SlidingWindowLogRateLimiter.class);
    }

    public static RateLimiter create(RateLimitType type, RateLimitConfig config) {
        Class<? extends RateLimiter> clazz = rateLimiterMap.get(type);
        if (clazz == null) {
            throw new IllegalArgumentException("No RateLimiter for type " + type);
        }
        try {
            return clazz.getConstructor(RateLimitConfig.class).newInstance(config);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create RateLimiter", e);
        }
    }
}
