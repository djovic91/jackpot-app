package hr.dj.jackpot.domain.service;

import hr.dj.jackpot.api.dto.SubmitBetCommand;
import hr.dj.jackpot.domain.JackpotContext;
import hr.dj.jackpot.domain.JackpotId;
import hr.dj.jackpot.jpa.entity.BetEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class VariableJackpotServiceTest {

    @Test
    public void contributeBetTest() {

        // given
        final VariableJackpotService service = new VariableJackpotService();
        service.setInitialAmount(new BigDecimal("1000.00"));
        service.setMaximumAmount(new BigDecimal("2000.00"));

        // when
        final SubmitBetCommand command1 = new SubmitBetCommand(1, 1, JackpotId.VARIABLE, new BigDecimal("120.0"));
        final JackpotContext context1 = new JackpotContext(new BigDecimal("1000.0"));
        final BetEntity bet1 = service.contributeBet(command1, context1);

        // then
        Assertions.assertEquals(new BigDecimal("1060.00"), bet1.getCurrentJackpotAmount());

        // when
        final SubmitBetCommand command2 = new SubmitBetCommand(1, 1, JackpotId.FIXED, new BigDecimal("40.0"));
        final JackpotContext context2 = new JackpotContext(new BigDecimal("1060.0"));
        final BetEntity bet2 = service.contributeBet(command2, context2);

        // then
        Assertions.assertEquals(new BigDecimal("1078.80"), bet2.getCurrentJackpotAmount());
    }

    @Test
    public void calculateFailPercentageTest() {

        // given
        final VariableJackpotService service = new VariableJackpotService();
        service.setInitialAmount(new BigDecimal("1000.00"));
        service.setMaximumAmount(new BigDecimal("2000.00"));

        // when
        final JackpotContext context1 = new JackpotContext(new BigDecimal("1000.0"));
        final BigDecimal percentage1 = service.calculateFailPercentage(context1);

        // then
        Assertions.assertEquals(new BigDecimal("0.50"), percentage1);

        // when
        final JackpotContext context2 = new JackpotContext(new BigDecimal("1060.0"));
        final BigDecimal percentage2 = service.calculateFailPercentage(context2);

        // then
        Assertions.assertEquals(new BigDecimal("0.47"), percentage2);

        // when
        final JackpotContext context3 = new JackpotContext(new BigDecimal("1078.80"));
        final BigDecimal percentage3 = service.calculateFailPercentage(context3);

        // then
        Assertions.assertEquals(new BigDecimal("0.46"), percentage3);

    }
}
