package game;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Givefocus implements MouseListener {

    private GameView view;

    public Givefocus(GameView v){
        this.view = v;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        view.requestFocusInWindow(); // Changed from requestFocus()
        System.out.println("Focus requested!"); // Debug print
    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
