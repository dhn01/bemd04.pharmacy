package com.example.pharmacyservice.models.services.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RefreshScope
@Slf4j
public class KafkaConfigService {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${spring.kafka.template.default-topic}")
    private String defaultTopic;

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaConfigService(
            KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(Object message) {

        log.info("Kafka Broker: {}", bootstrapServers);
        log.info("Kafka Topic: {}", defaultTopic);

        kafkaTemplate.send(defaultTopic, message);
    }
}
