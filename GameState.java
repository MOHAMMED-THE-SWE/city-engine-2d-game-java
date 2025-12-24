package game;

import org.jbox2d.common.Vec2;

import java.io.Serializable;

public class GameState implements Serializable {
    private final int level;
    private final int coinCount;  // Changed from coins
    private final int health;
    private final Vec2 position;

    public GameState(int level, int coinCount, int health, Vec2 position) {
        this.level = level;
        this.coinCount = coinCount;
        this.health = health;
        this.position = position;
    }

    // Getters
    public int getLevel() { return level; }
    public int getCoins() { return coinCount; }  // Updated method name
    public int getHealth() { return health; }
    public Vec2 getPosition() { return position; }
}