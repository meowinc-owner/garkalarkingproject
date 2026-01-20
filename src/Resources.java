import processing.core.*;
public class Resources {
    public static PImage backgroundImg;
    public static PImage zombieImg;
    public static PImage zombiesSpriteSheet;
    public static PImage bulletImg;
    public static PImage cannonImg;
    public static PImage yesthatwasalliheard;

    public static PImage one;
    public static PImage two;
    public static PImage bread;
    public static PImage four;
    public static PImage five;
    public static PImage six;
    public static PImage sevennnnnnnnnnnnnnnnnnnnnnnnnnnnnn;
    public static PImage infinity;
    public static PImage nein;
    public static PImage wohoowegraduatedfirstgrade;
    public static PImage eleven;
    public static PImage shesaidshewas12;


    public static void Init(){
        backgroundImg = Main.sketch.loadImage("./assets/Grassybackground.png");
        zombieImg = Main.sketch.loadImage("./assets/Zombie.png");
        bulletImg = Main.sketch.loadImage("./assets/Bullet.png");
        cannonImg = Main.sketch.loadImage("./assets/Cannon.png");
        zombiesSpriteSheet = Main.sketch.loadImage("./assets/Zombies.png");
        yesthatwasalliheard = Main.sketch.loadImage("./assets/itemiconpack32.png");

        one = yesthatwasalliheard.get(0, 0, 32, 32);
        two = yesthatwasalliheard.get(32, 0, 32, 32);
        bread = yesthatwasalliheard.get(64, 0, 32, 32);
        four = yesthatwasalliheard.get(96, 0, 32, 32);
        five = yesthatwasalliheard.get(0, 32, 32, 32);
        six = yesthatwasalliheard.get(32, 32, 32, 32);
        sevennnnnnnnnnnnnnnnnnnnnnnnnnnnnn = yesthatwasalliheard.get(64, 32, 32, 32);
        infinity = yesthatwasalliheard.get(96, 32, 32, 32);
        nein = yesthatwasalliheard.get(0, 64, 32, 32);
        wohoowegraduatedfirstgrade = yesthatwasalliheard.get(32, 64, 32, 32);
        eleven = yesthatwasalliheard.get(64, 64, 32, 32);
        shesaidshewas12 = yesthatwasalliheard.get(96, 64, 32, 32);
    }
}
