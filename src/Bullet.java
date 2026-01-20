import java.awt.*;

public class Bullet {
    float x, y;
    float xspeed, yspeed;
    Rectangle hitbox;
    public  Bullet(float x, float y, float angle){

        this.x = x;
        this.y = y;
        this.yspeed = (float) Math.sin(angle);
        this.xspeed = (float) Math.cos(angle);
        hitbox = new Rectangle((int)x, (int)y, Resources.bulletImg.width, Resources.bulletImg.height);
    }

    public void move(){
        this.x += xspeed * 3;
        this.y += yspeed * 3;
    }
    public void draw(){
        Main.sketch.image(Resources.bulletImg, x, y);
        Main.sketch.fill(255);
        Main.sketch.circle(x, y, 20);

    }
    public void update(){
        hitbox.setLocation((int) x - Resources.bulletImg.width/2, (int) y-  Resources.bulletImg.height/2);

    }

}
