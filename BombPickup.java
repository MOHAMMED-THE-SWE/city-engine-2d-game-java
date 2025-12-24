package game;
import city.cs.engine.*;

public class BombPickup implements CollisionListener {
    private Frog frog;
    private Game game;

    public BombPickup(Frog frog) {
        this.frog = frog;
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Bomb) {
            frog.deductHealth();
            e.getOtherBody().destroy();
        }
    }
}