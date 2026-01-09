package com.example.myapp.limiter;

import com.example.myapp.enums.RateLimitType;
import com.example.myapp.model.RateLimitConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class FixedWindowRateLimiter extends RateLimiter{

    private final Map<String, Integer> requestCounts = new ConcurrentHashMap<>();
    private final Map<String, Long> windowStart = new HashMap<>();

    public FixedWindowRateLimiter(RateLimitConfig config) {
        super(config);
    }

    @Override
    public boolean allowRequest(String userId) {
        AtomicBoolean allowed = new AtomicBoolean(false);
        long currentReqWindow = System.currentTimeMillis()/1000/config.getWindowInSeconds();

        requestCounts.compute(userId, (id, count) -> {
            long lastReqWindow = windowStart.getOrDefault(userId, currentReqWindow);
            if (lastReqWindow != currentReqWindow) {
                System.out.println("Window Changed");
                windowStart.put(id, currentReqWindow);
                allowed.set(true);
                return 1;
            }
            if(count == null) {
                count = 0;
            }
            if(count < config.getMaxRequests()) {
                allowed.set(true);
                return count+1;
            }
            return count;
        });
        return allowed.get();
    }
}
