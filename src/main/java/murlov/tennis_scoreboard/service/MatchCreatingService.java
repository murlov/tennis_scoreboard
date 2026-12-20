package murlov.tennis_scoreboard.service;

import lombok.RequiredArgsConstructor;
import murlov.tennis_scoreboard.dto.NewMatchRequestDto;
import murlov.tennis_scoreboard.model.domain.Player;
import murlov.tennis_scoreboard.model.domain.UnfinishedMatch;
import murlov.tennis_scoreboard.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MatchCreatingService {

    private final PlayerRepository playerRepository;
    private final UnfinishedMatchesStorageService unfinishedMatchesStorageService;

    public UUID createMatch(NewMatchRequestDto newMatchRequestDto) {
        Player firstPlayer = playerRepository
                .getByName(newMatchRequestDto.firstPlayerName())
                .orElseGet(() -> playerRepository.save(
                        newMatchRequestDto.firstPlayerName()
                ));

        Player secondPlayer = playerRepository
                .getByName(newMatchRequestDto.secondPlayerName())
                .orElseGet(() -> playerRepository.save(
                        newMatchRequestDto.secondPlayerName()
                ));

        UnfinishedMatch unfinishedMatch = new UnfinishedMatch(
                firstPlayer,
                secondPlayer
        );

        unfinishedMatchesStorageService.save(unfinishedMatch);

        return unfinishedMatch.getUuid();
    }
}
