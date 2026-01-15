package com.tenpo.challenge.service;

import com.tenpo.challenge.client.ExternalPercentageClient;
import com.tenpo.challenge.config.CacheConfig;
import com.tenpo.challenge.error.NoCachedPercentageException;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class PercentageCacheService {

    private static final String KEY = "percentage";
    private final ExternalPercentageClient externalClient;
    private final CacheManager cacheManager;

    public PercentageCacheService(ExternalPercentageClient externalClient, CacheManager cacheManager) {
        this.externalClient = externalClient;
        this.cacheManager = cacheManager;
    }

    public BigDecimal getPercentageWithCacheFallback() {
        try {
            BigDecimal fresh = externalClient.fetchPercentage();
            put(fresh);
            return fresh;
        } catch (Exception ex) {
            return getCached().orElseThrow(() ->
                    new NoCachedPercentageException("External percentage unavailable and no cached value present"));
        }
    }

    private void put(BigDecimal value) {
        Cache cache = cacheManager.getCache(CacheConfig.PERCENTAGE_CACHE);
        if (cache != null) cache.put(KEY, value);
    }

    private Optional<BigDecimal> getCached() {
        Cache cache = cacheManager.getCache(CacheConfig.PERCENTAGE_CACHE);
        if (cache == null) return Optional.empty();
        BigDecimal val = cache.get(KEY, BigDecimal.class);
        return Optional.ofNullable(val);
    }
}