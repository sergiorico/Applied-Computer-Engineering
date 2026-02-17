package entity.base;

import java.awt.Image;

public interface BaseBase {

    int getUpgradeCost();

    int getPassiveCoinDrop();

    void setHealth(int change);

    int getHealth();

    String getStage();

     boolean isEnemy();

     boolean isAlive();

     Image getImage();


}
