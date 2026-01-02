package amazons;


import amazons.board.Position;
import amazons.player.Move;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;




class MoveTest {

    private Move testMove;
    private final Position amazonStartPosition = new Position(0,0);
    private final Position amazonDstPosition = new Position(1,1);
    private final Position arrowDstPosition  = new Position(1,2);
    @BeforeEach
    void setTestMove(){
        testMove = new Move(amazonStartPosition, amazonDstPosition, arrowDstPosition);
    }
    @Test
    void testGetters() {
        assertThat(testMove.getAmazonStartPosition()).isEqualTo(amazonStartPosition);
        assertThat(testMove.getAmazonDstPosition()).isEqualTo(amazonDstPosition);
        assertThat(testMove.getArrowDestPosition()).isEqualTo(arrowDstPosition);
    }
    @Test
    void testToString() {
        String expectedString = "(0,0):(1,1)->(1,2)";
        assertThat(testMove.toString()).isEqualTo(expectedString);
    }
    @Test
    void testHashCode() {
        Move sameMove = new Move(amazonStartPosition, amazonDstPosition, arrowDstPosition);
        assertThat(testMove.hashCode()).isEqualTo(sameMove.hashCode());
    }


    @Test
    void testEquals() {
        Move sameMove = new Move(amazonStartPosition, amazonDstPosition, arrowDstPosition);
        Move differentMove = new Move(new Position(2, 2), new Position(3, 3), new Position(4, 4));

        assertThat(testMove).isEqualTo(testMove); // Reflexivity
        assertThat(testMove).isEqualTo(sameMove); // Symmetry
        assertThat(sameMove).isEqualTo(testMove); // Symmetry
        assertThat(testMove).isNotEqualTo(differentMove); // Inequality
        assertThat(testMove).isNotEqualTo(null); // Inequality with null
        assertThat(testMove).isNotEqualTo("SomeString"); // Inequality with different type
    }


}