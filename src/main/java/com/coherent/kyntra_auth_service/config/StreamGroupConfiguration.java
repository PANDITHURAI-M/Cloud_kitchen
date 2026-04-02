package com.coherent.kyntra_auth_service.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration

public class StreamGroupConfiguration {


    private final StringRedisTemplate redisTemplate;

    @Value("${redis.stream.name}")
    private String stream;

    @Value("${redis.stream.group}")
    private String group;

    private final Logger  log = LoggerFactory.getLogger(StreamGroupConfiguration.class);

    public StreamGroupConfiguration(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }


    @PostConstruct
       public void init(){

        try
        {
            redisTemplate.opsForStream().createGroup(stream,group);
            log.info("consumer group created");
        } catch (Exception e) {
            log.info(" consumer group already exists ");
        }
    }
}
