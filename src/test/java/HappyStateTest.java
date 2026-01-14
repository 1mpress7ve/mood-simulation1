import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HappyStateTest {
    private HappyState happyState;
    private Character character;

    @BeforeEach
    void setUp() {
        happyState = new HappyState();
        character = new Character();
    }

    @Test
    void handleGoodEvent_shouldIncreaseWeightAndAltitude() {
        happyState.handleGoodEvent(character);
        
        assertEquals(120, character.getWeight());
        assertEquals(600, character.getAltitude());
    }

    @Test
    void handleBadEvent_shouldDecreaseAltitudeOnly() {
        happyState.handleBadEvent(character);
        
        assertEquals(100, character.getWeight());
        assertEquals(450, character.getAltitude());
    }

    @Test
    void getMood_shouldReturnHappy() {
        assertEquals(Mood.HAPPY, happyState.getMood());
    }
}