package amazons.figures;

import amazons.IllegalMoveException;
import amazons.board.Board;
import amazons.board.Position;
import amazons.player.PlayerID;

public class ArrowFigure implements Figure{


    private ArrowFigure(){

    }

    public static ArrowFigure ARROW_FIGURE = new ArrowFigure();
    @Override
    public boolean canMoveTo(Position position, Board board)  throws IllegalMoveException {
        throw new IllegalMoveException("Arrow figure cannot move!");
    }

    @Override
    public void moveTo(Position position, Board board) throws IllegalMoveException{
        throw new IllegalMoveException("Arrow figure cannot move!");
    }

    @Override
    public void setPosition(Position position) {

    }

    @Override
    public PlayerID getPlayerID() {
        return PlayerID.NONE;
    }
}

