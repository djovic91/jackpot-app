package hr.dj.jackpot.message.publisher;

import hr.dj.jackpot.api.dto.SubmitBetCommand;
import hr.dj.jackpot.config.KafkaConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JackpotPublisher {

    private final KafkaTemplate<Long, SubmitBetCommand> kafkaTemplate;

    public void publishSubmitBet(SubmitBetCommand command) {
        kafkaTemplate.send(KafkaConfig.TOPIC_JACKPOT_BETS_NAME, command);
    }
}
