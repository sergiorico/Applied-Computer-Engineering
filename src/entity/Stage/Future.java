package entity.Stage;

import entity.base.BaseBase;
import entity.base.FutureBase;
import entity.unit.BaseUnit;
import entity.unit.future.*;

import java.util.ArrayList;

public class Future implements BaseStage{

    boolean isEnemy;

    public Future(boolean isEnemy) {
        this.isEnemy = isEnemy;
    }

    @Override
    public boolean isEnemy() {
        return isEnemy;
    }

    @Override
    public String getStageName() {
        return "future";
    }

    @Override
    public String getNextStage() {
        return "";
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
        return new FutureBase(isEnemy);
    }
}
