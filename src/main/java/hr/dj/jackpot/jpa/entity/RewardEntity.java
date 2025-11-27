package hr.dj.jackpot.jpa.entity;

import hr.dj.jackpot.domain.JackpotId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "JACKPOT_REWARD")
@EntityListeners(AuditingEntityListener.class)
public class RewardEntity {

    @Id
    private long betId;

    private long userId;

    @Enumerated(EnumType.STRING)
    private JackpotId jackpotId;

    private BigDecimal jackpotRewardAmount;

    @CreatedDate
    private LocalDateTime createdAt;
}
