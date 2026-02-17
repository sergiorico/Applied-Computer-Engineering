import entity.Stage.*;
import entity.base.BaseBase;
import entity.unit.BaseUnit;
import view.Map;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create stages
        BaseStage stoneAge = new StoneAge(false);
        BaseStage medieval = new Medieval(true);
        BaseStage future = new Future(false);

        // Get units from all stages
        List<BaseUnit> units = new ArrayList<>();
        units.addAll(stoneAge.getStageUnits());
        units.addAll(medieval.getStageUnits());
        units.addAll(future.getStageUnits());

        // Create bases from stages
        List<BaseBase> bases = new ArrayList<>();
        bases.add(stoneAge.getBase());
        bases.add(medieval.getBase());
        bases.add(future.getBase());

        // Create the frame and add the Map panel
        JFrame frame = new JFrame("Unit and Base Display");
        Map mapPanel = new Map(units, bases);
        frame.add(mapPanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}