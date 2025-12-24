package game;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Frogcontroller implements KeyListener {

    private static final float WALKING_SPEED = 4;

    private Frog frog;
    private Game game;

    public Frogcontroller(Frog s, Game game){
        frog = s;
        this.game = game;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }


    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("Key pressed: " + e.getKeyCode()); // Debug print
        int code = e.getKeyCode();
        // Add to keyPressed():
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            game.toggleMenu();
        }
        if (code == KeyEvent.VK_LEFT) {
            System.out.println("Moving left"); // Debug print
            frog.startWalking(-WALKING_SPEED);
        } else if (code == KeyEvent.VK_RIGHT) {
            System.out.println("Moving right"); // Debug print
            frog.startWalking(WALKING_SPEED);
        } else if (code == KeyEvent.VK_UP) {
            System.out.println("Jumping"); // Debug print
            frog.jump(10);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            frog.stopWalking();
        } else if (code == KeyEvent.VK_RIGHT) {
            frog.stopWalking();
        }
    }

    public void updateFrog(Frog newFrog){

        frog = newFrog;
    }

}
