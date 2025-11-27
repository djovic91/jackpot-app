package hr.dj.jackpot.jpa.repository;

import hr.dj.jackpot.domain.JackpotId;
import hr.dj.jackpot.jpa.entity.BetEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BetRepository extends JpaRepository<BetEntity, Long> {

    default Optional<BetEntity> findCurrentJackpotAmountByJackpotId(JackpotId jackpotId) {
        return findTop1ByJackpotIdOrderByCreatedAtDesc(jackpotId);
    }

    Optional<BetEntity> findTop1ByJackpotIdOrderByCreatedAtDesc(JackpotId jackpotId);
}
