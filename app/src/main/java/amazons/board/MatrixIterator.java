package amazons.board;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class MatrixIterator<T> implements Iterator<T> {

    private T[][] matrix;
    private int currentRow;
    private int currentCol;
    private int Row;
    private int Col;

    public MatrixIterator(int numberOfColumns, int numberOfRows, T[][] matrix) {
        this.matrix = matrix;
        this.currentRow = 0;
        this.currentCol = 0;
        this.Col=numberOfColumns;
        this.Row=numberOfRows;
    }
    @Override
    public boolean hasNext() {
        return currentRow < Row ;
    }


    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more elements in the matrix!");
        }

        T element = matrix[currentCol][currentRow];
        currentCol++;
        if (currentCol >= Col) {
            currentCol = 0;
            currentRow++;
        }
        return element;
    }
}
