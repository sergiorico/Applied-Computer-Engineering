package entity.Stage;

import entity.base.BaseBase;
import entity.base.MedievalBase;
import entity.unit.BaseUnit;
import entity.unit.medieval.*;

import java.util.ArrayList;

public class Medieval implements BaseStage {

    boolean isEnemy;

    public Medieval(boolean isEnemy) {
        this.isEnemy = isEnemy;
    }

    @Override
    public boolean isEnemy() {
        return isEnemy;
    }

    @Override
    public String getStageName() {
        return "medieval";
    }

    @Override
    public String getNextStage() {
        return "future";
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
        return new MedievalBase(isEnemy);
    }
}
