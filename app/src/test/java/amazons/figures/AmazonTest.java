package amazons.figures;

import amazons.IllegalMoveException;
import amazons.board.Board;
//import amazons.board.EmptyFigureGenerator;
import amazons.board.EmptyFigureGenerator;
import amazons.board.MatrixBoard;
import amazons.board.Position;
import amazons.player.PlayerID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static amazons.figures.ArrowFigure.ARROW_FIGURE;
import static org.assertj.core.api.Assertions.assertThat;

class AmazonTest {

    private final Position[][] allPositions = new Position[4][3];
    private final List<Position> accessiblePositions = new ArrayList<>();
    private final int NUMBER_OF_COLUMNS = 4;
    private final int NUMBER_OF_ROWS = 3;
    private final Board board = new MatrixBoard(NUMBER_OF_COLUMNS, NUMBER_OF_ROWS);
    private Amazon amazon11;
    @BeforeEach


    /*
                +----+----+----+----+
                |    |    | A1 |    | 0
                +----+----+----+----+
                |    | A0 |    |    | 1
                +----+----+----+----+
                |    | A0 | AR |    | 2
                +----+----+----+----+
                  0    1    2    3"""
    */



    /*
    //pour tester juste les methode de la class amazon pour la tache 7
     */

    void setUp(){
        for(int x=0; x<NUMBER_OF_COLUMNS; x++){
            for(int y=0; y<NUMBER_OF_ROWS; y++){
                allPositions[x][y] = new Position(x,y);
            }
        }
        amazon11 = new Amazon(allPositions[1][1],0);
        board.fill(new EmptyFigureGenerator());
        board.setFigure(allPositions[1][1],amazon11);
        board.setFigure(allPositions[1][2], new Amazon(allPositions[1][2],0));
        board.setFigure(allPositions[2][0], new Amazon(allPositions[2][0],1));
        board.setFigure(allPositions[2][2], ARROW_FIGURE);
        accessiblePositions.add(allPositions[0][0]);
        accessiblePositions.add(allPositions[0][1]);
        accessiblePositions.add(allPositions[0][2]);
        accessiblePositions.add(allPositions[1][0]);
        accessiblePositions.add(allPositions[2][1]);
        accessiblePositions.add(allPositions[3][1]);
    }



    @Test
    void testGetPosition() {
        Position initialPosition = new Position(2, 2);
        Amazon amazon = new Amazon(initialPosition, 1);

        Position currentPosition = amazon.getPosition();

        assertThat(currentPosition).isEqualTo(initialPosition);
    }
    @Test
    void testSetPosition() {
        Position initialPosition = new Position(2, 2);
        Amazon amazon = new Amazon(initialPosition, 1);

        Position newPosition = new Position(4, 2);
        amazon.setPosition(newPosition);

        assertThat(amazon.getPosition()).isEqualTo(newPosition);
    }

    @Test
    void testGetPlayerID() {
        Position initialPosition = new Position(2, 2);
        Amazon amazon = new Amazon(initialPosition, 1);

        assertThat(amazon.getPlayerID()).isEqualTo(PlayerID.getPlayerIDFromIndex(1));
    }

    @Test
    void testCanMoveTo() {
        for (int x = 0; x < NUMBER_OF_COLUMNS; x++) {
            for (int y = 0; y < NUMBER_OF_ROWS; y++) {
                assertThat(amazon11.canMoveTo(allPositions[x][y], board))
                        .isEqualTo(accessiblePositions.contains(allPositions[x][y]));
            }
        }
    }



    @Test
    void testMoveTo() throws IllegalMoveException {
        Board board = new MatrixBoard(5, 5);
        Position initialPosition = new Position(2, 2);
        Amazon amazon = new Amazon(initialPosition,1);

        // Place the Amazon on the board
        board.setFigure(initialPosition, amazon);

        Position newPosition = new Position(4, 2);
        amazon.moveTo(newPosition, board);

        assertThat(board.getFigure(newPosition)).isEqualTo(amazon);
        assertThat(board.getFigure(initialPosition)).isEqualTo(EmptyFigure.EMPTY_FIGURE);
    }


    @Test
    void testGetAccessiblePositions() {
        assertThat(amazon11.getAccessiblePositions(board))
                .hasSameElementsAs(accessiblePositions)
                .hasSize(accessiblePositions.size());
    }



    //test amazon

    @Test
    void testGetAccessiblePositions2() {
        // Création d'un plateau de jeu fictif
        Board board = new MatrixBoard(4, 4);

        // Création d'une amazone pour le test
        Amazon amazon = new Amazon(new Position(2, 2), 0);
        Amazon amazon2 = new Amazon(new Position(3,3 ), 1);
        board.setFigure(new Position(3, 3), amazon2);
        board.setFigure(new Position(1, 1), ArrowFigure.ARROW_FIGURE);

        // Définir les positions accessibles autour de l'amazone sur le plateau
        // (dans cet exemple, nous supposons que toutes les positions autour de l'amazone sont accessibles)
        List<Position> expectedAccessiblePositions = Arrays.asList(
                new Position(2,1),
                new Position(2,0),

                new Position(3,1),
                new Position(3,2),
                new Position(2,3),
                new Position(1,3),
                new Position(1,2),
                new Position(0,2)


        );

        // Vérifier les positions accessibles depuis la position de l'amazone
        assertThat(amazon.getAccessiblePositions(board)).containsExactlyElementsOf(expectedAccessiblePositions);
    }



    @Test
    void testCanMoveTo2() {
        // Création d'un plateau de jeu fictif
        Board board = new MatrixBoard(8, 8);

        // Création d'une amazone pour le test
        Amazon amazon = new Amazon(new Position(2, 2), 0);
        Amazon amazon2 = new Amazon(new Position(6,6 ), 1);
        board.setFigure(new Position(6, 6), amazon2);
        //Exemple de position inaccessible
        assertThat(amazon.canMoveTo(new Position(7, 7), board)).isFalse();
        assertThat(amazon.canMoveTo(new Position(6, 6), board)).isFalse();

        board.setFigure(new Position(4, 4), ArrowFigure.ARROW_FIGURE);
        assertThat(amazon.canMoveTo(new Position(5, 5), board)).isFalse(); // Exemple de position inaccessible



        // Vérifier si l'amazone peut se déplacer vers une position spécifique
        assertThat(amazon.canMoveTo(new Position(3, 3), board)).isTrue();


    }





}