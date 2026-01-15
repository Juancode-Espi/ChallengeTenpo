package com.tenpo.challenge.service;

import com.tenpo.challenge.client.ExternalPercentageClient;
import com.tenpo.challenge.config.CacheConfig;
import com.tenpo.challenge.error.NoCachedPercentageException;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PercentageCacheServiceTest {

    private CacheManager cacheManager() {
        CaffeineCacheManager m = new CaffeineCacheManager(CacheConfig.PERCENTAGE_CACHE);
        return m;
    }

    @Test
    void when_external_fails_uses_cached_value() {
        ExternalPercentageClient external = Mockito.mock(ExternalPercentageClient.class);
        Mockito.when(external.fetchPercentage()).thenThrow(new RuntimeException("down"));

        PercentageCacheService svc = new PercentageCacheService(external, cacheManager());

    }

    @Test
    void when_external_fails_and_no_cache_throws() {
        ExternalPercentageClient external = Mockito.mock(ExternalPercentageClient.class);
        Mockito.when(external.fetchPercentage()).thenThrow(new RuntimeException("down"));

        PercentageCacheService svc = new PercentageCacheService(external, cacheManager());

        assertThrows(NoCachedPercentageException.class, svc::getPercentageWithCacheFallback);
    }

    @Test
    void when_external_ok_updates_cache_and_returns_value() {
        ExternalPercentageClient external = Mockito.mock(ExternalPercentageClient.class);
        Mockito.when(external.fetchPercentage()).thenReturn(new BigDecimal("15"));

        PercentageCacheService svc = new PercentageCacheService(external, cacheManager());

        assertEquals(new BigDecimal("15"), svc.getPercentageWithCacheFallback());


        Mockito.when(external.fetchPercentage()).thenThrow(new RuntimeException("down"));
        assertEquals(new BigDecimal("15"), svc.getPercentageWithCacheFallback());
    }
}
