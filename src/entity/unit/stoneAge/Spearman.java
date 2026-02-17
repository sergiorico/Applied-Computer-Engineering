package entity.unit.stoneAge;

import entity.unit.BaseUnit;

import java.awt.*;

public class Spearman implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;

    public Spearman(boolean isEnemy) {
        unitStage = "stoneAge";
        this.isEnemy = isEnemy;

        health = 80;
    }

    @Override
    public int getUnitCost() {
        return 15;
    }

    @Override
    public int getUnitDrop() {
        return 10;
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
        return 15;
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
        return health > 0;
    }

    @Override
    public Image getImage() {
        String imagePath = "/images/stoneSpear.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }
}