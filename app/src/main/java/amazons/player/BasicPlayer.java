
package amazons.player;

import amazons.IllegalMoveException;
import amazons.board.*;
import amazons.figures.Amazon;
import amazons.figures.Figure;
import amazons.figures.MovableFigure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class BasicPlayer implements Player {
    private PlayerID playerID;
    private final Random random = new Random();
    private int boardHeight;
    private int boardWidth;
    private Board board;
    ArrayList<Figure>[] figures= new ArrayList[2];
    private List<Position>[] initialPositions;




    public BasicPlayer(int boardWidth, int boardHeight, PlayerID playerID, List<Position>[] initialPositions) {
        this.playerID = playerID;
        this.boardHeight = boardHeight;
        this.boardWidth = boardWidth;
        this.initialPositions = initialPositions;
        this.initialize(boardWidth, boardHeight, playerID, initialPositions);
    }


    @Override
    public void initialize(int boardWidth, int boardHeight, PlayerID playerID, List<Position>[] initialPositions) {
        this.playerID = playerID;
        this.board = new MatrixBoard(boardHeight, boardWidth);
        this.figures[this.playerID.index] = new ArrayList<>();
        this.figures[this.playerID.opponent().index] = new ArrayList<>();//utilisable dans la class greedyplayer

        for (Position p : initialPositions[playerID.index]) {
            Amazon amazon = new Amazon(p, playerID.index);
            this.figures[playerID.index].add(amazon);
            this.board.setFigure(p, amazon);
        }
        for (Position p : initialPositions[playerID.opponent().index]) {
            Amazon amazon = new Amazon(p, playerID.index);
            this.figures[this.playerID.opponent().index].add(amazon);
            this.board.setFigure(p, amazon);
        }



    }

    // Remplacez ceci par la logique réelle pour obtenir des positions adjacentes
    public List<Position> getPositionsAdjacentes(Amazon amazon,Board b) {
        // Obtenez les coordonnées x et y de la position donnée
        int x = amazon.getPosition().getX();
        int y = amazon.getPosition().getY();


        // Liste des déplacements possibles (haut, bas, gauche, droite)
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0},{-1, -1},{-1, 1},{1, -1},{1, 1}};

        List<Position> positionsAdjacentes = new ArrayList<>();

        // Calcul de la nouvelle position en utilisant la direction choisie
        for (int[] direction : directions) {
            int newX = x + direction[0];
            int newY = y + direction[1];

            // Ajoutez la nouvelle position à la liste des positions adjacentes si elle est valide
            if (amazon.canMoveTo(new Position(newX, newY),b)){
                positionsAdjacentes.add(new Position(newX, newY));
            }

        }

        return positionsAdjacentes;
    }


    @Override
    public Move play(Move opponentMove) {

        Move move;
        List<Position> positions;
        MovableFigure newamazon;
        Position oldposition;
        if (opponentMove!=Move.DUMMY_MOVE){
            board.moveFigure(opponentMove.getAmazonStartPosition(),opponentMove.getAmazonDstPosition());
            board.shootArrow(opponentMove.getAmazonDstPosition(),opponentMove.getArrowDestPosition());

        }

        do {
            positions = new ArrayList<Position>();
            newamazon = (MovableFigure) figures[this.playerID.index].get(random.nextInt(figures[this.playerID.index].size() ));

            positions = getPositionsAdjacentes((Amazon)newamazon,this.board);
        } while (positions.isEmpty());
        Position choosenMove= positions.get(random.nextInt(positions.size() ));
        oldposition=new Position(((Amazon)newamazon).getPosition().getX(), ((Amazon)newamazon).getPosition().getY());
        try{
            board.moveFigure(((Amazon)newamazon).getPosition(),choosenMove);}
        catch (IllegalMoveException e) {
            throw new IllegalMoveException(e+"1");
        }

        positions = new ArrayList<Position>();
        positions = getPositionsAdjacentes((Amazon) newamazon,this.board);
        Position choosenArrow= positions.get(random.nextInt(positions.size()));
        try{board.shootArrow(((Amazon)newamazon).getPosition(),choosenArrow);}
        catch (IllegalMoveException e) {
            throw new IllegalMoveException(e+"1");}
        move=new Move(oldposition,choosenMove,choosenArrow);
        return move;
    }


    @Override
    public boolean isGUIControlled() {
        return false;
    }

    @Override
    public PlayerID getPlayerID() {
        return playerID;
    }


    public Board getBoard() {
        return this.board;
    }


    public List<Position> getinitialPositions(int i){

        return initialPositions[i];
    }

    public List<Figure> getFigure(int i){

        return figures[i];
    }

}

