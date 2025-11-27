package hr.dj.jackpot.api.controller;

import hr.dj.jackpot.api.dto.BetResult;
import hr.dj.jackpot.api.dto.BetResultQuery;
import hr.dj.jackpot.api.dto.SubmitBetCommand;
import hr.dj.jackpot.domain.JackpotManager;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/jackpot")
public class JackpotController {

    private final JackpotManager jackpotManager;

    @PostMapping("/submit-bet")
    public ResponseEntity<Void> submitBet(@Valid @RequestBody SubmitBetCommand command) {
        jackpotManager.submitBet(command);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/evaluate-bet")
    public ResponseEntity<BetResult> checkBet(@Valid @RequestBody BetResultQuery query) {
        return ResponseEntity.ok(jackpotManager.checkBetResult(query));
    }
}
