package entity.unit;

import java.awt.Image;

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

    Image getImage();

    int getWidth();
    int getHeight();

    int setX(int x);
    int setY(int y);

    int getX();
    int getY();
}