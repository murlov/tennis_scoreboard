package murlov.tennis_scoreboard.model.domain.snapshot;

public record UnfinishedMatchSnapshot(PlayerScoreSnapshot firstPlayerScoreSnapshot,
                                      PlayerScoreSnapshot secondPlayerScoreSnapshot,
                                      String winnerName
) {
}