package com.gt.adloyaltypointsservice.application.dto.commanddto;

public record UpdateEventSizeCommandDto(
        long eventSizeId,
        String eventSizeName
) {
}
