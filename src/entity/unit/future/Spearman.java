package entity.unit.future;

import entity.unit.BaseUnit;

import java.awt.*;

public class Spearman implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;
    int x;
    int y;

    public Spearman(boolean isEnemy) {
        unitStage = "future";
        this.isEnemy = isEnemy;

        health = 300;
    }

    @Override
    public int getUnitCost() {
        return 400;
    }

    @Override
    public int getUnitDrop() {
        return 200;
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
        return 2500;
    }

    @Override
    public String getName() {
        return getStage() + " Spearman";
    }

    @Override
    public String getStage() {
        return unitStage;
    }

    @Override
    public int getAttackRange() {
        return 100;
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
        String imagePath = "/images/futureSpear.png";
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