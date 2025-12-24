package game;

import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;

public class CoinPickup implements CollisionListener {

    private Frog frog;
    private Game game;

    public CoinPickup(Frog f, Game game) {
        this.frog = f;
        this.game = game;
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Coins) {
            frog.addCoins();
            e.getOtherBody().destroy();

            if (((GameLevel) frog.getWorld()).isComplete()) {
                game.goToNextLevel();
            }
        }
    }
}