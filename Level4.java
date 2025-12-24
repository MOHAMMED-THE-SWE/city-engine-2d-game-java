package game;

import org.jbox2d.common.Vec2;

public class Level4 extends GameLevel {
    public Level4(Game game) {
        super(game);

        // Spiral bomb pattern
        new Bomb(this).setPosition(new Vec2(0, -5));
        new Bomb(this).setPosition(new Vec2(3, -3));
        new Bomb(this).setPosition(new Vec2(5, 0));
        new Bomb(this).setPosition(new Vec2(3, 3));
        new Bomb(this).setPosition(new Vec2(0, 5));
        new Bomb(this).setPosition(new Vec2(2, 5));

        // Coins in corners
        for (int i = 0; i < 10; i++) {
            new Coins(this).setPosition(new Vec2(-8 + i*2, 5));
        }
    }

    @Override
    public boolean isComplete() {
        return getFrog().getCoinCount() >= 6; // Fewer but harder-to-get coins
    }
}