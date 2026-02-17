package entity;

public interface BaseUnit {

    int getUnitCost();

    int getUnitDrop();

    void setHealth(int change);

    int getHealth();

    int getDamage();

    String getName();

    String getStage();

    int getAttackRange();

    boolean isEnemy();

    default boolean isAlive() {
        return getHealth() >= 0;
    }
}