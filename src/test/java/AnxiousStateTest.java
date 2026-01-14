import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnxiousStateTest {
    private AnxiousState anxiousState;
    private Character character;

    @BeforeEach
    void setUp() {
        anxiousState = new AnxiousState();
        character = new Character();
    }

    @Test
    void handleGoodEvent_shouldIncreaseWeightSlightly() {
        anxiousState.handleGoodEvent(character);
        
        assertEquals(105, character.getWeight());
        assertEquals(500, character.getAltitude());
    }

    @Test
    void handleBadEvent_withEnoughWeight_shouldDecreaseWeightAndAltitude() {
        character.changeWeight(100); // Вес = 200
        anxiousState.handleBadEvent(character);
        
        assertEquals(170, character.getWeight());
        assertEquals(300, character.getAltitude());
    }

    @Test
    void handleBadEvent_withLowWeight_shouldThrowException() {
        character.changeWeight(-60); // Вес = 40
        Exception exception = assertThrows(WeightException.class, () -> {
            anxiousState.handleBadEvent(character);
        });
        assertEquals("Слишком мало веса! Критическая ситуация.", exception.getMessage());
    }

    @Test
    void getMood_shouldReturnAnxious() {
        assertEquals(Mood.ANXIOUS, anxiousState.getMood());
    }
}