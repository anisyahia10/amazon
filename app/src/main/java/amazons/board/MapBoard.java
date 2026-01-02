package amazons.board;

import amazons.figures.EmptyFigure;
import amazons.figures.Figure;

import java.util.HashMap;
import java.util.Map;

public class MapBoard extends MatrixBoard  {
    private Map<Position, Figure> positionFigureMap;

    public MapBoard(int numberOfColumns, int numberOfRows) {
        super(numberOfColumns, numberOfRows);

    }

    @Override
    public void setFigure(Position position, Figure figure) {
        positionFigureMap.put(position, figure);
    }

    @Override
    public Figure getFigure(Position position) {
        return positionFigureMap.get(position);
    }

    @Override
    public boolean isEmpty(Position position) {
        return this.getFigure(position)== EmptyFigure.EMPTY_FIGURE;
    }

    public void initialise(){
        this.positionFigureMap = new HashMap<>();
    }
}
