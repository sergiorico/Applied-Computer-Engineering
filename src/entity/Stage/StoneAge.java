package entity.Stage;

import entity.base.BaseBase;
import entity.base.StoneAgeBase;
import entity.unit.BaseUnit;
import entity.unit.stoneAge.*;

import java.util.ArrayList;

public class StoneAge implements BaseStage {

    boolean isEnemy;

    public StoneAge(boolean isEnemy) {
        this.isEnemy = isEnemy;
    }


    @Override
    public boolean isEnemy() {
        return isEnemy;
    }

    @Override
    public String getStageName() {
        return "stoneAge";
    }

    @Override
    public String getNextStage() {
        return "medieval";
    }

    @Override
    public ArrayList<BaseUnit> getStageUnits() {
        ArrayList<BaseUnit> units = new ArrayList<>();
        units.add(new Swordsman(isEnemy));
        units.add(new Spearman(isEnemy));
        units.add(new Axeman(isEnemy));
        units.add(new SuperDude(isEnemy));

        return units;
    }

    @Override
    public BaseBase getBase() {
        return new StoneAgeBase(isEnemy);
    }
}
