import entity.Stage.StoneAge;
import entity.base.BaseBase;
import entity.unit.BaseUnit;
import view.Map;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            // Player units
            StoneAge playerStage = new StoneAge(false);
            List<BaseUnit> playerUnits = playerStage.getStageUnits(); // store once

            // Enemy units
            StoneAge enemyStage = new StoneAge(true);
            List<BaseUnit> enemyUnits = enemyStage.getStageUnits();   // store once

            // Combined list for collision + rendering
            List<BaseUnit> units = new ArrayList<>();
            units.addAll(playerUnits);
            units.addAll(enemyUnits);

            // Bases
            List<BaseBase> bases = new ArrayList<>();
            bases.add(playerStage.getBase());
            bases.add(enemyStage.getBase());

            // Create map and frame
            Map mapPanel = new Map(units, bases);

            JFrame frame = new JFrame("Age of War");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setUndecorated(true);
            frame.add(mapPanel);
            frame.setVisible(true);
            frame.setFocusable(true);
            frame.addKeyListener(new java.awt.event.KeyAdapter() {
                public void keyPressed(java.awt.event.KeyEvent e) {
                    if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE)
                        System.exit(0);
                }
            });

            // Positions set AFTER setVisible so frame has real dimensions
            int screenWidth = frame.getWidth();
            int spacing = 30;

            for (int i = 0; i < playerUnits.size(); i++) {
                playerUnits.get(i).setX(50 + i * spacing);
            }

            for (int i = 0; i < enemyUnits.size(); i++) {
                enemyUnits.get(i).setX(screenWidth - 50 - i * spacing);
            }

            Timer timer = new Timer(16, e -> mapPanel.updateUnits());
            timer.start();
        });
    }
}