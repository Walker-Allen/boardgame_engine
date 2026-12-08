package engine;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DiceTest {
    @Test
    void rollStaysWithinRange() {
        Dice dice = new Dice(new Random(42));
        for (int i = 0; i < 1000; i++) {
            int value = dice.roll(6);
            assertTrue(value >= 1 && value <= 6);
        }
    }
}