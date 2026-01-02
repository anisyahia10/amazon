package amazons.board;

import amazons.IllegalMoveException;
import amazons.figures.Amazon;
import amazons.figures.ArrowFigure;
import amazons.figures.EmptyFigure;
import amazons.figures.Figure;
import amazons.player.PlayerID;

import java.util.Iterator;

public class MatrixBoard implements Board,Iterable<Figure>{


    Figure[][] matrixBoard;
    private int numberOfColumns;
    private int numberOfRows;


    public MatrixBoard(int numberOfColumns, int numberOfRows){

        this.numberOfColumns=numberOfColumns;
        this.numberOfRows =  numberOfRows;
        // Initialize the board with EmptyFigure

        fill(new EmptyFigureGenerator());
    }

    public int getNumberOfRows(){
        return this.numberOfRows;
    }

    public int getNumberOfColumns(){
        return this.numberOfColumns;
    }
    @Override
    public void setFigure(Position position, Figure figure) {
        if (!this.isOutOfBoard(position) )  matrixBoard[position.getX()][position.getY()] = figure;

    }

    @Override
    public Figure getFigure(Position position) {
        return matrixBoard[position.getX()][position.getY()];
    }

    @Override
    public boolean isEmpty(Position position) {
        if (isOutOfBoard(position)) throw new IllegalMoveException("illegal position");
        return matrixBoard[position.getX()][position.getY()].equals(EmptyFigure.EMPTY_FIGURE);
    }

    @Override
    public boolean isOutOfBoard(Position position) {
        int x = position.getX();
        int y = position.getY();
        if (x < 0 || y < 0 || y >= this.numberOfRows || x >= this.numberOfColumns) return true;
        return false;
    }

    public void moveFigure(Position startPosition, Position dstPosition) throws IllegalMoveException {
        Figure figureToMove = getFigure(startPosition);

        if (!(figureToMove instanceof Amazon)) {
            throw new IllegalMoveException("Only Amazon figures can be moved!");
        }

        Amazon amazonToMove = (Amazon) figureToMove;

        amazonToMove.moveTo(dstPosition,this);
        setFigure(startPosition, EmptyFigure.EMPTY_FIGURE);

    }

    @Override
    public void shootArrow(Position startPosition, Position arrowDstPosition) throws IllegalMoveException {


        // Vérifier si la position de départ contient une amazone
        Figure figureAtStart = getFigure(startPosition);


        // Vérifier si la destination de la flèche est dans la même ligne, colonne ou diagonale que la position de départ
        int rowDiff = arrowDstPosition.getY() - startPosition.getY();
        int colDiff = arrowDstPosition.getX() - startPosition.getX();


        // Vérification de la direction (ligne, colonne ou diagonale)
        if (rowDiff != 0 && colDiff != 0 && Math.abs(rowDiff) != Math.abs(colDiff)) {
            throw new IllegalMoveException("Arrow destination must be in a straight line from the start position!");
        }

        // Vérifier si la destination de la flèche est vide et n'est pas hors du plateau
        if (!isEmpty(arrowDstPosition) || isOutOfBoard(arrowDstPosition)) {
            throw new IllegalMoveException("Arrow destination is not valid!");
        }

        // Vérifier les cases intermédiaires entre la position de départ et la destination de la flèche

        Amazon a= new Amazon(new Position(startPosition.getX(),startPosition.getY()), PlayerID.NONE.index);
        if (!a.canMoveTo(arrowDstPosition,this)){
            throw new IllegalMoveException("Arrow path is obstructed!");
        }


        // Déplacer la flèche vers la destination
        setFigure(arrowDstPosition, ArrowFigure.ARROW_FIGURE);

    }

    public void initialise(){
        this.matrixBoard = new Figure[this.numberOfColumns][this.numberOfRows];
    }

    @Override
    public void fill(FigureGenerator generator) {
        this.initialise();
        for (int row = 0; row < this.numberOfRows; row++) {
            for (int col = 0; col <this.numberOfColumns; col++) {
                setFigure(new Position(col,row), (Figure) generator.nextFigure(new Position(col,row)));
            }

        }
    }

    @Override
    public Iterator<Position> positionIterator() {
        return new positionIterator(numberOfColumns, numberOfRows, this);
    }


    @Override
    public Iterator<Figure> iterator() {
        return new MatrixIterator<Figure>(this.numberOfColumns, this.numberOfRows, this.matrixBoard);
    }



    public String toString() {
        StringBuilder sb = new StringBuilder();

        // Draw the top border of the board
        sb.append("+----".repeat(numberOfColumns)).append("+\n");

        // Draw the content of each row
        for (int row = 0; row < numberOfRows; row++) {
            for (int col = 0; col < numberOfColumns; col++) {
                Figure figure = matrixBoard[col][row];

                if (col == 0) {
                    sb.append("| ");
                }

                if (figure instanceof EmptyFigure) {
                    sb.append("   | ");
                } else if (figure instanceof Amazon) {
                    Amazon amazon = (Amazon) figure;
                    sb.append("A").append(amazon.getPlayerID().ordinal()).append(" | ");
                } else if (figure instanceof ArrowFigure) {
                    sb.append("XX | ");
                }
            }
            sb.append(row).append("\n");

            // Draw the border between rows
            sb.append("+----".repeat(numberOfColumns)).append("+\n");
        }

        // Draw column numbers
        sb.append("");
        for (int col = 0; col < numberOfColumns; col++) {
            sb.append("  ").append(col).append("  ");;
        }


        return sb.toString();
    }
}

