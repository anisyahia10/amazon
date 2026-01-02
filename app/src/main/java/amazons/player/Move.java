package amazons.player;

import amazons.board.Board;
import amazons.board.Position;
import amazons.game.Game;

import java.util.Objects;

public class Move {

    public static final Move DUMMY_MOVE = new Move();




    // done

    public Position getAmazonStartPosition() {
        return this.amazonStartPosition;
        // done
    }

    public Position getAmazonDstPosition() {
        return this.amazonDestPosition;
        // done
    }

    public Position getArrowDestPosition() {
        return this.arrowDestPosition;
        // done
    }





    // ajout des attribus et les initialiser
    private final   Position amazonStartPosition;
    private final   Position amazonDestPosition;
    private final Position arrowDestPosition;
    public Move(){
        this.amazonStartPosition=null;
        this.amazonDestPosition=null;
        this.arrowDestPosition=null;
    }
    public Move(Position amazonStartPosition, Position amazonDestPosition, Position arrowDestPosition) {

        this.amazonStartPosition = amazonStartPosition;
        this.amazonDestPosition = amazonDestPosition;
        this.arrowDestPosition = arrowDestPosition;

    }


    //  method equals
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Move move = (Move) o;
        return amazonStartPosition.equals(move.amazonStartPosition) &&
                amazonDestPosition.equals(move.amazonDestPosition) &&
                arrowDestPosition.equals(move.arrowDestPosition);
    }
    //  method toString
    public String toString() {
        return   amazonStartPosition + ":" + amazonDestPosition + "->" + arrowDestPosition;
    }

    //  method hashCode

    public int hashCode() {
        return Objects.hash(amazonStartPosition, amazonDestPosition, arrowDestPosition);
    }


}


