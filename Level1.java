package game;

import city.cs.engine.BoxShape;
import city.cs.engine.Shape;
import city.cs.engine.StaticBody;
import org.jbox2d.common.Vec2;

public class Level1 extends GameLevel{

    public Level1(Game game){
        super(game);


        // make a platform
        Shape shape = new BoxShape(3, 0.5f);
        StaticBody platform = new StaticBody(this, shape);
        platform.setPosition(new Vec2(-5f, 4));

        for (int i=0; i<5; i++){
            Coins c = new Coins(this);
            c.setPosition(new Vec2(-7 + i*3, 10));
        }
        for (int i = 0; i < 3; i++) {
            Bomb bomb = new Bomb(this);
            bomb.setPosition(new Vec2(-8 + i*4, 10)); }



    }

    @Override
    public boolean isComplete() {
        return getFrog().getCoinCount() > 3;
    }
}
