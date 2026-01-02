package amazons.board;

import amazons.figures.EmptyFigure;
import amazons.figures.Figure;
import amazons.figures.MovableFigure;

import java.util.*;

public class RandomFigureGenerator implements FigureGenerator {
    private final Random random;
    private final List<MovableFigure> figures;
    private final Iterator<Position> positionIterator;
    private final Set<Position> usedPositions;

    public RandomFigureGenerator(Random random, List<MovableFigure> figures, Iterator<Position> positionIterator) {
        this.random = random;
        this.figures = figures;
        this.positionIterator = positionIterator;
        this.usedPositions = new HashSet<>();
    }

    @Override
    public Figure nextFigure(Position position) {
        while (positionIterator.hasNext()) {
            Position nextPosition = positionIterator.next();
            if (!usedPositions.contains(nextPosition)) {
                usedPositions.add(nextPosition);
                return getRandomFigure(nextPosition);
            }
        }
        return EmptyFigure.EMPTY_FIGURE;
    }

    private Figure getRandomFigure(Position position) {
        if (!figures.isEmpty()) {
            int randomIndex = random.nextInt(figures.size());
            MovableFigure selectedFigure = figures.remove(randomIndex);
            ((Figure)selectedFigure).setPosition(position);
            return (Figure) selectedFigure;
        }
        return EmptyFigure.EMPTY_FIGURE;
    }
}
