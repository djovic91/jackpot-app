package hr.dj.jackpot.domain.service;

import hr.dj.jackpot.api.dto.SubmitBetCommand;
import hr.dj.jackpot.domain.JackpotContext;
import hr.dj.jackpot.domain.JackpotId;
import hr.dj.jackpot.jpa.entity.BetEntity;
import hr.dj.jackpot.jpa.entity.RewardEntity;

import java.math.BigDecimal;

public interface JackpotService {

    BigDecimal PERCENTAGE_TO_DECIMAL = new BigDecimal(100);

    JackpotId jackpotId();

    BigDecimal getInitialAmount();

    BetEntity contributeBet(SubmitBetCommand command, JackpotContext context);

    RewardEntity evaluateBet(BetEntity bet, JackpotContext context);
}
