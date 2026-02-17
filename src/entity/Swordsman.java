package entity;

public class Swordsman implements BaseUnit{

    String unitStage;
    int health;
    boolean isEnemy;


    public Swordsman(String stage, boolean isEnemy) {
        unitStage = stage;
        this.isEnemy = isEnemy;

        switch (unitStage) {
            case "stoneAge" -> {
                health = 100;
            }
            case "medieval" -> {
                health = 150;
            }
            case "future" -> {
                health = 400;
            }
        }
    }

    @Override
    public int getUnitCost() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 10;
            }
            case "medieval" -> {
                return 200;
            }
            case "future" -> {
                return 500;
            }
        }
        return 0;
    }

    @Override
    public int getUnitDrop() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 5;
            }
            case "medieval" -> {
                return 100;
            }
            case "future" -> {
                return 250;
            }
        }
        return 0;
    }

    @Override
    public void setHealth(int change) {

    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getDamage() {
        switch (unitStage) {
            case "stoneAge" -> {
                return 20;
            }
            case "medieval" -> {
                return 80;
            }
            case "future" -> {
                return 3000;
            }
        }
        return 0;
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
}
