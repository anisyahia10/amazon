package amazons.game;

import amazons.IllegalMoveException;
import amazons.board.*;
import amazons.figures.Amazon;
import amazons.figures.Figure;
import amazons.figures.MovableFigure;
import amazons.player.Move;
import amazons.player.Player;
import amazons.player.PlayerID;
import java.util.*;


public class Game {
    public static final int NUMBER_OF_PLAYERS = 2;
    public static final int DEFAULT_NUMBER_OF_AMAZONS = 4;
    private static final int DEFAULT_NUMBER_OF_COLUMNS = 10;
    private static  final int DEFAULT_NUMBER_OF_ROWS = 10;

    // TODO Complete the code of this class
    /* Default positions of the amazons TODO: UNCOMMENT
     */
    private static final List<Position> DEFAULT_PLAYER0_POSITIONS =
            List.of(new Position(0,6), new Position(9,6), new Position(3,9), new Position(6,9));
    private static final List<Position> DEFAULT_PLAYER1_POSITIONS =
            List.of(new Position(3,0), new Position(6,0), new Position(0,3), new Position(9,3));



    private final Player[] players = new Player[NUMBER_OF_PLAYERS];

    private PlayerID winner;

    private int turn = 0;
    private boolean isThisIsTheEnd = false;

    private final Board board;
    public final static List<Position>[] initialPositions= new List[]{DEFAULT_PLAYER0_POSITIONS, DEFAULT_PLAYER1_POSITIONS};
    // TODO
    public Game() {
        this.board = new MatrixBoard(DEFAULT_NUMBER_OF_COLUMNS, DEFAULT_NUMBER_OF_ROWS);
    }


    // TODO

    public void initializeGame(Player player0, Player player1) {

        this.players[0] = player0;
        this.players[1] = player1;
        List<Position>[] positions = new List[]{DEFAULT_PLAYER0_POSITIONS, DEFAULT_PLAYER1_POSITIONS};
        // Initialisation des positions initiales pour chaque joueur
        players[0].initialize(this.getNumberOfColumns(), this.getNumberOfRows(), PlayerID.PLAYER_ZERO, positions);
        players[1].initialize(this.getNumberOfColumns(), this.getNumberOfRows(), PlayerID.PLAYER_ONE, positions);

        board.fill(new EmptyFigureGenerator());
        Iterator<Position> positionIterator = board.positionIterator();
        PresetFigureGenerator figureGenerator = new PresetFigureGenerator(createPlayersFiguresWithDefaultPosition());
        while (positionIterator.hasNext()){
            Position nextposition = positionIterator.next();
            Figure nextfigure = figureGenerator.nextFigure(nextposition);
            board.setFigure(nextposition,nextfigure);
        }
        winner=null;
        turn = 0;
        isThisIsTheEnd = false;




    }



    // TODO uncomment

    private List<MovableFigure> createPlayersFiguresWithDefaultPosition(){
        List<MovableFigure> allPlayersFigures = new ArrayList<>();
        for(Position position: DEFAULT_PLAYER0_POSITIONS){
            allPlayersFigures.add(new Amazon(position, 0));
        }
        for(Position position: DEFAULT_PLAYER1_POSITIONS){
            allPlayersFigures.add(new Amazon(position, 1));
        }
        return allPlayersFigures;
    }

    public void updateGame(Move move) {
        if (board.getFigure(move.getAmazonStartPosition()).getPlayerID()==getPlayerID()) {


            Position amazonStartPosition = move.getAmazonStartPosition();
            Position amazonDstPosition = move.getAmazonDstPosition();
            Position arrowDstPosition = move.getArrowDestPosition();

            // Try to move the Amazon and shoot the arrow

            updateGameAmazonMove(amazonStartPosition, amazonDstPosition);

            if (isThisIsTheEnd==false) {
                updateGameArrowShot(amazonDstPosition, arrowDstPosition);
                if (hasLost(board.getFigure(amazonDstPosition).getPlayerID().opponent())) {
                    isThisIsTheEnd=true;
                    winner=board.getFigure(amazonDstPosition).getPlayerID();
                }

            }



        }else{


            isThisIsTheEnd = true;
            winner=getPlayerID().opponent();


        }




    }

