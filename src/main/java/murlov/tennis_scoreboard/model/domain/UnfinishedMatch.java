package murlov.tennis_scoreboard.model.domain;

import lombok.Getter;
import lombok.ToString;
import murlov.tennis_scoreboard.exception.MatchAlreadyFinishedException;
import murlov.tennis_scoreboard.exception.ValidationException;

import java.util.UUID;

@Getter
@ToString
public class UnfinishedMatch {
    private final UUID uuid;
    private final Player firstPlayer;
    private final Player secondPlayer;
    private final TennisSet tennisSet;
    private int firstPlayerSets;
    private int secondPlayerSets;
    private String winnerName;

    public UnfinishedMatch(Player firstPlayer,
                           Player secondPlayer) {
        uuid = UUID.randomUUID();
        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;
        tennisSet = new TennisSet();
        firstPlayerSets = 0;
        secondPlayerSets = 0;
    }

    public void addPoint(String name) {

        if (winnerName != null) {
            throw new MatchAlreadyFinishedException(
                    "Math with UUID " + uuid + " is already finished"
            );
        }

        PlayerNumber playerNumber;
        int playerSets;

        if (name.equals(firstPlayer.name())) {
            playerNumber = PlayerNumber.FIRST;
            playerSets = firstPlayerSets;
        } else if (name.equals(secondPlayer.name())) {
            playerNumber = PlayerNumber.SECOND;
            playerSets = secondPlayerSets;
        } else {
            throw new ValidationException(
                    "Wrong player name"
            );
        }

        PointResult pointResult = tennisSet.addPoint(playerNumber);

        if (pointResult == PointResult.WON) {
            playerSets++;
            if (playerSets == 2) {
                if (playerNumber == PlayerNumber.FIRST) {
                    firstPlayerSets = playerSets;
                    winnerName = firstPlayer.name();
                } else {
                    secondPlayerSets = playerSets;
                    winnerName = secondPlayer.name();
                }
            } else {
                if (playerNumber == PlayerNumber.FIRST) {
                    firstPlayerSets = playerSets;
                } else {
                    secondPlayerSets = playerSets;
                }
            }
        }
    }
}
