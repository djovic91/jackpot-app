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
@Table(name = "JACKPOT_BET")
@EntityListeners(AuditingEntityListener.class)
public class BetEntity {

    @Id
    private long betId;

    private long userId;

    @Enumerated(EnumType.STRING)
    private JackpotId jackpotId;

    private BigDecimal stakeAmount;
    private BigDecimal contributionAmount;
    private BigDecimal currentJackpotAmount;

    @CreatedDate
    private LocalDateTime createdAt;
}
