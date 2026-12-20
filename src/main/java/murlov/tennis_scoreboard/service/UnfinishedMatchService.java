package murlov.tennis_scoreboard.service;

import lombok.RequiredArgsConstructor;
import murlov.tennis_scoreboard.exception.NotFoundException;
import murlov.tennis_scoreboard.mapper.MatchMapper;
import murlov.tennis_scoreboard.model.domain.UnfinishedMatch;
import murlov.tennis_scoreboard.model.domain.snapshot.UnfinishedMatchSnapshot;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UnfinishedMatchService {

    private final UnfinishedMatchesStorageService unfinishedMatchesStorageService;
    private final MatchMapper matchMapper;

    public UnfinishedMatchSnapshot getUnfinishedMatchSnapshot(UUID matchUuid) {
        UnfinishedMatch unfinishedMatch = getUnfinishedMatch(matchUuid);

        synchronized (unfinishedMatch) {
            return matchMapper.toSnapshot(unfinishedMatch);
        }
    }

    UnfinishedMatch getUnfinishedMatch(UUID matchUuid) {
        return unfinishedMatchesStorageService.get(matchUuid)
                .orElseThrow(
                        () -> new NotFoundException(
                                "Match with UUID " + matchUuid + " not found"
                        )
                );
    }
}
