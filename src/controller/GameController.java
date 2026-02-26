package controller;

import entity.unit.BaseUnit;
import java.util.List;

public class GameController {
    private final MovementController movementController;

    public GameController() {
        this.movementController = new MovementController();
    }

    public void moveUnits(List<BaseUnit> units, int mapWidth) {
        units.forEach(unit -> movementController.move(unit, units));
    }
}