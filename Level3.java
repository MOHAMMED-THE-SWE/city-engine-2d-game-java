package game;

import org.jbox2d.common.Vec2;

public class Level3 extends GameLevel {
    public Level3(Game game) {
        super(game);

        // Customize bomb/coin positions differently from Level1
        for (int i = 0; i < 7; i++) {
            new Bomb(this).setPosition(new Vec2(-10 + i*5, -3)); // Higher bombs
        }

        // Add more coins
        for (int i = 0; i < 8; i++) {
            new Coins(this).setPosition(new Vec2(-8 + i*2, 5));
        }
    }

    @Override
    public boolean isComplete() {
        return getFrog().getCoinCount() >= 5; // Require more coins
    }
}