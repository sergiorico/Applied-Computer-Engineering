package entity.Stage;

import entity.base.BaseBase;
import entity.unit.BaseUnit;

import java.util.ArrayList;

public interface BaseStage {

    boolean isEnemy();

    String getStageName();

    String getNextStage();

    ArrayList<BaseUnit> getStageUnits();

    BaseBase getBase();

}
