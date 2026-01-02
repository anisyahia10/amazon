package amazons.board;


import amazons.figures.EmptyFigure;
import amazons.figures.Figure;
import amazons.figures.MovableFigure;


import java.util.List;

public class PresetFigureGenerator implements FigureGenerator {

    private final List<MovableFigure> figures;

    public PresetFigureGenerator(List<MovableFigure> figures) {
        this.figures = figures;
    }
    @Override
    public Figure nextFigure(Position position) {
        for (MovableFigure figure1 : figures) {
            if (figure1.getPosition().equals(position)) {
                return (Figure) figure1;
            }
        }
        return EmptyFigure.EMPTY_FIGURE;
    }
}
