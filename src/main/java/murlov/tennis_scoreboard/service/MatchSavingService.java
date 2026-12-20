package murlov.tennis_scoreboard.service;

import lombok.RequiredArgsConstructor;
import murlov.tennis_scoreboard.model.domain.UnfinishedMatch;
import murlov.tennis_scoreboard.repository.MatchRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MatchSavingService {

    private final MatchRepository matchRepository;
    private final UnfinishedMatchesStorageService unfinishedMatchesStorageService;

     void saveMatch(UnfinishedMatch unfinishedMatch, UUID matchUuid) {
        String firstPlayerName = unfinishedMatch.getFirstPlayer().name();
        String winnerName = unfinishedMatch.getWinnerName();

        int firstPlayerId = unfinishedMatch.getFirstPlayer().id();
        int secondPlayerId = unfinishedMatch.getSecondPlayer().id();

        int winnerId = firstPlayerName.equals(winnerName) ? firstPlayerId : secondPlayerId;

        matchRepository.saveFinishedMatch(
                firstPlayerId,
                secondPlayerId,
                winnerId
        );

        unfinishedMatchesStorageService.remove(matchUuid);
    }
}
