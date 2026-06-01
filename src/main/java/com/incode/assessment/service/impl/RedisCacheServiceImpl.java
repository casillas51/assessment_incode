package com.incode.assessment.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.incode.assessment.dto.response.BackendServiceResponseDto;
import com.incode.assessment.service.RedisCacheService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
public class RedisCacheServiceImpl implements RedisCacheService {

    private final CacheManager cacheManager;

    private final ObjectMapper redisObjectMapper;

    public RedisCacheServiceImpl(CacheManager cacheManager,
                                 @Qualifier("redisObjectMapper") ObjectMapper redisObjectMapper) {

        this.cacheManager = cacheManager;
        this.redisObjectMapper = redisObjectMapper;
    }

    @Override
    public <T> Optional<T> get(String cacheName, String cacheKey, TypeReference<T> typeReference) {

        Cache cache = cacheManager.getCache(cacheName);

        if (cache == null) {
            log.warn("[GET] - Cache not found for cache name: {}", cacheName);
            return Optional.empty();
        }

        Object value = cache.get(cacheKey, Object.class);

        if (value != null && isCacheable(value)) {
            try {
                String json = redisObjectMapper.writeValueAsString(value);

                T convertedValue = redisObjectMapper.readValue(json, typeReference);
                log.info("Cache hit for cache name: {}, cache key: {}", cacheName, cacheKey);
                return Optional.of(convertedValue);

            } catch (JsonProcessingException e) {
                log.error("Error processing cache value for cache name: {}, cache key: {}, error: {}", cacheName, cacheKey, e.getMessage());
            }
        }

        log.info("Cache miss for cache name: {}, cache key: {}", cacheName, cacheKey);
        return Optional.empty();
    }

    @Override
    public void put(String cacheName, String cacheKey, Object object) {

        Cache cache = cacheManager.getCache(cacheName);

        if (cache == null) {
            log.warn("[PUT] - Cache not found for cache name: {}", cacheName);
            return ;
        }

        if (object != null && isCacheable(object)) {
            cache.put(cacheKey, object);
            log.info("Cached value for cache name: {}, cache key: {}", cacheName, cacheKey);

        } else {
            log.info("Skipping cache store empty value cache=[{}] key=[{}]", cacheName, cacheKey);
        }
    }

    private boolean isCacheable(Object value) {
        return switch (value) {
            case String string -> !string.isBlank();
            case Collection<?> collection -> !collection.isEmpty();
            case Map<?, ?> map -> !map.isEmpty();
            case Optional<?> optional -> optional.isPresent();
            default -> true;
        };
    }
}
