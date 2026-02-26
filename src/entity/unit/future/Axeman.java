package entity.unit.future;

import entity.unit.BaseUnit;

import java.awt.*;

public class Axeman implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;
    int x;
    int y;

    public Axeman(boolean isEnemy) {
        unitStage = "future";
        this.isEnemy = isEnemy;

        health = 350;

    }

    @Override
    public int getUnitCost() {
        return 1000;
    }

    @Override
    public int getUnitDrop() {
        return 1200;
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
        return 5000;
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
        return BaseUnit.super.isAlive();
    }

    @Override
    public Image getImage() {
        String imagePath = "/images/futureAxe.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }

    @Override
    public int getWidth() {
        return 20;
    }

    @Override
    public int getHeight() {
        return 40;
    }

    @Override
    public int setX(int x) {
        return this.x = x;
    }

    @Override
    public int setY(int y) {
        return this.y = y;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }
}