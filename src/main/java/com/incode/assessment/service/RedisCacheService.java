package com.incode.assessment.service;

import com.fasterxml.jackson.core.type.TypeReference;

import java.util.Optional;

public interface RedisCacheService {

   <T> Optional<T> get(String cacheName, String cacheKey, TypeReference<T> object);

   void put(String cacheName, String cacheKey, Object object);

}
