import java.awt.*;

public class Cannon {
    public int x, y;
    public float angle;
    public float cooldown;
    public float lives;
    Rectangle hitbox;
    public float cooldownMax = 1;
    public float range = 300;
    public Cannon(float x, float y){
        hitbox = new Rectangle((int)x, (int)y, Resources.cannonImg.width, Resources.cannonImg.height);
        lives = Main.sketch.random(1, 4);
        this.x  = (int) (x+25)/50*50;
        this.y = (int) (y+25)/50*50;

    }

    public void update(){
        cooldown += 1;
        rotate();
        if(cooldown > cooldownMax * 60){
            cooldown = 0;
            checkRange();
        }
    }

    public void display(){
        Main.sketch.pushMatrix();
        Main.sketch.translate(x, y);
        Main.sketch.rotate(angle);
        Main.sketch.image(Resources.cannonImg, 0, 0);
        Main.sketch.popMatrix();
        debug();
    }
    public void shoot(){
    Main.bullets.add(new Bullet(x, y, angle));


    }
    public void checkRange(){
        for(int i = 0; i < Main.zombies.size(); i++){
            float a = Main.zombies.get(i).x - x;
            float b = Main.zombies.get(i).y - y;
            double distance = Math.sqrt(a * a + b * b);
            //angle = (float) Math.atan2(b, a);
            if(distance < range){
               shoot();
               break;
            }

        }

    }
    private void debug(){
    if (DebugConfig.hitboxes) {
        Main.sketch.fill(255, 20);
        Main.sketch.circle(x, y, range);
        }

    }

    public void rotate(){
        for(int i = 0; i < Main.zombies.size(); i++) {
            float a = Main.zombies.get(i).x - x;
            float b = Main.zombies.get(i).y - y;
            double distance = Math.sqrt(a * a + b * b);
            angle = (float) Math.atan2(b, a);
        }
    }

    public void lake_chargoggagoggmanchauggagoggchaubunagungamaugg2(){
        lives--;
    }}