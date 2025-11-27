package hr.dj.jackpot.domain;

import hr.dj.jackpot.api.dto.BetResult;
import hr.dj.jackpot.api.dto.BetResultQuery;
import hr.dj.jackpot.api.dto.SubmitBetCommand;
import hr.dj.jackpot.domain.service.JackpotService;
import hr.dj.jackpot.jpa.entity.BetEntity;
import hr.dj.jackpot.jpa.entity.RewardEntity;
import hr.dj.jackpot.jpa.repository.BetRepository;
import hr.dj.jackpot.jpa.repository.RewardRepository;
import hr.dj.jackpot.message.publisher.JackpotPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class JackpotManager {

    public static final LocalDateTime APP_START_TIME = LocalDateTime.now();

    private final JackpotPublisher jackpotPublisher;
    private final BetRepository betRepository;
    private final RewardRepository rewardRepository;
    private final Map<JackpotId, JackpotService> jackpotServiceMap;

    public JackpotManager(JackpotPublisher jackpotPublisher, List<JackpotService> jackpotServiceList, BetRepository betRepository, RewardRepository rewardRepository) {
        this.jackpotPublisher = jackpotPublisher;
        this.betRepository = betRepository;
        this.rewardRepository = rewardRepository;
        this.jackpotServiceMap = jackpotServiceList.stream()
                .collect(Collectors.toMap(JackpotService::jackpotId, Function.identity()));
    }

    public void submitBet(SubmitBetCommand command) {
        jackpotPublisher.publishSubmitBet(command);
    }

    @Transactional
    public void handleBetSubmitted(SubmitBetCommand command) {
        if (betRepository.findById(command.betId()).isPresent()) {
            throw new IllegalArgumentException();
        }

        final JackpotService service = jackpotServiceMap.get(command.jackpotId());
        final JackpotContext context = buildContext(command.jackpotId(), service);
        final BetEntity bet = service.contributeBet(command, context);
        final RewardEntity reward = service.evaluateBet(bet, context);
        betRepository.save(bet);
        rewardRepository.save(reward);
    }

    private JackpotContext buildContext(JackpotId jackpotId, JackpotService service) {
        final Optional<BetEntity> latestBet = betRepository.findCurrentJackpotAmountByJackpotId(jackpotId);
        final BigDecimal previousJackpotAmount = latestBet
                .map(BetEntity::getCurrentJackpotAmount)
                .orElseGet(service::getInitialAmount);

        final Optional<RewardEntity> latestRewarded = rewardRepository.findLastJackpotRewarded(jackpotId);

        if (latestBet.isPresent() && latestRewarded.isPresent()) {
            if (latestBet.get().getBetId() == latestRewarded.get().getBetId()) {
                return new JackpotContext(service.getInitialAmount());
            }
        }

        return new JackpotContext(previousJackpotAmount);
    }

    @Transactional(readOnly = true)
    public BetResult checkBetResult(BetResultQuery query) {
        final RewardEntity reward = rewardRepository.findById(query.betId()).orElseThrow(IllegalArgumentException::new);
        return new BetResult(reward.getBetId(), reward.getJackpotRewardAmount());
    }
}
