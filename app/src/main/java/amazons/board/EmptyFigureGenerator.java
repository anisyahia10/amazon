package amazons.board;

import amazons.figures.EmptyFigure;

public class EmptyFigureGenerator implements FigureGenerator{
    @Override
    public Object nextFigure(Position position) {
        return EmptyFigure.EMPTY_FIGURE;
    }
}
