package com.gt.adloyaltypointsservice.messaging.publishers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gt.adloyaltypointsservice.application.dto.commanddto.EarnCommandDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EarnEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(EarnEventPublisher.class);
    private final ObjectMapper objectMapper;
    private KafkaTemplate<String, String> kafkaTemplate;
    @Value("${loyalty.kafka.topics.earn}")
    private String earnTopic;

    public EarnEventPublisher(KafkaTemplate kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void publishEarnEvent(String  key, EarnCommandDto value) throws JsonProcessingException {
        log.info("Publishing Earn Event: {}, {}",key, objectMapper.writeValueAsString(value));
        kafkaTemplate.send(earnTopic, key, objectMapper.writeValueAsString(value));
    }
}
