package murlov.tennis_scoreboard.model.domain;

import lombok.Getter;

@Getter
public class TieBreak {

    private Integer firstPlayerTieBreakPoints;
    private Integer secondPlayerTieBreakPoints;

    public TieBreak() {
        firstPlayerTieBreakPoints = 0;
        secondPlayerTieBreakPoints = 0;
    }

    public PointResult addPoint(PlayerNumber playerNumber) {
        Integer playerScore;
        Integer opponentPlayerScore;

        if (playerNumber == PlayerNumber.FIRST) {
            playerScore = firstPlayerTieBreakPoints;
            opponentPlayerScore = secondPlayerTieBreakPoints;
        } else {
            playerScore = secondPlayerTieBreakPoints;
            opponentPlayerScore = firstPlayerTieBreakPoints;
        }

        PointResult pointResult;

        playerScore++;
        if (playerScore >= 7 && (playerScore - opponentPlayerScore) >= 2) {
            playerScore = 0;
            opponentPlayerScore = 0;
            pointResult = PointResult.WON;
        } else {
            pointResult = PointResult.IN_PROGRESS;
        }

        if (playerNumber == PlayerNumber.FIRST) {
            firstPlayerTieBreakPoints = playerScore;
            secondPlayerTieBreakPoints = opponentPlayerScore;
        } else {
            firstPlayerTieBreakPoints = opponentPlayerScore;
            secondPlayerTieBreakPoints = playerScore;
        }

        return pointResult;
    }
}
