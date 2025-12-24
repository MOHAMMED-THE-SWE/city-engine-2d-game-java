package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public abstract class GameLevel extends World{

    private Frog frog;

    private Game game;

    public GameLevel(Game game){

        this.game = game;

        // make the ground
        Shape groundShape = new BoxShape(11, 0.5f);
        StaticBody ground = new StaticBody(this, groundShape);
        ground.setPosition(new Vec2(0f, -12f));

        // make some walls
        frog = new Frog(this);
        frog.setPosition(new Vec2(0,-11));
        frog.addCollisionListener(new CoinPickup(frog, game));
        frog.addCollisionListener(new BombPickup(frog));

        new Bomb(this).setPosition(new Vec2(5, -5));
        new Bomb(this).setPosition(new Vec2(-5, -5));
        // make platforms
        Shape platformShape1 = new BoxShape(3, 0.5f); // Shape of the first platform
        StaticBody platform1 = new StaticBody(this, platformShape1); // Create a static body for the first platform
        platform1.setPosition(new Vec2(-6, -7f)); // Set the position of the first platform
        // Set the color of the first platform
        Shape platformShape2 = new BoxShape(3, 0.5f); // Shape of the first platform
        StaticBody platform2 = new StaticBody(this, platformShape2); // Create a static body for the first platform
        platform2.setPosition(new Vec2(5, -4f));



        Shape platformShape4 = new BoxShape(3, 0.5f); // Shape of the first platform
        StaticBody platform4 = new StaticBody(this, platformShape4); // Create a static body for the first platform
        platform4.setPosition(new Vec2(-9, 4f));

        Shape platformShape5 = new BoxShape(3, 0.5f); // Shape of the first platform
        StaticBody platform5 = new StaticBody(this, platformShape5); // Create a static body for the first platform
        platform5.setPosition(new Vec2(7, 8f));

//        Shape platformShape6 = new BoxShape(3, 0.5f); // Shape of the first platform
//        StaticBody platform6 = new StaticBody(this, platformShape6); // Create a static body for the first platform
//        platform6.setPosition(new Vec2(-5, 12f));

//        Shape platformShape7 = new BoxShape(3, 0.5f); // Shape of the fourth platform
//        StaticBody platform7 = new StaticBody(this, platformShape7); // Create a static body for the fourth platform
//        platform7.setPosition(new Vec2(-7, 14f)); // Set initial position of the fourth platform
//       // Set color of the fourth platform

        // Variables to control platform movement
        float leftBound = -12; // Left boundary for the platform's movement
        float rightBound = 5; // Right boundary for the platform's movement
        float speed = 0.05f; // Movement speed of the platform (small value for smooth movement)



        // Add a StepListener to handle the platform's movement
        this.addStepListener(new StepListener() {
            private boolean movingRight = true; // Track the movement direction of the platform/
            @Override
            public void preStep(StepEvent stepEvent) {
                // Get the current position of the platform
                Vec2 position = platform4.getPosition();

                // Move the platform left or right
                if (movingRight) {
                    platform4.setPosition(new Vec2(position.x + speed, 2f)); // Move right and lock y-position
                    if (position.x >= rightBound) {
                        movingRight = false; // Change direction to left
                    }
                } else {
                    platform4.setPosition(new Vec2(position.x - speed, 2f)); // Move left and lock y-position
                    if (position.x <= leftBound) {
                        movingRight = true; // Change direction to right
                    }
                }
            }

            @Override
            public void postStep(StepEvent stepEvent) {
                // Not used
            }
        });
    }




    public Frog getFrog(){
        return frog;
    }

    public abstract boolean isComplete();

}
