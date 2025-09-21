package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

public interface MovableEntity {
    GridPoint2 getCurrentCoordinates();
    void setCurrentCoordinates(GridPoint2 coordinates);
    GridPoint2 getTargetCoordinates();
    void setTargetCoordinates(GridPoint2 coordinates);
    Rectangle getBounds();
    float getMovementProgress();
    void setMovementProgress(float progress);
    float getRotation();
    void setRotation(float rotation);
}
