import processing.core.PImage;

import java.awt.*;

public class TheItemThatGetsDropped extends GameObject {
    Rectangle hitbox;

    public TheItemThatGetsDropped(int xPos, int yPos, PImage img, int objectType) {
        super(xPos, yPos, img);
        hitbox = new Rectangle((int) x, (int) y, img.width, img.height);
        switch (objectType) {
            case 0:
                itemType = ItemType.sunsword;
                break;
            case 1:
                itemType = ItemType.vanillasword;
                break;
            case 2:
                itemType = ItemType.rosewand;
                break;
            case 3:
                itemType = ItemType.knightsfav;
                break;
            case 4:
                itemType = ItemType.goldkey;
                break;
            case 5:
                itemType = ItemType.silverkey;
                break;
            case 6:
                itemType = ItemType.kingskey;
                break;
            case 7:
                itemType = ItemType.roundefyer;
                break;
            case 8:
                itemType = ItemType.spider;
                break;
            case 9:
                itemType = ItemType.bred;
                break;
            case 10:
                itemType = ItemType.meat;
                break;
            case 11:
                itemType = ItemType.papier;
                break;
        }
    }
    public enum ItemType{
        sunsword,
        vanillasword,
        rosewand,
        knightsfav,
        goldkey,
        silverkey,
        kingskey,
        roundefyer,
        spider,
        bred,
        meat,
        papier
    }
    ItemType itemType;
}