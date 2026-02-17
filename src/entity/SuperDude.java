package entity;

public class SuperDude implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;

    public SuperDude(String stage, boolean isEnemy) {
        unitStage = stage;
        this.isEnemy = isEnemy;

        switch (unitStage) {
            case "stoneAge" -> health = 500;
            case "medieval" -> health = 1000;
            case "future" -> health = 5000;
        }
    }

    @Override
    public int getUnitCost() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 500;
            }
            case "medieval" -> {
                return 2000;
            }
            case "future" -> {
                return 10000;
            }
        }
        return 0;
    }

    @Override
    public int getUnitDrop() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 150;
            }
            case "medieval" -> {
                return 300;
            }
            case "future" -> {
                return 2000;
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
                return 200;
            }
            case "medieval" -> {
                return 1000;
            }
            case "future" -> {
                return 10000;
            }
        }
        return 0;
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
}