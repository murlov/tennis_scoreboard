package murlov.tennis_scoreboard.model.domain;

import lombok.Getter;
import murlov.tennis_scoreboard.exception.ValidationException;

@Getter
public class Game {

    private GamePoints firstPlayerGamePoints;
    private GamePoints secondPlayerGamePoints;

    public Game() {
        firstPlayerGamePoints = GamePoints.ZERO;
        secondPlayerGamePoints = GamePoints.ZERO;
    }

    public PointResult addPoint(PlayerNumber playerNumber) {

        GamePoints playerScore;
        GamePoints opponentPlayerScore;

        if (playerNumber == PlayerNumber.FIRST) {
            playerScore = firstPlayerGamePoints;
            opponentPlayerScore = secondPlayerGamePoints;
        } else {
            playerScore = secondPlayerGamePoints;
            opponentPlayerScore = firstPlayerGamePoints;
        }

        PointResult pointResult;

        switch (playerScore) {
            case GamePoints.ZERO -> {
                playerScore = GamePoints.FIFTEEN;
                pointResult = PointResult.IN_PROGRESS;
            }
            case GamePoints.FIFTEEN -> {
                playerScore = GamePoints.THIRTY;
                pointResult = PointResult.IN_PROGRESS;
            }
            case GamePoints.THIRTY -> {
                playerScore = GamePoints.FORTY;
                pointResult = PointResult.IN_PROGRESS;
            }
            case GamePoints.FORTY -> {
                switch (opponentPlayerScore) {
                    case GamePoints.FORTY -> {
                        playerScore = GamePoints.ADVANTAGE;
                        pointResult = PointResult.IN_PROGRESS;
                    }
                    case GamePoints.ADVANTAGE -> {
                        opponentPlayerScore = GamePoints.FORTY;
                        pointResult = PointResult.IN_PROGRESS;
                    }
                    case GamePoints.ZERO, GamePoints.FIFTEEN, GamePoints.THIRTY -> {
                        playerScore = GamePoints.ZERO;
                        opponentPlayerScore = GamePoints.ZERO;
                        pointResult = PointResult.WON;
                    }
                    default -> throw new ValidationException(
                                "Unexpected points number"
                        );
                }
            }
            case GamePoints.ADVANTAGE -> {
                playerScore = GamePoints.ZERO;
                opponentPlayerScore = GamePoints.ZERO;
                pointResult = PointResult.WON;
            }
            default -> throw new ValidationException(
                        "Unexcepted points number"
                );
        }

        if (playerNumber == PlayerNumber.FIRST) {
            firstPlayerGamePoints = playerScore;
            secondPlayerGamePoints = opponentPlayerScore;
        } else {
            firstPlayerGamePoints = opponentPlayerScore;
            secondPlayerGamePoints = playerScore;
        }

        return pointResult;
    }
}
