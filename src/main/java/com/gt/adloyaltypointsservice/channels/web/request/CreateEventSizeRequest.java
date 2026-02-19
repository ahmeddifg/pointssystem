package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.NotBlank;

public record CreateEventSizeRequest(
        @NotBlank(message = "Please Enter event size name")
        String eventSizeName) {
}
