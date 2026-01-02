package amazons.board;

import javafx.scene.input.DataFormat;

import java.io.Serializable;
import java.util.Objects;

//TODO complete the code this class and its documentation

public class Position implements Serializable {
    public static final DataFormat POSITION_FORMAT = new DataFormat("amazons.position");
    int x;
    int y;
    public int getX() {return x;}
    public int getY() {return y;}
    public Position (int x, int y){
        this.x=x;
        this.y=y;
    }
    public boolean isOutOfBounds(int numberOfColumns, int numberOfRows) {
        if(getX()> numberOfRows || getX()<0 || getY()<0 || getY()> numberOfColumns ){
            return true;
        }
        return false;
    }
    // position of the neigbor of this case
    public Position next(CardinalDirection direction) {

        int newX = this.x + direction.deltaColumn;
        int newY = this.y + direction.deltaRow;
        return new Position(newX, newY);

    }
    public CardinalDirection getDirection(Position destPosition){
        return CardinalDirection.getDirection(x,y, destPosition.x, destPosition.y);
    }

    public String toString(){
        return "("+this.x+","+this.y+")";
    }

    public boolean equals(Object o){
        if(this==o)return true;
        if(o==null)return false;
        Position position=(Position) o;
        return (x==position.getX() && y== position.getY());
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}

