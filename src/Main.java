import processing.core.PApplet;

import java.awt.*;
import java.util.ArrayList;

public class Main extends PApplet {
    public static Main sketch;
    Cannon cannon;
    ArrayList<Cannon> cannons = new ArrayList<>();
    static int goldkey;
    static int silverkey;
    static int kingskey;
    public static ArrayList<Zombie> zombies= new ArrayList<>();
    public static ArrayList<Bullet> bullets= new ArrayList<>();
    public static ArrayList<TheItemThatGetsDropped> yes= new ArrayList<>();

    public static void main(String[] args) {


        System.out.println("Starting Main Sketch");
        String[] appletArgs = new String[]{"Main"};
        sketch = new Main();
        PApplet.runSketch(appletArgs, Main.sketch);
    }

    @Override
    public void settings()
    {
        size(1000,  600);
    }
    @Override
    public void setup()
    {
        imageMode(CENTER);
        shapeMode(CENTER);
        Resources.Init();
        cannon = new Cannon(100, 100);
        for(int i = 0; i < 5; i++){
        zombies.add(new Zombie( width + random(1, 3) * 100, random(-100, 100) + height/2));
        }
    }

    @Override
    public void draw() {
        image(Resources.backgroundImg, width/2, height/2);
        cannon.display();
        for(int i = 0; i < cannons.size(); i++){
            cannons.get(i).display();
            cannons.get(i).update();
        }
        for(int i = 0; i < zombies.size(); i++){
            zombies.get(i).display();
            zombies.get(i).update();
        }

        for(int i = 0; i < bullets.size(); i++){
            bullets.get(i).move();
            bullets.get(i).draw();
            bullets.get(i).update();
        }
        for(int i = zombies.size() - 1; i > -1; i--){
             for(int j = bullets.size() - 1; j > -1 ; j--){
               if(collision(zombies.get(i).hitbox ,bullets.get(j).hitbox) == true){
                   bullets.remove(j);
                   zombies.get(i).lake_chargoggagoggmanchauggagoggchaubunagungamaugg();
                   if(zombies.get(i).lives <= 0){
                       zombies.remove(i);
                   }
                   break;
               }
            }
        }
        for(int j = cannons.size() - 1; j > -1; j--){
            for(int i = zombies.size() - 1; i > -1 ; i--){
                if(collision(zombies.get(i).hitbox ,cannons.get(j).hitbox) == true){
                    cannons.get(i).lake_chargoggagoggmanchauggagoggchaubunagungamaugg2();
                    if(cannons.get(i).lives <= 0){
                        cannons.remove(i);
                    }
                    break;
                }
            }
        }
        System.out.println(yes.size());

        for(int i = yes.size()-1; i>-1; i--){
            yes.get(i).display();
            if(yes.get(i).hitbox.contains(mouseX, mouseY)){
                switch (yes.get(i).itemType) {
                    case sunsword:
                        yes.remove(i);
                        break;
                    case vanillasword:
                        yes.remove(i);
                        break;
                    case rosewand:
                        yes.remove(i);
                        break;
                    case knightsfav:
                        yes.remove(i);
                        break;
                    case goldkey:
                        goldkey++;
                        yes.remove(i);
                        break;
                    case silverkey:
                        silverkey++;
                        yes.remove(i);
                        break;
                    case kingskey:
                        kingskey++;
                        yes.remove(i);
                        break;
                    case roundefyer:
                        yes.remove(i);
                        break;
                    case spider:
                        yes.remove(i);
                        break;
                    case bred:
                        yes.remove(i);
                        break;
                    case meat:
                        yes.remove(i);
                        break;
                    case papier:
                        yes.remove(i);
                        break;
                }
            }
        }
    }

    public void mousePressed()
    {
        if(mouseButton == LEFT && mouseY < 300 || mouseY > 400){
            cannons.add(new Cannon(mouseX, mouseY));
        }
    }

    public boolean collision(Rectangle hitbox1, Rectangle hitbox2){

        return  hitbox1.contains(hitbox2);
    }

}