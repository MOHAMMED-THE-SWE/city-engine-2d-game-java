package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Menu extends JPanel {
    private Game game;
    private JFrame frame;

    public Menu(Game game, JFrame frame) {
        this.game = game;
        this.frame = frame;
        setupMenu();
    }

    private void setupMenu() {
        setLayout(new GridLayout(3, 1, 10, 10)); // Added spacing between components
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Add padding
        setBackground(new Color(50, 50, 50, 200)); // Semi-transparent dark background

        // Title Label
        JLabel title = new JLabel("GAME MENU", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        add(title);

        // Save Button
        JButton saveButton = createMenuButton("Save Game");
        saveButton.addActionListener(e -> saveGame());
        add(saveButton);

        // Load Button
        JButton loadButton = createMenuButton("Load Game");
        loadButton.addActionListener(e -> loadGame());
        add(loadButton);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 18));
        button.setBackground(new Color(70, 70, 70));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        button.setPreferredSize(new Dimension(200, 50));

        // Hover effects
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(90, 90, 90));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(70, 70, 70));
            }
        });

        return button;
    }

    private void saveGame() {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream("savegame.dat"))) {

            Frog frog = game.getCurrentLevel().getFrog();
            GameState state = new GameState(
                    game.getCurrentLevelNum(),
                    frog.getCoinCount(),
                    frog.getHealth(),
                    frog.getPosition()
            );

            out.writeObject(state);
            JOptionPane.showMessageDialog(frame, "Game saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Failed to save game!", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            game.toggleMenu(); // Close menu after saving
        }
    }

    private void loadGame() {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream("savegame.dat"))) {

            GameState state = (GameState) in.readObject();
            game.loadState(state);
            JOptionPane.showMessageDialog(frame, "Game loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(frame, "No saved game found!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Failed to load game!", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            game.toggleMenu(); // Close menu after loading
        }
    }
}