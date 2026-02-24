package com.gt.adloyaltypointsservice.application.dto.commanddto;

public record CreateEventTypeCommandDto(
        Long sourceProductId,
        String eventName
) {
}
