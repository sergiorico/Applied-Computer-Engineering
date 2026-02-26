package view;

import controller.GameController;
import entity.unit.BaseUnit;
import entity.base.BaseBase;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Map extends JPanel {

    private final List<BaseUnit> units;
    private final List<BaseBase> bases;
    private final GameController normalController;

    private static final int GROUND_HEIGHT = 50;

    public Map(List<BaseUnit> units, List<BaseBase> bases) {
        this.units = units;
        this.bases = bases;
        this.normalController = new GameController();
        setBackground(Color.CYAN);
    }

    public void updateUnits() {
        int panelHeight = getHeight();
        for (BaseUnit unit : units) {
            unit.setY(panelHeight - unit.getHeight() - GROUND_HEIGHT);
        }
        normalController.moveUnits(units, getWidth());
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int panelWidth  = getWidth();
        int panelHeight = getHeight();

        g.setColor(Color.GREEN);
        g.fillRect(0, panelHeight - GROUND_HEIGHT, panelWidth, GROUND_HEIGHT);

        int baseWidth  = 200;
        int baseHeight = 200;
        int baseY = panelHeight - baseHeight - GROUND_HEIGHT;

        for (int i = 0; i < bases.size(); i++) {
            Image img = bases.get(i).getImage();
            if (img == null) continue;
            if (i == 0) {
                // player base
                g.drawImage(img, 10, baseY, baseWidth, baseHeight, this);
            } else {
                // enemy base
                g.drawImage(img, panelWidth - 10, baseY, -baseWidth, baseHeight, this);
            }
        }

        for (BaseUnit unit : units) {
            Image img = unit.getImage();
            if (img == null) continue;

            int x = unit.getX();
            int y = unit.getY();
            int w = unit.getWidth();
            int h = unit.getHeight();

            if (unit.isEnemy()) {
                g.drawImage(img, x + w, y, -w, h, this);
            } else {
                g.drawImage(img, x, y, w, h, this);
            }
        }
    }
}