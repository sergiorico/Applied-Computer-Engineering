package entity.base;

import java.awt.*;

public class StoneAgeBase implements BaseBase {
    private int health = 500;
    private final int upgradeCost = 100;
    private final int passiveCoinDrop = 10;
    boolean isEnemy;

    public StoneAgeBase(boolean isEnemy) {
        this.isEnemy = isEnemy;
    }

    @Override
    public int getUpgradeCost() {
        return upgradeCost;
    }

    @Override
    public int getPassiveCoinDrop() {
        return passiveCoinDrop;
    }

    @Override
    public void setHealth(int change) {
        health += change;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public String getStage() {
        return "stoneAge";
    }

    @Override
    public boolean isEnemy() {
        return isEnemy;
    }

    @Override
    public boolean isAlive() {
        return health >= 0;
    }

    @Override
    public Image getImage() {
        String imagePath = "/images/stoneBase.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }
}