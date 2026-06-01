package com.incode.assessment.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.incode.assessment.service.impl.RedisCacheServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RedisCacheServiceTests {

    @Mock
    private CacheManager cacheManager;

    @Mock
    private Cache cache;

    @Mock
    private ObjectMapper redisObjectMapper;

    @InjectMocks
    private RedisCacheServiceImpl redisCacheService;

    private final String cacheKey = "test-123";

    private final Object expected = "cached value";

    @Test
    void shouldGetCache() throws JsonProcessingException {
        when(cacheManager.getCache(anyString())).thenReturn(cache);
        when(cache.get(cacheKey, Object.class)).thenReturn(expected);
        when(redisObjectMapper.writeValueAsString(expected)).thenReturn("\"cached value\"");
        when(redisObjectMapper.readValue(eq("\"cached value\""), any(TypeReference.class))).thenReturn("cached value");

        Optional<String> result = redisCacheService.get("test-name", cacheKey,
                new TypeReference<>() {});

        assertTrue(result.isPresent());
        assertEquals(expected, result.get());
    }

    @Test
    void shouldReturnEmptyWhenCacheIsNull() {
        when(cacheManager.getCache(anyString())).thenReturn(null);

        Optional<String> result = redisCacheService.get("test-name", cacheKey,
                new TypeReference<>() {});

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyWhenValueIsNull() {
        when(cacheManager.getCache(anyString())).thenReturn(cache);
        when(cache.get(cacheKey, Object.class)).thenReturn(null);

        Optional<String> result = redisCacheService.get("test-name", cacheKey,
                new TypeReference<>() {});

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyWhenValueIsEmpty() {
        when(cacheManager.getCache(anyString())).thenReturn(cache);
        when(cache.get(cacheKey, Object.class)).thenReturn("");

        Optional<String> result = redisCacheService.get("test-name", cacheKey,
                new TypeReference<>() {});

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyWhenValueOptionalIsEmpty() {
        when(cacheManager.getCache(anyString())).thenReturn(cache);
        when(cache.get(cacheKey, Object.class)).thenReturn(Optional.empty());

        Optional<Optional<String>> result = redisCacheService.get("test-name", cacheKey,
                new TypeReference<>() {});

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldPutCache() {
        when(cacheManager.getCache(anyString())).thenReturn(cache);
        redisCacheService.put("test-name", cacheKey, expected);
        verify(cache).put(cacheKey, expected);
    }

    @Test
    void shouldNotPutWhenCacheIsNull() {
        when(cacheManager.getCache(anyString())).thenReturn(null);
        redisCacheService.put("test-name", cacheKey, expected);
        verify(cache, times(0)).put(cacheKey, expected);
    }

    @Test
    void shouldPutWhenIsCacheable() {
        when(cacheManager.getCache(anyString())).thenReturn(cache);

        redisCacheService.put("test-name", cacheKey, "Test");
        redisCacheService.put("test-name", cacheKey, List.of("Test"));
        redisCacheService.put("test-name", cacheKey, Map.of("key", "Test"));
        redisCacheService.put("test-name", cacheKey, Optional.of("Test"));
        redisCacheService.put("test-name", cacheKey, 2L);

        verify(cache, times(1)).put(cacheKey, "Test");
        verify(cache, times(1)).put(cacheKey, List.of("Test"));
        verify(cache, times(1)).put(cacheKey, Map.of("key", "Test"));
        verify(cache, times(1)).put(cacheKey, Optional.of("Test"));
        verify(cache, times(1)).put(cacheKey, 2L);
    }

    @Test
    void shouldNotPutWhenIsNotCacheable() {
        when(cacheManager.getCache(anyString())).thenReturn(cache);
        redisCacheService.put("test-name", cacheKey, null);
        redisCacheService.put("test-name", cacheKey, "");
        redisCacheService.put("test-name", cacheKey, List.of());
        redisCacheService.put("test-name", cacheKey, Map.of());
        redisCacheService.put("test-name", cacheKey, Optional.empty());

        verify(cache, times(0)).put(cacheKey, null);
        verify(cache, times(0)).put(cacheKey, "");
        verify(cache, times(0)).put(cacheKey, List.of());
        verify(cache, times(0)).put(cacheKey, Map.of());
        verify(cache, times(0)).put(cacheKey, Optional.empty());
    }


}
