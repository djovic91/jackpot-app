package hr.dj.jackpot.message.listener;

import hr.dj.jackpot.api.dto.SubmitBetCommand;
import hr.dj.jackpot.config.KafkaConfig;
import hr.dj.jackpot.domain.JackpotManager;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JackpotListener {

    private final JackpotManager jackpotManager;

    @KafkaListener(topics = KafkaConfig.TOPIC_JACKPOT_BETS_NAME, groupId = KafkaConfig.TOPIC_JACKPOT_BETS_GROUP)
    public void listerSubmitBetCommand(SubmitBetCommand command) {
        jackpotManager.handleBetSubmitted(command);
    }
}
