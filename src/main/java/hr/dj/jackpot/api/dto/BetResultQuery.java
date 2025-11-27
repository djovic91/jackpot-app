package hr.dj.jackpot.api.dto;

import jakarta.validation.constraints.NotNull;

public record BetResultQuery(@NotNull long betId) {
}
