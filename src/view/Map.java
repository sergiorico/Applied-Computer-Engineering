package view;

import entity.base.BaseBase;
import entity.unit.BaseUnit;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class Map extends JPanel {

    private final List<BaseUnit> units;
    private final List<BaseBase> bases;

    public Map(List<BaseUnit> units, List<BaseBase> bases) {
        this.units = units;
        this.bases = bases;
        setPreferredSize(new Dimension(800, 600)); // Set the preferred size of the panel
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int xLeft = 10; // Initial x position for the left side
        int xRight = getWidth() - 210; // Initial x position for the right side (200 width + 10 spacing)
        int y = 10; // Initial y position
        int spacing = 10; // Space between images

        // Group units and bases by their stages
        List<String> stages = List.of("stoneAge", "medieval", "future");
        for (String stage : stages) {
            // Draw the stage label
            g.drawString(stage + ":", xLeft, y);
            g.drawString(stage + ":", xRight, y);
            y += 20; // Move down for the images

            // Filter bases by the current stage
            List<BaseBase> stageBases = bases.stream()
                    .filter(base -> base.getStage().equals(stage))
                    .collect(Collectors.toList());

            // Draw each base's image on both sides
            for (BaseBase base : stageBases) {
                Image img = base.getImage();
                if (img != null) {
                    int width = 200;
                    int height = 200;

                    // Draw on the left side (normal orientation)
                    g.drawImage(img, xLeft, y, width, height, this);

                    // Draw on the right side (flipped orientation for enemy)
                    g.drawImage(img, xRight + width, y, -width, height, this);
                }
            }

            y += 220; // Move down for units

            // Filter units by the current stage
            List<BaseUnit> stageUnits = units.stream()
                    .filter(unit -> unit.getStage().equals(stage))
                    .collect(Collectors.toList());

            // Draw each unit's image on both sides
            for (BaseUnit unit : stageUnits) {
                Image img = unit.getImage();
                if (img != null) {
                    int width = 20;
                    int height = 40;

                    // Check if the unit is a SuperDude
                    if (unit instanceof entity.unit.stoneAge.SuperDude ||
                            unit instanceof entity.unit.medieval.SuperDude ||
                            unit instanceof entity.unit.future.SuperDude) {
                        height = 80; // SuperDude is taller
                    }

                    // Draw on the left side (normal orientation)
                    g.drawImage(img, xLeft, y, width, height, this);

                    // Draw on the right side (flipped orientation for enemy)
                    g.drawImage(img, xRight + width, y, -width, height, this);

                    xLeft += width + spacing; // Move to the right for the next image on the left
                    xRight -= (width + spacing); // Move to the left for the next image on the right
                }
            }

            // Reset x positions and move down for the next stage
            xLeft = 10;
            xRight = getWidth() - 210;
            y += 90; // Adjust for the tallest unit (SuperDude)
        }
    }
}