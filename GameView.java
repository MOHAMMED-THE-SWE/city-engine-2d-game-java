package game;

import city.cs.engine.UserView;
import city.cs.engine.World;

import javax.swing.*;
import java.awt.*;

public class GameView extends UserView {
    private Game game;


    private static final Image background = new ImageIcon("data/university.gif").getImage();

    public GameView(GameLevel w, int width, int height, Game game) {
        super(w, width, height);
        this.game = game;
    }


    @Override
    protected void paintBackground(Graphics2D g) {


        g.setColor(new Color(200, 237, 255));
        g.fillRect(0, 0, getWidth(), getHeight());
    }
    @Override
    protected void paintForeground(Graphics2D g) {
        Frog frog = ((GameLevel)this.getWorld()).getFrog();

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Level: " + game.getCurrentLevelNum(), 20, 30);

        // Draw health
        g.drawString("Health: " + frog.getHealth(), 20, 60);
    }




}
