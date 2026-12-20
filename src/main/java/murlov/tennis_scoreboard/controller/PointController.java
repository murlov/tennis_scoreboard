package murlov.tennis_scoreboard.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import murlov.tennis_scoreboard.dto.PointRequestDto;
import murlov.tennis_scoreboard.dto.UnfinishedMatchResponseDto;
import murlov.tennis_scoreboard.mapper.MatchMapper;
import murlov.tennis_scoreboard.model.domain.snapshot.UnfinishedMatchSnapshot;
import murlov.tennis_scoreboard.service.MatchScoringService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PointController {

    private final MatchScoringService matchScoringService;
    private final MatchMapper matchMapper;

    @PostMapping("/matches/{uuid}/point")
    public ResponseEntity<UnfinishedMatchResponseDto> addPoint(@PathVariable("uuid") UUID matchId,
                                                               @RequestBody
                                                               @Valid
                                                               PointRequestDto pointRequestDto) {
        UnfinishedMatchSnapshot unfinishedMatchSnapshot = matchScoringService.addPoint(matchId, pointRequestDto);

        return ResponseEntity.ok(matchMapper.toDto(unfinishedMatchSnapshot));
    }
}
