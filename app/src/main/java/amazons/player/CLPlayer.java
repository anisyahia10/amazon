package amazons.player;

import amazons.board.MatrixBoard;
import amazons.board.Position;
import amazons.figures.Amazon;

import java.util.List;
import java.util.Scanner;

public class CLPlayer implements Player {
    private PlayerID playerID;
    private MatrixBoard matboard;
    private final static Scanner inputScanner = new Scanner(System.in);

    @Override
    public boolean isGUIControlled() {
        return false;
    }

    @Override
    public Move play(Move opponentMove) {
        System.out.println(playerID + " select amazon? (enter X Y coordinate)");
        Position amazonPosition = readPositionFromUser();

        System.out.println(playerID + " select destination? (enter X Y coordinate)");
        Position destinationPosition = readPositionFromUser();

        System.out.println(playerID + " where to shoot arrow? (enter X Y coordinate)");
        Position arrowPosition = readPositionFromUser();

        return new Move(amazonPosition, destinationPosition, arrowPosition);
    }

    private Position readPositionFromUser() {
        int x = inputScanner.nextInt();
        int y = inputScanner.nextInt();
        return new Position(x, y);
    }

    @Override
    public void initialize(int boardWidth, int boardHeight, PlayerID playerID, List<Position>[] initialPositions) {
        this.playerID = playerID;
        this.matboard = new MatrixBoard(boardWidth, boardHeight);

       // List<Position> playerInitialPositions = initialPositions[playerID.ordinal()]; // Récupération des positions du joueur actuel
        List<Position> playerInitialPositions = initialPositions[playerID.index];
        for (Position position : playerInitialPositions) {
            this.matboard.setFigure(position, new Amazon(position,this.playerID.index));
        }
    }

    @Override
    public PlayerID getPlayerID() {
        return playerID;
    }
}
