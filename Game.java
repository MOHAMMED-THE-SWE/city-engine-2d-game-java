//package game;
//
//import city.cs.engine.*;
//import city.cs.engine.Shape;
//import org.jbox2d.common.Vec2;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.KeyEvent;
//import java.awt.event.KeyListener;
//
//public class Game implements KeyListener {
//
//    private DynamicBody frog; // Reference to the frog character
//    private static final float WALK_SPEED = 5f; // Walking speed of the frog
//    private static final float JUMP_SPEED = 10f; // Jumping speed of the frog
//    private boolean isOnGround = false; // Tracks whether the frog is on the ground or not
//
//    /** Initialise a new Game. */
//    public Game() {
//
//        // 1. Create an empty game world
//        World world = new World();
//
//        // 2. Populate the world with bodies (e.g., platforms, collectibles, characters)
//
//        // Create a ground platform
//        Shape shape = new BoxShape(11, 0.5f); // Shape of the ground platform
//        StaticBody ground = new StaticBody(world, shape); // Create a static body for the ground
//        ground.setPosition(new Vec2(0f, -14f)); // Set the position of the ground
//        ground.setFillColor(Color.red); // Set the color of the ground
//
//        // Create a suspended platform
//        Shape platformShape1 = new BoxShape(3, 0.5f); // Shape of the first platform
//        StaticBody platform1 = new StaticBody(world, platformShape1); // Create a static body for the first platform
//        platform1.setPosition(new Vec2(-6, -9f)); // Set the position of the first platform
//        platform1.setFillColor(Color.red); // Set the color of the first platform
//
//        Shape platformShape2 = new BoxShape(3, 0.5f); // Shape of the second platform
//        StaticBody platform2 = new StaticBody(world, platformShape2); // Create a static body for the second platform
//        platform2.setPosition(new Vec2(5, -6f)); // Set the position of the second platform
//        platform2.setFillColor(Color.red); // Set the color of the second platform
//
//        Shape platformShape3 = new BoxShape(3, 0.5f); // Shape of the third platform
//        StaticBody platform3 = new StaticBody(world, platformShape3); // Create a static body for the third platform
//        platform3.setPosition(new Vec2(-7, -2f)); // Set the position of the third platform
//        platform3.setFillColor(Color.red); // Set the color of the third platform
//
//        // Create the fourth platform shape
//        Shape platformShape4 = new BoxShape(3, 0.5f); // Shape of the fourth platform
//        StaticBody platform4 = new StaticBody(world, platformShape4); // Create a static body for the fourth platform
//        platform4.setPosition(new Vec2(-9, 2f)); // Set initial position of the fourth platform
//        platform4.setFillColor(Color.BLUE); // Set color of the fourth platform
//
//        // Variables to control platform movement
//        float leftBound = -12; // Left boundary for the platform's movement
//        float rightBound = 5; // Right boundary for the platform's movement
//        float speed = 0.05f; // Movement speed of the platform (small value for smooth movement)
//
//        // Add a StepListener to handle the platform's movement
//        world.addStepListener(new StepListener() {
//            private boolean movingRight = true; // Track the movement direction of the platform
//
//            @Override
//            public void preStep(StepEvent stepEvent) {
//                // Get the current position of the platform
//                Vec2 position = platform4.getPosition();
//
//                // Move the platform left or right
//                if (movingRight) {
//                    platform4.setPosition(new Vec2(position.x + speed, 2f)); // Move right and lock y-position
//                    if (position.x >= rightBound) {
//                        movingRight = false; // Change direction to left
//                    }
//                } else {
//                    platform4.setPosition(new Vec2(position.x - speed, 2f)); // Move left and lock y-position
//                    if (position.x <= leftBound) {
//                        movingRight = true; // Change direction to right
//                    }
//                }
//            }
//
//            @Override
//            public void postStep(StepEvent stepEvent) {
//                // Not used
//            }
//        });
//
//        Shape platformShape5 = new BoxShape(3, 0.5f); // Shape of the fifth platform
//        StaticBody platform5 = new StaticBody(world, platformShape5); // Create a static body for the fifth platform
//        platform5.setPosition(new Vec2(7, 6f)); // Set the position of the fifth platform
//        platform5.setFillColor(Color.red); // Set the color of the fifth platform
//
//        Shape platformShape6 = new BoxShape(3, 0.5f); // Shape of the sixth platform
//        StaticBody platform6 = new StaticBody(world, platformShape6); // Create a static body for the sixth platform
//        platform6.setPosition(new Vec2(-5, 8f)); // Set the position of the sixth platform
//        platform6.setFillColor(Color.red); // Set the color of the sixth platform
//
//        Shape platformShape7 = new BoxShape(3, 0.5f); // Shape of the seventh platform
//        StaticBody platform7 = new StaticBody(world, platformShape7); // Create a static body for the seventh platform
//        platform7.setPosition(new Vec2(-7, 12f)); // Set the position of the seventh platform
//        platform7.setFillColor(Color.red); // Set the color of the seventh platform
//
//        // Create a coin
//        Shape coinShape = new BoxShape(0.5f, 0.5f); // Smaller shape for the coin
//        Body coin = new StaticBody(world, coinShape); // Create a static body for the coin
//        coin.setPosition(new Vec2(-7, 14f)); // Set the position of the coin
//        coin.addImage(new BodyImage("data/Coin.gif")); // Add an image to the coin
//
//        // Add a collision listener to detect when the frog touches the coin
//        coin.addCollisionListener(new CollisionListener() {
//            @Override
//            public void collide(CollisionEvent e) {
//                // Check if the frog is colliding with the coin
//                if (e.getOtherBody() == frog) {
//                    // Remove the coin from the world
//                    coin.destroy();
//
//                    // Print "You won" to the terminal
//                    System.out.println("You won!");
//
//                    // Stop the game by stopping the world simulation
//                    world.stop();
//                }
//            }
//        });
//
//        // Create the frog character (with an overlaid image)
//        Shape frogShape = new BoxShape(1, 2); // Shape of the frog
//        frog = new DynamicBody(world, frogShape); // Create a dynamic body for the frog
//        frog.setPosition(new Vec2(0, -13)); // Set the initial position of the frog
//        frog.addImage(new BodyImage("data/Frog.gif", 4)); // Add an image to the frog
//
//        // Prevent rotation by setting high angular damping
//        frog.setAngularVelocity(0);
//        frog.setAngle(0);
//        frog.setAngleDegrees(0);
//
//        // Add a collision listener to check if the frog is on the ground
//        frog.addCollisionListener(new CollisionListener() {
//            @Override
//            public void collide(CollisionEvent e) {
//                // Check if the frog is colliding with the ground or a platform
//                if (e.getOtherBody() == ground || e.getOtherBody() == platform1 || e.getOtherBody() == platform2 ||
//                        e.getOtherBody() == platform3 || e.getOtherBody() == platform6 || e.getOtherBody() == platform4 || e.getOtherBody() == platform5) {
//                    isOnGround = true; // Frog is on the ground
//                    frog.setAngularVelocity(0);
//                    frog.setAngle(0);
//                    frog.setAngleDegrees(0);
//                }
//            }
//        });
//
//        // 3. Create a view to look into the game world
//        UserView view = new UserView(world, 500, 650) {
//            @Override
//            protected void paintBackground(Graphics2D g) {
//                // Set the background color to (200, 237, 255)
//                g.setColor(new Color(200, 237, 255));
//                g.fillRect(0, 0, getWidth(), getHeight()); // Fill the entire view with the color
//            }
//        };
//
//        // 4. Create a Java window (frame) and add the game view to it
//        final JFrame frame = new JFrame("Look Up!");
//        frame.add(view);
//
//        // Enable the frame to quit the application when the x button is pressed
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setLocationByPlatform(true);
//        frame.setResizable(false);
//        frame.pack();
//        frame.setVisible(true);
//
//        // Add key listener to the frame
//        frame.addKeyListener(this);
//
//        // Start the game world simulation!
//        world.start();
//    }
//
//    /** Handle key presses for movement. */
//    @Override
//    public void keyPressed(KeyEvent e) {
//        int keyCode = e.getKeyCode();
//        if (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT) {
//            // Move left
//            frog.setLinearVelocity(new Vec2(-WALK_SPEED, frog.getLinearVelocity().y));
//        } else if (keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT) {
//            // Move right
//            frog.setLinearVelocity(new Vec2(WALK_SPEED, frog.getLinearVelocity().y));
//        } else if ((keyCode == KeyEvent.VK_W || keyCode == KeyEvent.VK_UP) && isOnGround) {
//            // Jump only if the frog is on the ground
//            frog.setLinearVelocity(new Vec2(frog.getLinearVelocity().x, JUMP_SPEED));
//            isOnGround = false; // Frog is no longer on the ground
//        }
//    }
//
//    /** Handle key releases (optional, but useful for smooth movement). */
//    @Override
//    public void keyReleased(KeyEvent e) {
//        int keyCode = e.getKeyCode();
//        if (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT || keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT) {
//            // Stop horizontal movement when the key is released
//            frog.setLinearVelocity(new Vec2(0, frog.getLinearVelocity().y));
//        }
//    }
//
//    /** Unused method from KeyListener interface. */
//    @Override
//    public void keyTyped(KeyEvent e) {
//        // Not used
//    }
//
//    /** Run the game. */
//    public static void main(String[] args) {
//        new Game();
//    }
//}

