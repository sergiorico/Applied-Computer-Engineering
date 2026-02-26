package controller;

import entity.unit.BaseUnit;
import java.util.List;

public class MovementController {

    private static final int UNIT_WIDTH = 20;

    public void move(BaseUnit unit, List<BaseUnit> allUnits) {

        if (!unit.isAlive()) return;

        int direction = unit.isEnemy() ? -1 : 1;
        int nextX = unit.getX() + direction;

        // find nearest collision
        BaseUnit nearest = null;
        int minDist = Integer.MAX_VALUE;

        for (BaseUnit other : allUnits) {
            if (unit == other) continue;
            if (!other.isAlive()) continue;

            boolean isAhead = false;
            if (direction == 1 && other.getX() > unit.getX()) {
                isAhead = true;
            } else if (direction == -1 && other.getX() < unit.getX()) {
                isAhead = true;
            }

            if (isAhead) {
                int dist = Math.abs(other.getX() - unit.getX());
                if (dist < minDist) {
                    minDist = dist;
                    nearest = other;
                }
            }
        }

        // check nearest collision
        if (nearest != null && isColliding(nextX, nearest.getX())) {
            return;
        }

        unit.setX(nextX);
    }

    private boolean isColliding(int nextX, int otherX) {
        return nextX <= otherX + UNIT_WIDTH && nextX + UNIT_WIDTH >= otherX;
    }
}