package game;

import city.cs.engine.*;

public class Coins extends DynamicBody {

    private static final Shape coinShape = new CircleShape(1);

    private static final BodyImage image =
            new BodyImage("data/Coin.gif", 2f);

    public Coins(World w) {
        super(w,coinShape);
        addImage(image);

    }
}
