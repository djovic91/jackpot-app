package hr.dj.jackpot.jpa.repository;

import hr.dj.jackpot.domain.JackpotId;
import hr.dj.jackpot.jpa.entity.RewardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface RewardRepository extends JpaRepository<RewardEntity, Long> {

    default Optional<RewardEntity> findLastJackpotRewarded(JackpotId jackpotId) {
        return findTop1ByJackpotIdAndJackpotRewardAmountGreaterThanOrderByCreatedAtDesc(jackpotId, BigDecimal.ZERO);
    }

    Optional<RewardEntity> findTop1ByJackpotIdAndJackpotRewardAmountGreaterThanOrderByCreatedAtDesc(JackpotId jackpotId, BigDecimal JackpotRewardAmount);
}
