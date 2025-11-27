package hr.dj.jackpot.api.dto;

import java.math.BigDecimal;

public record BetResult(long betId, BigDecimal rewardAmount) {
}
