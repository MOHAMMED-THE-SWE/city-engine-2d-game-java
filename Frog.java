package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Frog extends Walker {
    private int health = 3; // Starting health

    public boolean isAlive() {
        return health > 0;
    }


    private static final Shape frogShape = new PolygonShape(
            -0.11f,2.8f,
            0.87f,1.48f,
            0.99f,0.29f,
            0.24f,-2.32f,
            -1.12f,-2.27f,
            -1.24f,1.21f);

    private static final BodyImage imageLeft =
            new BodyImage("data/Frog.gif", 5f);

    private static final BodyImage imageRight =
            new BodyImage("data/Frog.gif", 5f);

    private int coinCount;

    private int credits;
    public void setCoinsCollected(int coins) { this.coinCount = coins; }
    public void setHealth(int health) { this.health = health; }

    public Frog(World world) {
        super(world, frogShape);
        addImage(imageRight);

        coinCount = 0;
    }


    @Override
    public void startWalking(float speed) {
        super.startWalking(speed);
        if (speed < 0){
            removeAllImages();
            addImage(imageLeft);
        }
        else{
            removeAllImages();
            addImage(imageRight);
        }

    }

    public void addCoins(){
        coinCount++;
        System.out.println("Becoming richer: " +
                "Coins = " + coinCount);
    }
    public int getCoinCount(){
        return coinCount;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    // Add these methods:
    public void deductHealth() {
        health--;
        System.out.println("Ouch! Health: " + health);
        this.removeAllImages();
        this.addImage(new BodyImage("data/Explosion.gif", 5f)); // Hurt image
        new java.util.Timer().schedule(
                new java.util.TimerTask() {
                    @Override
                    public void run() {
                        // Return to normal after 0.5 seconds
                        removeAllImages();
                        addImage(imageRight);
                    }
                },
                500
        );
        if (health <= 0) {
            System.out.println("Game Over!");
            System.exit(0);
        }

    }
    public int getHealth() { return health; }
    public void resetCoins() {
        coinCount = 0;
        System.out.println("Coins reset to 0");
    }

}