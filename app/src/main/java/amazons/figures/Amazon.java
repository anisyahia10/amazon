package amazons.figures;

import amazons.board.Board;
import amazons.board.Position;
import amazons.player.PlayerID;

import java.util.ArrayList;
import java.util.List;
import amazons.board.CardinalDirection;
import amazons.IllegalMoveException;

public class Amazon extends MovableFigure implements Figure {
    private Position position;
    private PlayerID playerID;

    public Amazon(Position position, int playerID) {
        this.position = position;
        this.playerID = PlayerID.getPlayerIDFromIndex(playerID);
    }

    public Amazon(PlayerID playerID) {
        super();
    }

    @Override
    public boolean canMoveTo(Position targetPosition, Board board) {
        List<Position> accessiblePositions = getAccessiblePositions(board);

        // Vérifie si la position cible est accessible
        if (!accessiblePositions.contains(targetPosition)) {
            return false;
        }

        // Vérifie si d'autres figures bloquent le chemin
        int deltaX = targetPosition.getX() - this.position.getX();
        int deltaY = targetPosition.getY() - this.position.getY();
        int currentX = this.position.getX();
        int currentY = this.position.getY();

        while (currentX != targetPosition.getX() || currentY != targetPosition.getY()) {
            currentX += Integer.compare(deltaX, 0);
            currentY += Integer.compare(deltaY, 0);

            if (!board.isEmpty(new Position(currentX, currentY))) {
                return false; // Il y a une figure sur le chemin
            }
        }

        return true;
    }

    @Override
    public void moveTo(Position targetPosition, Board board) throws IllegalMoveException {
        if (!canMoveTo(targetPosition, board)) {
            throw new IllegalMoveException("Illegal move!");
        }

        board.setFigure(this.position, EmptyFigure.EMPTY_FIGURE); // Nettoyer l'ancienne position
        setPosition(targetPosition); // Mettre à jour la position
        board.setFigure(targetPosition, this); // Placer l'Amazon à la nouvelle position
    }

    @Override
    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public PlayerID getPlayerID() {
        return playerID;
    }

    @Override
    public List<Position> getAccessiblePositions(Board board) {
        List<Position> accessiblePositions = new ArrayList<>();

        for (CardinalDirection direction : CardinalDirection.values()) {
            Position newPosition = this.position;
            while (true) {
                newPosition = newPosition.next(direction);
                if (board.isOutOfBoard(newPosition) || !board.isEmpty(newPosition)) {
                    break;
                }
                accessiblePositions.add(newPosition);
            }
        }

        return accessiblePositions;
    }

    public Position getPosition() {
        return this.position;
    }
}
