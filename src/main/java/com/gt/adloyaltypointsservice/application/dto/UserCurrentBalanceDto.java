package com.gt.adloyaltypointsservice.application.dto;

public record UserCurrentBalanceDto(Long balanceId, Long internalUserId, int availableBalance) {
}
