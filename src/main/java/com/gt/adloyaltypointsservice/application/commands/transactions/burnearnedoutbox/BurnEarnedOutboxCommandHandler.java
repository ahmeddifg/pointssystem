package com.gt.adloyaltypointsservice.application.commands.transactions.burnearnedoutbox;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gt.adloyaltypointsservice.channels.web.response.EarnTransactionResponse;
import com.gt.adloyaltypointsservice.persistence.entities.BurnEarnedOutboxEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.BurnEarnedOutboxRepository;
import org.springframework.stereotype.Service;

@Service
public class BurnEarnedOutboxCommandHandler implements BurnEarnedOutboxCommand {

    private final BurnEarnedOutboxRepository burnEarnedOutboxRepository;
    private final ObjectMapper objectMapper;

    public BurnEarnedOutboxCommandHandler(BurnEarnedOutboxRepository burnEarnedOutboxRepository, ObjectMapper objectMapper) {
        this.burnEarnedOutboxRepository = burnEarnedOutboxRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void saveOutboxEvent(String eventType, EarnTransactionResponse earnTransactionResponse) {
        try {
            String payload = objectMapper.writeValueAsString(earnTransactionResponse);
            BurnEarnedOutboxEntity entity = new BurnEarnedOutboxEntity();
            entity.setEventType(eventType);
            entity.setEventPayload(payload);
            burnEarnedOutboxRepository.save(entity);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize outbox event payload", e);
        }
    }
}
