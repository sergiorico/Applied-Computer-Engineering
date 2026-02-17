package entity.base;

import java.awt.*;

public class MedievalBase implements BaseBase {
    private int health = 1000;
    private final int upgradeCost = 300;
    private final int passiveCoinDrop = 50;
    boolean isEnemy;

    public MedievalBase(boolean isEnemy) {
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
        return "medieval";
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
        String imagePath = "/images/medievalBase.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }
}