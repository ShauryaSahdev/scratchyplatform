import java.util.ArrayList;
import java.util.List;

public class Level {
    List<Platform> platforms = new ArrayList<>();

    public Level() {}

    public void addPlatform(int x, int y, int width, int height) {
        platforms.add(new Platform(x, y, width, height));
    }

    public List<Platform> getPlatforms() {
        return platforms;
    }
}