import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NeutralStateTest {
    private NeutralState neutralState;
    private Character character;

    @BeforeEach
    void setUp() {
        neutralState = new NeutralState();
        character = new Character();
    }

    @Test
    void handleGoodEvent_shouldIncreaseWeightModerately() {
        neutralState.handleGoodEvent(character);
        
        assertEquals(110, character.getWeight());
        assertEquals(500, character.getAltitude());
    }

    @Test
    void handleBadEvent_shouldDecreaseAltitudeModerately() {
        neutralState.handleBadEvent(character);
        
        assertEquals(100, character.getWeight());
        assertEquals(400, character.getAltitude());
    }

    @Test
    void getMood_shouldReturnNeutral() {
        assertEquals(Mood.NEUTRAL, neutralState.getMood());
    }
}