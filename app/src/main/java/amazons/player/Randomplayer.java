package amazons.player;

import amazons.board.Board;
import amazons.board.Position;
import amazons.figures.Amazon;

import java.util.ArrayList;
import java.util.List;


public class Randomplayer extends BasicPlayer{
    public Randomplayer(int boardWidth, int boardHeight, PlayerID playerID, List<Position>[] initialPositions) {
        super(boardWidth, boardHeight, playerID, initialPositions);
    }

    public List<Position> getPositionsAdjacentes(Amazon amazon, Board b) {

        List<Position> positionsAdjacentes = new ArrayList<>();
        List<Position> positions = amazon.getAccessiblePositions(b);

        // Calcul de la nouvelle position en utilisant la direction choisie
        for (Position p : positions) {


            // Ajoutez la nouvelle position à la liste des positions adjacentes si elle est valide
            if (amazon.canMoveTo(p,b)){
                positionsAdjacentes.add(p);
            }

        }

        return positionsAdjacentes;
    }
}
