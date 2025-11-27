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
public class VariableJackpotService implements JackpotService {

    @Getter
    @Value("${app.jackpot.variable.initial-amount}")
    private BigDecimal initialAmount;

    @Value("${app.jackpot.variable.maximum-amount}")
    private BigDecimal maximumAmount;

    private final Random random = new Random(System.currentTimeMillis());

    @Override
    public JackpotId jackpotId() {
        return JackpotId.VARIABLE;
    }

    @Override
    public BetEntity contributeBet(SubmitBetCommand command, JackpotContext context) {
        final BigDecimal contributionAmount = calculateContributionAmount(command.amount(), context);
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
        final BigDecimal failPercentage = calculateFailPercentage(context);

        boolean isJackpot = BigDecimal.valueOf(random.nextDouble(0.0, 1.0)).compareTo(failPercentage) >= 0 ;
        return RewardEntity.builder()
                .betId(bet.getBetId())
                .userId(bet.getUserId())
                .jackpotId(bet.getJackpotId())
                .jackpotRewardAmount(isJackpot ? bet.getCurrentJackpotAmount() : BigDecimal.ZERO)
                .build();
    }

    BigDecimal calculateFailPercentage(JackpotContext context) {
        final BigDecimal remainingAmountToMaximum = maximumAmount.subtract(context.previousJackpotAmount());
        return remainingAmountToMaximum.divide(maximumAmount, RoundingMode.HALF_UP).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateContributionAmount(BigDecimal betAmount, JackpotContext context) {
        final BigDecimal remainingAmountToMaximum = maximumAmount.subtract(context.previousJackpotAmount());
        final BigDecimal remainingPercentage = remainingAmountToMaximum.divide(maximumAmount, RoundingMode.HALF_UP);
        return betAmount.multiply(remainingPercentage).setScale(2, RoundingMode.HALF_UP);
    }

}
