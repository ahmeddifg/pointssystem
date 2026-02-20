package com.gt.adloyaltypointsservice.shared;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gt.adloyaltypointsservice.application.dto.EventPointRuleDto;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class Utility {
    private final ObjectMapper objectMapper;

    public Utility(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public static  String serializeRuleSnapshot(EventPointRuleDto rule) {
        try {
            return objectMapper.writeValueAsString(Map.of(
                    "ruleId", rule.ruleId(),
                    "earnPoints", rule.earnPoints(),
                    "burnPoints", rule.burnPoints(),
                    "pointsExpirationDays", rule.pointsExpirationDays(),
                    "ruleActive", rule.ruleActive()
            ));
        } catch (Exception e) {
            return "{}";
        }
    }
}
