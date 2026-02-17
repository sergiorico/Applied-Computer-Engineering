package entity.unit.medieval;

import entity.unit.BaseUnit;

import java.awt.*;

public class SuperDude implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;

    public SuperDude(boolean isEnemy) {
        unitStage = "medieval";
        this.isEnemy = isEnemy;

        health = 1000;
    }

    @Override
    public int getUnitCost() {
        return 2000;
    }

    @Override
    public int getUnitDrop() {
        return 300;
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
        return 1000;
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
        return health > 0;
    }

    @Override
    public Image getImage() {
        String imagePath = "/images/medievalDude.png";
        return Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
    }
}