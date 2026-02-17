package entity;

public class Spearman implements BaseUnit {

    String unitStage;
    int health;
    boolean isEnemy;

    public Spearman(String stage, boolean isEnemy) {
        unitStage = stage;
        this.isEnemy = isEnemy;

        switch (unitStage) {
            case "stoneAge" -> health = 80;
            case "medieval" -> health = 120;
            case "future" -> health = 300;

        }
    }

    @Override
    public int getUnitCost() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 15;
            }
            case "medieval" -> {
                return 150;
            }
            case "future" -> {
                return 400;
            }
        }
        return 0;
    }

    @Override
    public int getUnitDrop() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 10;
            }
            case "medieval" -> {
                return 75;
            }
            case "future" -> {
                return 200;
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
                return 15;
            }
            case "medieval" -> {
                return 60;
            }
            case "futre" -> {
                return 2500;
            }
        }
        return 0;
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
}