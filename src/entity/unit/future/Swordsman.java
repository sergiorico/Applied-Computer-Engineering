package entity.unit.future;

import entity.unit.BaseUnit;

import java.awt.*;

public class Swordsman implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;

    public Swordsman(boolean isEnemy) {
        unitStage = "future";
        this.isEnemy = isEnemy;
        health = 400;
    }

    @Override
    public int getUnitCost() {
        return 500;
    }

    @Override
    public int getUnitDrop() {
        return 250;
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
        return 3000;
    }

    @Override
    public String getName() {
        return getStage() + " Swordsman";
    }

    @Override
    public String getStage() {
        return unitStage;
    }

    @Override
    public int getAttackRange() {
        return 50;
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
        String imagePath = "/images/futureSword.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }
}