package game;

import city.cs.engine.SoundClip;
import org.jbox2d.common.Vec2;

import javax.swing.JFrame;
import javax.sound.sampled.*;
import java.awt.*;
import java.io.*;

/**
 * A world with some bodies.
 */
public class Game {
    private JFrame frame;
    private Menu menu;
    private Clip backgroundMusic;
    private Clip explosionSound;

    GameLevel currentLevel;
    GameView view;
    private int currentLevelNumber;
    Frogcontroller controller;


    /** Initialise a new Game. */
    public Game() {
        try {
            SoundClip backgroundMusic = new SoundClip("data/Background.wav");
            backgroundMusic.loop();
        } catch (Exception e) { System.out.println("Music not loaded!"); }
        currentLevelNumber = 1; // Initialize to level 1
        currentLevel = new Level1(this);

        currentLevel = new Level1(this);

        frame = new JFrame("Frog Game");
        frame.setLayout(new BorderLayout());

        // Initialize components
        currentLevel = new Level1(this);
        view = new GameView(currentLevel, 500, 500, this);
        controller = new Frogcontroller(currentLevel.getFrog(), this);
        menu = new Menu(this, frame);  // Pass frame reference if needed

        // Add components in correct order
        frame.add(view, BorderLayout.CENTER);
        frame.add(menu, BorderLayout.NORTH);
        menu.setVisible(false);

        // Set up listeners
        view.addKeyListener(controller);
        view.addMouseListener(new Givefocus(view));
        frame.addKeyListener(controller);

        // Final frame setup
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        currentLevel.start();
    }

