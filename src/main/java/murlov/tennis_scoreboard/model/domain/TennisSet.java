package murlov.tennis_scoreboard.model.domain;

import lombok.Getter;

@Getter
public class TennisSet {

    private final Game game;
    private final TieBreak tieBreak;
    private int firstPlayerGames;
    private int secondPlayerGames;
    private boolean isTieBreakActive;

    public TennisSet() {
        game = new Game();
        tieBreak = new TieBreak();
        isTieBreakActive = false;
    }

    public PointResult addPoint(PlayerNumber playerNumber) {

        PointResult pointResult;

        int games;
        int opponentGames;

        if (playerNumber == PlayerNumber.FIRST) {
            games = firstPlayerGames;
            opponentGames = secondPlayerGames;
        } else {
            games = secondPlayerGames;
            opponentGames = firstPlayerGames;
        }

        if (isTieBreakActive) {
            pointResult = tieBreak.addPoint(playerNumber);

            if (pointResult == PointResult.WON) {
                games = 0;
                opponentGames = 0;
                isTieBreakActive = false;
            }
        } else {
            pointResult = game.addPoint(playerNumber);

            if (pointResult == PointResult.WON) {
                games++;
                if (games == 6 && opponentGames == 6) {
                    isTieBreakActive = true;
                    pointResult = PointResult.IN_PROGRESS;
                } else if (games == 7 && opponentGames == 5) {
                    games = 0;
                    opponentGames = 0;
                } else if (games == 6 && opponentGames < 5) {
                    games = 0;
                    opponentGames = 0;
                } else {
                    pointResult = PointResult.IN_PROGRESS;
                }
            }
        }

        if (playerNumber == PlayerNumber.FIRST) {
            firstPlayerGames = games;
            secondPlayerGames = opponentGames;
        } else {
            firstPlayerGames = opponentGames;
            secondPlayerGames = games;
        }

        return pointResult;
    }
}
