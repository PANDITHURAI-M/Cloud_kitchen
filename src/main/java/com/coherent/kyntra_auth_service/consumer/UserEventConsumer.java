package com.coherent.kyntra_auth_service.consumer;


import com.coherent.kyntra_auth_service.constants.CommonConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.connection.stream.Consumer;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.connection.stream.StreamOffset;
import org.springframework.data.redis.connection.stream.StreamReadOptions;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Component
public class UserEventConsumer {


    private final StringRedisTemplate redisTemplate;


    @Value("${redis.stream.name}")
    private String stream;

    @Value("${redis.stream.group}")
    private String group;

    private final String consumer;


    private static final Logger log = LoggerFactory.getLogger(UserEventConsumer.class);

    public UserEventConsumer(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.consumer = "consumer-" + java.lang.management.ManagementFactory.getRuntimeMXBean().getPid();
    }


    @Scheduled(fixedDelay = CommonConstants.FIXED_DELAY)
    public void consume() {

        @SuppressWarnings("unchecked") List<MapRecord<String, Object, Object>> records =
                redisTemplate.opsForStream().read(Consumer.from(group, consumer),
                        StreamReadOptions.empty().count(CommonConstants.CONSUMER_COUNT)
                        .block(java.time.Duration.ofSeconds(5)),
                        StreamOffset.create(stream, ReadOffset.lastConsumed()));


        if (records == null || records.isEmpty()) {
            log.debug("No messages for consumer {}", consumer);
            return;
        }

        for (MapRecord<String, Object, Object> rec : records) {

            Map<Object, Object> data = rec.getValue();

            log.info(
                    "RedisStream Consumer | messageId={} | raw={}",
                    rec.getId(),
                    data
            );

            Map<String, String> payload = new HashMap<>();

            data.forEach((key, value) -> {
                String k = key.toString();
                if (k.startsWith("payload.")) {
                    payload.put(
                            k.substring(8),
                            value == null ? null : value.toString()
                    );
                }
            });

            log.info("Payload rebuilt = {}", payload);

            redisTemplate.opsForStream()
                    .acknowledge(stream, group, rec.getId());
        }
    }
}
