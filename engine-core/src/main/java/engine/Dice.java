package engine;

import java.util.random.RandomGenerator;

public final class Dice {
    private final RandomGenerator random;

    public Dice(RandomGenerator random) {
        this.random = random;
    }

    public int roll(int sides) {
        return random.nextInt(sides) + 1;
    }
}