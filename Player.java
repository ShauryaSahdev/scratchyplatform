// Player.java
import java.awt.Rectangle;

public class Player {
    int x, y, width = 50, height = 80;
    float velocityX = 0, velocityY = 0;
    float moveSpeed = 5, jumpStrength = 15, gravity = 0.8f;

    public enum PlayerState { STANDING, RUNNING, JUMPING, CROUCHING }
    public PlayerState state = PlayerState.STANDING;

    public Player(int startX, int startY) {
        x = startX;
        y = startY;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void update(boolean left, boolean right, boolean up, boolean down) {
        velocityX = 0;
        if(left)  velocityX = -moveSpeed;
        if(right) velocityX = moveSpeed;
        if(up && state != PlayerState.JUMPING) velocityY = -jumpStrength;

        state = down ? PlayerState.CROUCHING : (velocityX != 0 ? PlayerState.RUNNING : PlayerState.STANDING);

        x += velocityX;
        y += velocityY;
        velocityY += gravity;
    }

    public void checkCollisions(Level level) {
        for(Platform p : level.getPlatforms()) {
            if(p.intersects(this)) {
                // Simple collision from top
                if(velocityY > 0) {
                    y = p.y - height;
                    velocityY = 0;
                    if(state == PlayerState.JUMPING) state = PlayerState.STANDING;
                }
            }
        }
    }
}