package game;
import city.cs.engine.*;

public class Bomb extends DynamicBody {
    private static final Shape shape = new CircleShape(1);
    private static final BodyImage image = new BodyImage("data/bomb.png", 2f);

    public Bomb(World w) {
        super(w, shape);
        addImage(image);
    }
}