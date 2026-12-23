package org.devworks.lld.ratelimiter;

public enum UserTier {
    FREE(3,1), //Limit 3 requests per 1 second
    PREMIUM(10,1);

    final int maxRequests;
    final long windowInSeconds;

    UserTier(int maxRequests, long windowInSeconds){
        this.maxRequests = maxRequests;
        this.windowInSeconds = windowInSeconds;
    }
}
