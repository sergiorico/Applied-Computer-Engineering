package entity.unit.future;

import entity.unit.BaseUnit;

import java.awt.*;

public class SuperDude implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;

    public SuperDude(boolean isEnemy) {
        unitStage = "future";
        this.isEnemy = isEnemy;
        health = 5000;
    }

    @Override
    public int getUnitCost() {
        return 10000;
    }

    @Override
    public int getUnitDrop() {
        return 2000;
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
        return 10000;
    }

    @Override
    public String getName() {
        return getStage() + " SuperDude";
    }

    @Override
    public String getStage() {
        return unitStage;
    }

    @Override
    public int getAttackRange() {
        return 500;
    }

    @Override
    public boolean isEnemy() {
        return isEnemy;
    }

    @Override
    public boolean isAlive() {
        return BaseUnit.super.isAlive();
    }

    @Override
    public Image getImage() {
        String imagePath = "/images/futureDude.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }
}