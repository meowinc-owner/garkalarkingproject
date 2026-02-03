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
    TheItemThatGetsDropped [] itemDrops = new TheItemThatGetsDropped[12];

    public Zombie(float x, float y){
        secureRandomNumberGenerator generator = secureRandomNumberGenerator.getInstance();
        int gennum = generator.generateSecureNumber();
        System.out.println("yes " + gennum);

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





































        itemDrops[0] = new TheItemThatGetsDropped((int) x, (int) y, Resources.one, 0);
        itemDrops[1] = new TheItemThatGetsDropped((int) x, (int) y, Resources.two,1);
        itemDrops[2] = new TheItemThatGetsDropped((int) x, (int) y, Resources.bread,9);
        itemDrops[3] = new TheItemThatGetsDropped((int) x, (int) y, Resources.four,3);
        itemDrops[4] = new TheItemThatGetsDropped((int) x, (int) y, Resources.five,4);
        itemDrops[5] = new TheItemThatGetsDropped((int) x, (int) y, Resources.six,5);
        itemDrops[6] = new TheItemThatGetsDropped((int) x, (int) y, Resources.sevennnnnnnnnnnnnnnnnnnnnnnnnnnnnn,6);
        itemDrops[7] = new TheItemThatGetsDropped((int) x, (int) y, Resources.infinity,7);
        itemDrops[8] = new TheItemThatGetsDropped((int) x, (int) y, Resources.nein,8);
        itemDrops[9] = new TheItemThatGetsDropped((int) x, (int) y, Resources.wohoowegraduatedfirstgrade,2);
        itemDrops[10] = new TheItemThatGetsDropped((int) x, (int) y, Resources.eleven,10);
        itemDrops[11] = new TheItemThatGetsDropped((int) x, (int) y, Resources.shesaidshewas12,11);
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

        secureRandomNumberGenerator generator = secureRandomNumberGenerator.getInstance();

        int gennum = generator.generateSecureNumber();

        itemDrops[gennum].x = x;
        itemDrops[gennum].y = y;
        itemDrops[gennum].hitbox.x = (int) x;
        itemDrops[gennum].hitbox.y = (int) y;

        Main.yes.add(itemDrops[gennum]);
    }

    public void lake_chargoggagoggmanchauggagoggchaubunagungamaugg(){
        lives--;
        if(lives <= 0){
            yeetusdeletus();
        }
    }


}
