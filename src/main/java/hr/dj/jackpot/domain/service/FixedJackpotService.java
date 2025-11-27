package hr.dj.jackpot.domain.service;

import hr.dj.jackpot.api.dto.SubmitBetCommand;
import hr.dj.jackpot.domain.JackpotContext;
import hr.dj.jackpot.domain.JackpotId;
import hr.dj.jackpot.jpa.entity.BetEntity;
import hr.dj.jackpot.jpa.entity.RewardEntity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

@Component
@Setter(AccessLevel.PACKAGE)
public class FixedJackpotService implements JackpotService {

    @Getter
    @Value("${app.jackpot.fixed.initial-amount}")
    private BigDecimal initialAmount;

    @Value("${app.jackpot.fixed.contribution-percentage}")
    private BigDecimal contributionPercentage;

    @Value("${app.jackpot.fixed.success-percentage}")
    private double successPercentage;

    private final Random random = new Random(System.currentTimeMillis());

    @Override
    public JackpotId jackpotId() {
        return JackpotId.FIXED;
    }

    @Override
    public BetEntity contributeBet(SubmitBetCommand command, JackpotContext context) {
        final BigDecimal contributionAmount = calculateContributionAmount(command.amount());
        final BigDecimal currentJackpotAmount = context.previousJackpotAmount().add(contributionAmount);

        return BetEntity.builder()
                .betId(command.betId())
                .userId(command.userId())
                .jackpotId(command.jackpotId())
                .stakeAmount(command.amount())
                .contributionAmount(contributionAmount)
                .currentJackpotAmount(currentJackpotAmount)
                .build();
    }

    @Override
    public RewardEntity evaluateBet(BetEntity bet, JackpotContext context) {
        boolean isJackpot = random.nextDouble(0.0, 100.0) < successPercentage;
        return RewardEntity.builder()
                .betId(bet.getBetId())
                .userId(bet.getUserId())
                .jackpotId(bet.getJackpotId())
                .jackpotRewardAmount(isJackpot ? bet.getCurrentJackpotAmount() : BigDecimal.ZERO)
                .build();
    }

    private BigDecimal calculateContributionAmount(BigDecimal betAmount) {
        final BigDecimal contributionDecimal = contributionPercentage.divide(PERCENTAGE_TO_DECIMAL, RoundingMode.HALF_UP);
        return betAmount.multiply(contributionDecimal);
    }

}
