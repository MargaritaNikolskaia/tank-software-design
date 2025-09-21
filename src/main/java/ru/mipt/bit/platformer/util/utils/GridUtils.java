package ru.mipt.bit.platformer.util.utils;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.entities.Direction;

public final class GridUtils {

    private GridUtils() {
    }

    public static GridPoint2 incrementedY(GridPoint2 point) {
        return new GridPoint2(point).add(0, 1);
    }

    public static GridPoint2 decrementedX(GridPoint2 point) {
        return new GridPoint2(point).sub(1, 0);
    }

    public static GridPoint2 decrementedY(GridPoint2 point) {
        return new GridPoint2(point).sub(0, 1);
    }

    public static GridPoint2 incrementedX(GridPoint2 point) {
        return new GridPoint2(point).add(1, 0);
    }

    public static GridPoint2 getNeighbor(GridPoint2 point, Direction direction) {
        return new GridPoint2(point.x + direction.getDx(), point.y + direction.getDy());
    }
}
