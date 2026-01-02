package amazons.figures;

import amazons.IllegalMoveException;
import amazons.board.Board;
import amazons.board.Position;
import amazons.player.PlayerID;

public class EmptyFigure implements Figure{



    private EmptyFigure(){

    }


    //using sengleton pattern
    public static EmptyFigure EMPTY_FIGURE = new EmptyFigure();
    @Override
    public boolean canMoveTo(Position position, Board board) throws IllegalMoveException {
        throw new IllegalMoveException("Empty figure cannot move!");
    }

    @Override
    public void moveTo(Position position, Board board) throws IllegalMoveException {
        throw new IllegalMoveException("Empty figure cannot move!");
    }

    @Override
    public void setPosition(Position position) {

    }

    @Override
    public PlayerID getPlayerID() {
        return PlayerID.NONE;
    }
}