    public void updateGameAmazonMove(Position amazonStartPosition, Position amazonDstPosition) {
        try {
            // Déplacer l'amazone de la position de départ à la position d'arrivée
            board.moveFigure(amazonStartPosition, amazonDstPosition);

            // Vérifier si le joueur a perdu en déplaçant l'amazone
            if (hasLost(board.getFigure(amazonDstPosition).getPlayerID())) {
                isThisIsTheEnd = true;
                winner = getWinner(board.getFigure(amazonDstPosition).getPlayerID());

            }

            // Incrémenter le tour
            incrementTurn();
        } catch (IllegalMoveException e) {
            // En cas de mouvement illégal, la partie se termine pour le joueur fautif
            isThisIsTheEnd = true;
            System.out.println(e);
            winner = getWinner(board.getFigure(amazonStartPosition).getPlayerID());

        }
    }

    public void updateGameArrowShot(Position amazonDstPosition, Position arrowDstPosition) {
        try {
            // Tirer la flèche depuis la position de l'amazone vers la position de la flèche
            board.shootArrow(amazonDstPosition, arrowDstPosition);

            // Vérifier si le joueur a perdu en tirant la flèche
            if (hasLost(board.getFigure(amazonDstPosition).getPlayerID())) {
                isThisIsTheEnd = true;
                winner = getWinner(board.getFigure(amazonDstPosition).getPlayerID());

            }

            // Incrémenter le tour
            incrementTurn();
        } catch (IllegalMoveException e) {
            // En cas de tir de flèche illégal, la partie se termine pour le joueur fautif
            isThisIsTheEnd = true;
            System.out.println(e);
            winner = getWinner(board.getFigure(amazonDstPosition).getPlayerID());

        }
    }


    private PlayerID getWinner(PlayerID playerID) {
            return playerID.opponent();
    }





    // TODO
    private boolean hasLost(PlayerID playerID) {
        boolean isThisIsTheEnd  = false;
        // Parcourir toutes les positions des amazones du joueur
        for (Position position : getAllAmazonPositions(playerID)) {
            // Vérifier si l'amazone peut se déplacer à partir de sa position actuelle
            List<Position> accessiblePositions = ((Amazon) board.getFigure(position)).getAccessiblePositions(board);
            if (!accessiblePositions.isEmpty()) {
                isThisIsTheEnd  = true; // Le joueur peut encore jouer
                break; // Sortir de la boucle dès qu'une position accessible est trouvée
            }
        }
        // Si le joueur n'a aucune position accessible, il a perdu
        return !isThisIsTheEnd ;
    }


    private List<Position> getAllAmazonPositions(PlayerID playerID) {
        List<Position> positions = new ArrayList<>();
        for (int row = 0; row < this.getNumberOfRows(); row++) {
            for (int col = 0; col < this.getNumberOfColumns(); col++) {
                Position currentPosition = new Position(col, row);
                Figure figure = board.getFigure(currentPosition);
                if (figure instanceof Amazon && figure.getPlayerID() == playerID) {
                    positions.add(currentPosition);
                }
            }
        }
        return positions;
    }

    // TODO
    public Board getBoard(){
        return this.board;
    }

    // TODO
    public PlayerID getWinner(){
        if (winner==null) return PlayerID.NONE;
        return winner;
    }
    // TODO

    public  PlayerID getPlayerID() {
        // Utiliser la variable 'turn' pour déterminer l'ID du joueur actuel
        if (turn % NUMBER_OF_PLAYERS == 0) {
            return PlayerID.PLAYER_ZERO;
        } else {
            return PlayerID.PLAYER_ONE;
        }
    }

    // TODO
    public Player getPlayer() {return players[turn%NUMBER_OF_PLAYERS]; }

    // TODO
    public boolean hasEnded() {
        return isThisIsTheEnd;
    }

    public void incrementTurn(){
        turn++;
    }

    public int getTurn() {return turn; }

    // TODO
    public int getNumberOfColumns() {
        // TODO : Retournez le nombre de colonnes sur le plateau.
        return ((MatrixBoard)this.board).getNumberOfColumns();
    }

    public int getNumberOfRows() {
        // TODO : Retournez le nombre de lignes sur le plateau.
        return ((MatrixBoard)this.board).getNumberOfRows();
    }
}

