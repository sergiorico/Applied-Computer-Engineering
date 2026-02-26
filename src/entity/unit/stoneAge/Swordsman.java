package entity.unit.stoneAge;

import entity.unit.BaseUnit;

import java.awt.*;

public class Swordsman implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;
    int x;
    int y;

    public Swordsman(boolean isEnemy) {
        unitStage = "stoneAge";
        this.isEnemy = isEnemy;

        health = 100;
    }

    @Override
    public int getUnitCost() {
        return 10;
    }

    @Override
    public int getUnitDrop() {
        return 5;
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
        return 20;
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
        return health > 0;
    }

    @Override
    public Image getImage() {
        String imagePath = "/images/stoneSword.png";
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