public class Platform {
    int x, y, width, height;

    public Platform(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Simple collision detection
    public boolean intersects(Player player) {
        return player.x + player.width > x && player.x < x + width &&
               player.y + player.height > y && player.y < y + height;
    }
}