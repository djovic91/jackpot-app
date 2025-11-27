package hr.dj.jackpot.api.dto;

import hr.dj.jackpot.domain.JackpotId;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record SubmitBetCommand(@NotNull long betId, @NotNull long userId, @NotNull JackpotId jackpotId, @NotNull BigDecimal amount) {
}
