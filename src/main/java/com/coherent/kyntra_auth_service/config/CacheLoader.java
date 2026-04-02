package com.coherent.kyntra_auth_service.config;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.dto.ClientSubscription;
import com.coherent.kyntra_auth_service.exception.DeserializeException;
import com.coherent.kyntra_auth_service.repository.ApiMasterRepository;
import com.coherent.kyntra_auth_service.repository.ClientSubscriptionPlanMappingRepository;
import com.coherent.kyntra_auth_service.shared.lib.dto.ApiFeatureDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
public class CacheLoader {

    private final ApiMasterRepository apiMasterRepository;

    private final ClientSubscriptionPlanMappingRepository subscriptionPlanMappingRepository;

    private final CacheManager cacheManager;

    private final RedisTemplate<String,String> redisTemplate;

    private final ObjectMapper objectMapper;

    public CacheLoader(ApiMasterRepository apiMasterRepository, ClientSubscriptionPlanMappingRepository subscriptionPlanMappingRepository, CacheManager cacheManager, RedisTemplate<String, String> redisTemplate, ObjectMapper objectMapper) {
        this.apiMasterRepository = apiMasterRepository;
        this.subscriptionPlanMappingRepository = subscriptionPlanMappingRepository;
        this.cacheManager = cacheManager;
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }


    @PostConstruct
    public void loadCache() throws DeserializeException {
        Cache cache = cacheManager.getCache(CommonConstants.CACHE);
        if (cache == null) {
            throw new IllegalStateException("Cache not found");
        }
        List<ApiFeatureDTO> apiMasterFeatures = apiMasterRepository.findAllFeatures();
        List<ClientSubscription> clientSubscriptions = subscriptionPlanMappingRepository.findAllClientSubscription();
        cache.put(CommonConstants.API_MASTER, apiMasterFeatures);
        cache.put(CommonConstants.CLIENT_FEATURE_SUBSCRIPTION, clientSubscriptions);
    }
    public <T> List<T> getListFromRedis(
            String key,
            TypeReference<List<T>> typeReference) {

        String json = Objects.requireNonNull(redisTemplate.opsForValue().get(key));

        if (json.isBlank()) {
            return Collections.emptyList();
        }

        try {
            return objectMapper.readValue(json, typeReference);
        } catch (JsonProcessingException e) {
            throw new DeserializeException(
                    "Failed to deserialize Redis key: " + key, e);
        }
    }
    }
