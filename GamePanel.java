// GamePanel.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import java.util.Set;

public class GamePanel extends JPanel implements KeyListener, ActionListener {
    Player player;
    Level level;
    Timer timer;
    Set<Integer> keysPressed = new HashSet<>();

    public GamePanel() {
        player = new Player(100, 300);
        level = new Level();
        // Sample platforms
        level.addPlatform(0, 400, 800, 50);
        level.addPlatform(200, 300, 100, 10);

        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(16, this); // ~60 FPS
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, getWidth(), getHeight()); // Background

        g.setColor(Color.GRAY);
        for (Platform p : level.getPlatforms()) {
            g.fillRect(p.x, p.y, p.width, p.height);
        }

        g.setColor(Color.RED);
        g.fillRect(player.x, player.y, player.width, player.height);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        player.update(keysPressed.contains(KeyEvent.VK_A),
                      keysPressed.contains(KeyEvent.VK_D),
                      keysPressed.contains(KeyEvent.VK_W),
                      keysPressed.contains(KeyEvent.VK_S));
        player.checkCollisions(level);
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) { keysPressed.add(e.getKeyCode()); }

    @Override
    public void keyReleased(KeyEvent e) { keysPressed.remove(e.getKeyCode()); }

    @Override
    public void keyTyped(KeyEvent e) {}
}