    public GameLevel getCurrentLevel() { return currentLevel; }

    public void toggleMenu() {
        boolean showMenu = !menu.isVisible();
        menu.setVisible(showMenu);
        view.setVisible(!showMenu);

        if (showMenu) {
            menu.requestFocusInWindow();
        } else {
            view.requestFocusInWindow();
        }
        frame.revalidate();
        frame.repaint();  // Force UI update
    }
    public void playExplosionSound() {
        if (explosionSound != null) {
            explosionSound.setFramePosition(0); // Rewind to start
            explosionSound.start();
        }
    }

    private void saveGame() {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream("savegame.dat"))) {

            Frog frog = this.getCurrentLevel().getFrog();
            out.writeObject(new GameState(
                    this.getCurrentLevelNum(),
                    frog.getCoinCount(),  // Updated method call
                    frog.getHealth(),
                    frog.getPosition()
            ));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadGame() {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream("savegame.dat"))) {

            GameState state = (GameState) in.readObject();
            this.loadState(state);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void goToNextLevel() {
        currentLevelNumber++;
        currentLevel.stop();

        // Reset frog position and coins for the new level
        Frog frog = currentLevel.getFrog();
        frog.setPosition(new Vec2(0, -11)); // Reset to starting position
        frog.resetCoins();

        // Handle all level transitions
        if (currentLevel instanceof Level1) {
            currentLevel = new Level2(this);
        }
        else if (currentLevel instanceof Level2) {
            currentLevel = new Level3(this);
        }
        else if (currentLevel instanceof Level3) {
            currentLevel = new Level4(this);
        }
        else if (currentLevel instanceof Level4) {
            System.out.println("CONGRATULATIONS! YOU BEAT ALL LEVELS!");
            System.exit(0);
        }

        // Update view and controller
        view.setWorld(currentLevel);
        controller.updateFrog(currentLevel.getFrog());
        currentLevel.start();
    }


    /** Run the game. */
    public static void main(String[] args) {

        new Game();
    }
    public int getCurrentLevelNum() {
        if (currentLevel instanceof Level1) return 1;
        if (currentLevel instanceof Level2) return 2;
        if (currentLevel instanceof Level3) return 3;
        if (currentLevel instanceof Level4) return 4;
        return 1;
    }

    public void loadState(GameState state) {
        currentLevel.stop();

        switch(state.getLevel()) {
            case 1: currentLevel = new Level1(this); break;
            case 2: currentLevel = new Level2(this); break;
            case 3: currentLevel = new Level3(this); break;
            case 4: currentLevel = new Level4(this); break;
        }

        Frog frog = currentLevel.getFrog();
        frog.setPosition(state.getPosition());
        // No setter needed for coins - they'll be collected naturally
        frog.setHealth(state.getHealth());

        view.setWorld(currentLevel);
        controller.updateFrog(frog);
        currentLevel.start();
    }
}
