package murlov.tennis_scoreboard.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import murlov.tennis_scoreboard.dto.FinishedMatchResponseDto;
import murlov.tennis_scoreboard.dto.UnfinishedMatchResponseDto;
import murlov.tennis_scoreboard.dto.NewMatchRequestDto;
import murlov.tennis_scoreboard.dto.NewMatchResponseDto;
import murlov.tennis_scoreboard.mapper.MatchMapper;
import murlov.tennis_scoreboard.model.domain.FinishedMatch;
import murlov.tennis_scoreboard.model.domain.snapshot.UnfinishedMatchSnapshot;
import murlov.tennis_scoreboard.service.FinishedMatchesSearchService;
import murlov.tennis_scoreboard.service.MatchCreatingService;
import murlov.tennis_scoreboard.service.UnfinishedMatchService;
import murlov.tennis_scoreboard.util.validator.MatchValidator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class MatchController {
    private final MatchCreatingService matchCreatingService;
    private final FinishedMatchesSearchService finishedMatchesSearchService;
    private final UnfinishedMatchService unfinishedMatchService;
    private final MatchMapper matchMapper;

    @PostMapping("/matches")
    public ResponseEntity<NewMatchResponseDto> createMatch(
            @RequestBody
            @Valid
            NewMatchRequestDto newMatchRequestDto) {
        MatchValidator.validate(newMatchRequestDto);

        UUID uuid = matchCreatingService.createMatch(newMatchRequestDto);

        return  ResponseEntity
                .created(URI.create("/matches/" + uuid))
                .body(
                        new NewMatchResponseDto(uuid)
                );
    }

    @GetMapping("/matches/{uuid}")
    public ResponseEntity<UnfinishedMatchResponseDto> getMatch(@PathVariable("uuid") UUID matchId) {
        UnfinishedMatchSnapshot unfinishedMatchSnapshot = unfinishedMatchService.getUnfinishedMatchSnapshot(matchId);

        return ResponseEntity.ok(matchMapper.toDto(unfinishedMatchSnapshot));
    }

    @GetMapping("/matches")
    public ResponseEntity<List<FinishedMatchResponseDto>> getMatches(
            @RequestParam(name = "page", required = false, defaultValue = "1")
            @Min(1)
            Integer page,
            @RequestParam(name = "playerName", required = false) String playerName
    ) {
        List<FinishedMatch> finishedMatches = finishedMatchesSearchService.getFinishedMatches(page, playerName);

        return ResponseEntity.ok(matchMapper.toDto(finishedMatches));
    }
}
