package com.coherent.kyntra_auth_service.producer;


import com.coherent.kyntra_auth_service.model.EventMessage;
import lombok.Getter;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.connection.stream.StreamRecords;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component

@Getter
@Setter
public class UserEventProducer {


    private final StringRedisTemplate redisTemplate;


    private Logger  log = LoggerFactory.getLogger(UserEventProducer.class);

    @Value("${redis.stream.name}")
    private String stream;

    public UserEventProducer(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }


    public void publish( EventMessage event) {


        event.setEventId(UUID.randomUUID().toString());
        event.setCreatedAt(LocalDateTime.now());
        event.setSource("AUTH_SERVICE");

        Map<String, String> stringEvent = new HashMap<>();

        stringEvent.put("eventId", event.getEventId());
        stringEvent.put("eventType", event.getEventType());
        stringEvent.put("aggregateId", event.getAggregateId());
        stringEvent.put("source", event.getSource());
        stringEvent.put("createdAt", event.getCreatedAt().toString());

        if (event.getPayload() != null) {
            event.getPayload().forEach(
                    (key, value)
                            -> stringEvent.put("payload." + key, value == null ? null : String.valueOf(value))
            );
        }
        var recordId = redisTemplate.opsForStream()
                .add(StreamRecords.mapBacked(stringEvent)
                        .withStreamKey(stream));

        log.info(
                "RedisStream PRODUCER | stream={} | messageId={} | payload={}",
                stream,
                recordId,
                stringEvent
        );
    }
}
