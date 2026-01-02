
package amazons.player;

import amazons.board.Board;
import amazons.board.MatrixBoard;
import amazons.board.Position;

import amazons.figures.Amazon;
import amazons.figures.Figure;

import java.util.*;

public class GreedyPlayer extends Randomplayer  {

    public GreedyPlayer(int boardWidth, int boardHeight, PlayerID playerID, List<Position>[] initialPositions) {
        super(boardWidth, boardHeight, playerID, initialPositions);
    }



    private Board DuplicateBoard(Board b) {
        MatrixBoard m = new MatrixBoard(((MatrixBoard) b).getNumberOfColumns(), ((MatrixBoard) b).getNumberOfRows());

        for (int row = 0; row < m.getNumberOfRows(); row++) {
            for (int col = 0; col < m.getNumberOfColumns(); col++) {
                Figure f = b.getFigure(new Position(col, row));
                m.setFigure(new Position(col, row), f);
            }
        }

        return m;
    }


    private int score(Board Etat, PlayerID Joueur){
        int s=0;
        for(Figure f:getFigure(Joueur.index)){
            s +=((Amazon)f).getAccessiblePositions(Etat).size();
        }

        return s;
    }

    @Override
    public Move play(Move opponentMove) {

        int currentBestScore, currentWorstScore;
        Board amazontable = null;
        Board arrowtable=null;
        int opponentBestMovesCount=0;//nombre de deplacement possible pour l'adversaire
        Move bestAvailableMove=Move.DUMMY_MOVE;
        int opponentWorstMovesCount=4*10*10;//nombre de deplacement possible pour l'adversaire
        Move currentConsideredMove=Move.DUMMY_MOVE;

        if (opponentMove!=Move.DUMMY_MOVE){
            getBoard().moveFigure(opponentMove.getAmazonStartPosition(),opponentMove.getAmazonDstPosition());
            getBoard().shootArrow(opponentMove.getAmazonDstPosition(),opponentMove.getArrowDestPosition());


        }

        for(Figure amazon:getFigure(getPlayerID().index)){

            Position amazonposition=new Position(((Amazon)amazon).getPosition().getX(),((Amazon)amazon).getPosition().getY());

            for(Position position:getPositionsAdjacentes((Amazon) amazon,getBoard())){
                amazontable=DuplicateBoard(getBoard());
                amazon.moveTo(position,amazontable);

                for(Position positionarow:getPositionsAdjacentes((Amazon)amazon,amazontable)){
                    arrowtable=DuplicateBoard(amazontable);
                    arrowtable.shootArrow(position,positionarow);
                    currentBestScore=score(arrowtable, getPlayerID());
                    currentWorstScore=score(arrowtable,getPlayerID().opponent());
                    currentConsideredMove=new Move(amazonposition,position,positionarow);

                    if (bestAvailableMove==Move.DUMMY_MOVE){
                        bestAvailableMove=new Move(
                                new Position(currentConsideredMove.getAmazonStartPosition().getX(),currentConsideredMove.getAmazonStartPosition().getY()),
                                new Position(currentConsideredMove.getAmazonDstPosition().getX(),currentConsideredMove.getAmazonDstPosition().getY()),
                                new Position(currentConsideredMove.getArrowDestPosition().getX(),currentConsideredMove.getArrowDestPosition().getY())
                        );
                    }
                    if (opponentBestMovesCount == currentBestScore){
                        if (opponentWorstMovesCount>currentWorstScore){
                            opponentWorstMovesCount=currentWorstScore;
                            bestAvailableMove=new Move(
                                    new Position(currentConsideredMove.getAmazonStartPosition().getX(),currentConsideredMove.getAmazonStartPosition().getY()),
                                    new Position(currentConsideredMove.getAmazonDstPosition().getX(),currentConsideredMove.getAmazonDstPosition().getY()),
                                    new Position(currentConsideredMove.getArrowDestPosition().getX(),currentConsideredMove.getArrowDestPosition().getY())
                            );
                        }
                    }
                    if (opponentBestMovesCount<currentBestScore){
                        opponentBestMovesCount=currentBestScore;
                        opponentWorstMovesCount=currentWorstScore;
                        bestAvailableMove=new Move(
                                new Position(currentConsideredMove.getAmazonStartPosition().getX(),currentConsideredMove.getAmazonStartPosition().getY()),
                                new Position(currentConsideredMove.getAmazonDstPosition().getX(),currentConsideredMove.getAmazonDstPosition().getY()),
                                new Position(currentConsideredMove.getArrowDestPosition().getX(),currentConsideredMove.getArrowDestPosition().getY())
                               );
                    }


                }

                amazon.moveTo(amazonposition,amazontable);
            }
        }

        getBoard().moveFigure(new Position(bestAvailableMove.getAmazonStartPosition().getX(),bestAvailableMove.getAmazonStartPosition().getY())
                             ,new Position(bestAvailableMove.getAmazonDstPosition().getX(),bestAvailableMove.getAmazonDstPosition().getY()));

        getBoard().shootArrow(new Position(bestAvailableMove.getAmazonDstPosition().getX(),bestAvailableMove.getAmazonDstPosition().getY())
                              ,new Position(bestAvailableMove.getArrowDestPosition().getX(),bestAvailableMove.getArrowDestPosition().getY()));


        return bestAvailableMove;
    }


}
