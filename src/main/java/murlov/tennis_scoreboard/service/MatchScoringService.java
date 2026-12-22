package murlov.tennis_scoreboard.service;

import lombok.RequiredArgsConstructor;
import murlov.tennis_scoreboard.dto.PointRequestDto;
import murlov.tennis_scoreboard.exception.NotFoundException;
import murlov.tennis_scoreboard.mapper.MatchMapper;
import murlov.tennis_scoreboard.model.domain.UnfinishedMatch;
import murlov.tennis_scoreboard.model.domain.snapshot.UnfinishedMatchSnapshot;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MatchScoringService {

    private final UnfinishedMatchesStorageService unfinishedMatchesStorageService;
    private final MatchSavingService matchSavingService;
    private final MatchMapper matchMapper;

    public UnfinishedMatchSnapshot addPoint(UUID matchUuid, PointRequestDto pointRequestDto) {
        UnfinishedMatch unfinishedMatch = unfinishedMatchesStorageService.get(matchUuid)
                .orElseThrow(
                        () -> new NotFoundException(
                                "Match with UUID " + matchUuid + " not found"
                        )
                );

        synchronized (unfinishedMatch) {
            if (unfinishedMatchesStorageService.isExists(matchUuid)) {
                unfinishedMatch.addPoint(pointRequestDto.name());

                unfinishedMatch.getWinnerName().ifPresent(
                        winnerName -> matchSavingService.saveMatch(unfinishedMatch, matchUuid, winnerName)
                );

                return matchMapper.toSnapshot(unfinishedMatch);
            } else {
                throw new NotFoundException(
                        "Match with UUID " + matchUuid + " not found"
                );
            }
        }
    }
}
