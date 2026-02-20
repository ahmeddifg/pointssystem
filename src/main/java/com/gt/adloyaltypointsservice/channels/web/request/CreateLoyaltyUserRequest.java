package com.gt.adloyaltypointsservice.channels.web.request;

import jakarta.validation.constraints.NotNull;

public record CreateLoyaltyUserRequest(@NotNull(message = "userBusinessId is required")
                                       String userBusinessId) {

}
