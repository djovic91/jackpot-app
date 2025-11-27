package hr.dj.jackpot.domain.service;

import hr.dj.jackpot.api.dto.SubmitBetCommand;
import hr.dj.jackpot.domain.JackpotContext;
import hr.dj.jackpot.domain.JackpotId;
import hr.dj.jackpot.jpa.entity.BetEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class FixedJackpotServiceTest {

    @Test
    public void contributeBetTest() {
        // given
        final FixedJackpotService service = new FixedJackpotService();
        service.setInitialAmount(new BigDecimal("1000.0"));
        service.setContributionPercentage(new BigDecimal("50.0"));
        service.setSuccessPercentage(50.0);

        // when
        final SubmitBetCommand command1 = new SubmitBetCommand(1, 1, JackpotId.FIXED, new BigDecimal("120.0"));
        final JackpotContext context1 = new JackpotContext(new BigDecimal("1000.0"));
        final BetEntity bet1 = service.contributeBet(command1, context1);

        // then
        Assertions.assertEquals(new BigDecimal("1060.00"), bet1.getCurrentJackpotAmount());

        // when
        final SubmitBetCommand command2 = new SubmitBetCommand(1, 1, JackpotId.FIXED, new BigDecimal("40.0"));
        final JackpotContext context2 = new JackpotContext(new BigDecimal("1060.0"));
        final BetEntity bet2 = service.contributeBet(command2, context2);

        // then
        Assertions.assertEquals(new BigDecimal("1080.00"), bet2.getCurrentJackpotAmount());
    }
}
