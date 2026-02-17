package entity.unit.medieval;

import entity.unit.BaseUnit;

import java.awt.*;

public class Axeman implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;

    public Axeman(boolean isEnemy) {
        unitStage = "medieval";
        this.isEnemy = isEnemy;

        health = 130;
    }

    @Override
    public int getUnitCost() {
        return 300;
    }

    @Override
    public int getUnitDrop() {
        return 90;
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
    public int getDamage() {
        return 100;
    }

    @Override
    public String getName() {
        return getStage() + " Axeman";
    }

    @Override
    public String getStage() {
        return unitStage;
    }

    @Override
    public int getAttackRange() {
        return 10;
    }

    @Override
    public boolean isEnemy() {
        return isEnemy;
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public Image getImage() {
        String imagePath = "/images/medievalAxe.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }
}