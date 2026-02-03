import java.awt.*;

public class chest extends GameObject {
    Rectangle hitbox;
    public chest(int x, int y) {
        super(x, y, Resources.chestImg);
        hitbox = new Rectangle((int) x, (int) y, Resources.chestImg.width, Resources.chestImg.height);
    }
}