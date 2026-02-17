package entity.base;

import java.awt.*;

public class FutureBase implements BaseBase {
    private int health = 2000;
    private final int upgradeCost = 1000;
    private final int passiveCoinDrop = 200;
    boolean isEnemy;

    public FutureBase(boolean isEnemy) {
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
        return "future";
    }

    @Override
    public boolean isEnemy() {
        return isEnemy;
    }

    @Override
    public boolean isAlive() {
        return health >=0;
    }

    @Override
    public Image getImage() {
        String imagePath = "/images/futureBase.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }
}