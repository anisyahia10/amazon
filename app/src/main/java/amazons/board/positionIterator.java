package amazons.board;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class positionIterator implements Iterator<Position> {
    private MatrixBoard  matrix;
    private int currentRow;
    private int currentCol;

    public positionIterator(int numberOfColumns, int numberOfRows, MatrixBoard matrix) {
        this.matrix = matrix;
        this.currentRow = 0;
        this.currentCol = 0;
    }
    @Override
    public boolean hasNext() {
        return currentRow < matrix.getNumberOfRows() && currentCol < matrix.getNumberOfColumns() ;
    }


    @Override
    public Position next() {
        if (!hasNext()) {

             throw new NoSuchElementException("No more positions in the board!");

        }

        Position currentPosition =  new Position(currentCol, currentRow);
        currentCol++;
        if (currentCol >= matrix.getNumberOfColumns()) {
            currentCol  = 0;
            currentRow++;
        }
        return currentPosition;
    }
}
