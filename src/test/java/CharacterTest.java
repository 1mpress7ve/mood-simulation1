import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CharacterTest {
    private Character character;

    @BeforeEach
    void setUp() {
        character = new Character();
    }

    @Test
    void initialState_shouldBeNeutral() {
        assertEquals(Mood.NEUTRAL, character.getMood());
    }

    @Test
    void changeWeight_positiveValue_shouldIncreaseWeight() {
        character.changeWeight(20);
        assertEquals(120, character.getWeight());
    }

    @Test
    void changeWeight_negativeValueBelowZero_shouldThrowException() {
        Exception exception = assertThrows(WeightException.class, () -> {
            character.changeWeight(-200);
        });
        assertEquals("Вес не может быть отрицательным!", exception.getMessage());
    }

    @Test
    void checkWeight_belowThreshold_shouldThrowCheckedException() {
        character.changeWeight(-80); // Вес = 20
        Exception exception = assertThrows(WeightCheckException.class, () -> {
            character.checkWeight();
        });
        assertEquals("Критически низкий вес! Требуется корректировка.", exception.getMessage());
    }

    @Test
    void equalsAndHashCode_shouldWorkCorrectly() {
        Character char1 = new Character();
        Character char2 = new Character();
        
        assertTrue(char1.equals(char2));
        assertEquals(char1.hashCode(), char2.hashCode());
        
        char1.changeWeight(10);
        assertFalse(char1.equals(char2));
    }
}