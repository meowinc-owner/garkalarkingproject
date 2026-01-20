import java.awt.*;
import processing.core.PImage;
public class Zombie {
    public float x, y;
    public float speed;
    public float randanimspeed;
    public float lives;
    public float count;
    public float timer;
    Rectangle hitbox;
    PImage [] pictures = new PImage[4];

    public Zombie(float x, float y){
        this.x = x;
        this.y = y;
        speed = Main.sketch.random(1, 5);
        randanimspeed = Main.sketch.random(10, 25);
        lives = Main.sketch.random(1, 4);
        hitbox = new Rectangle((int)x, (int)y, Resources.zombieImg.width, Resources.zombieImg.height);
        int w = Resources.zombiesSpriteSheet.width/4;
        int h = Resources.zombiesSpriteSheet.height;
        pictures[0] = Resources.zombiesSpriteSheet.get(0, 0, w, h);
        pictures[1] = Resources.zombiesSpriteSheet.get(0 + w, 0, w, h);
        pictures[2] = Resources.zombiesSpriteSheet.get(0 + w * 2, 0, w, h);
        pictures[3] = Resources.zombiesSpriteSheet.get(0 + w * 3, 0, w, h);
    }

    public void display() {
        Main.sketch.image(pictures[(int) count], x, y);

        debug();
    }
    public void update(){


        timer++;
        if(timer >= randanimspeed){
            timer = 0;
            count++;
        }
        if(count >= 4){
            count = 0;
        }


        x -= speed;
        hitbox.setLocation((int) x - Resources.zombieImg.width/2, (int) y-  Resources.zombieImg.height/2);
    }

    private void debug(){
        Main.sketch.fill(255, 10);
        Main.sketch.rect(x - Resources.zombieImg.width/2, y - Resources.zombieImg.height/2, Resources.zombieImg.width, Resources.zombieImg.height);
    }

    public void yeetusdeletus(){
        // add item drop shii later
    }

    public void lake_chargoggagoggmanchauggagoggchaubunagungamaugg(){
        lives--;
        if(lives == 0){
            yeetusdeletus();
        }
    }


}
