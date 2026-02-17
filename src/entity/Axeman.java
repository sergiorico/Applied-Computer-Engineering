package entity;

public class Axeman implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;

    public Axeman(String stage, boolean isEnemy) {
        unitStage = stage;
        this.isEnemy = isEnemy;

        switch (unitStage) {
            case "stoneAge" -> health = 90;
            case "medieval" -> health = 130;
            case "future" -> health = 350;
        }
    }

    @Override
    public int getUnitCost() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 70;
            }
            case "medieval" -> {
                return 300;
            }
            case "future" -> {
                return 1000;
            }
        }
        return 0;
    }

    @Override
    public int getUnitDrop() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 15;
            }
            case "medieval" -> {
                return 90;
            }
            case "future" -> {
                return 1200;
            }
        }
        return 0;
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
        switch (unitStage) {
            case "stoneAge" -> {
                return 50;
            }
            case "medieval" -> {
                return 100;
            }
            case "future" -> {
                return 5000;
            }
        }
        return 0;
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
}