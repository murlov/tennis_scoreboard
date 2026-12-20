package murlov.tennis_scoreboard.service;

import lombok.RequiredArgsConstructor;
import murlov.tennis_scoreboard.model.domain.FinishedMatch;
import murlov.tennis_scoreboard.repository.MatchRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FinishedMatchesSearchService {

    private final MatchRepository matchRepository;

    public List<FinishedMatch> getFinishedMatches(Integer page, String playerName) {
        if (playerName == null) {
            return matchRepository.getFinishedMatches(page);
        } else {
            return matchRepository.getFinishedMatchesByName(page, playerName);
        }
    }
}
