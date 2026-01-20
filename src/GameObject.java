import processing.core.PImage;

import java.awt.*;

public class GameObject {
    public float x;
    public float y;
    Rectangle hitbox;
    public PImage img;

    public GameObject(int xPos, int yPos, PImage img) {
        this.x = xPos;
        this.y = yPos;
        this.img = img;
        hitbox = new Rectangle((int)x, (int)y, Resources.zombieImg.width, Resources.zombieImg.height);
    }
    public void display() {
        Main.sketch.image(img, x, y);
    }
}
