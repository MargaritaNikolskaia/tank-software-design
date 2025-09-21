package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Interpolation;
import ru.mipt.bit.platformer.entities.MovableEntity;

import static ru.mipt.bit.platformer.util.utils.GeometryUtils.calculateTileCenter;

public class TileMovement {
    private final TiledMapTileLayer tileLayer;
    private final Interpolation interpolation;

    public TileMovement(TiledMapTileLayer tileLayer, Interpolation interpolation) {
        this.tileLayer = tileLayer;
        this.interpolation = interpolation;
    }

    public void updateEntityPosition(MovableEntity entity) {
        var fromPos = calculateTileCenter(tileLayer, entity.getCurrentCoordinates());
        var toPos = calculateTileCenter(tileLayer, entity.getTargetCoordinates());
        
        float progress = entity.getMovementProgress();
        float x = interpolate(fromPos.x, toPos.x, progress);
        float y = interpolate(fromPos.y, toPos.y, progress);
        
        var bounds = entity.getBounds();
        bounds.setPosition(x - bounds.width / 2, y - bounds.height / 2);
    }

    public void completeMovement(MovableEntity entity) {
        if (isMovementComplete(entity)) {
            entity.setCurrentCoordinates(entity.getTargetCoordinates());
        }
    }

    public boolean isMovementComplete(MovableEntity entity) {
        return entity.getMovementProgress() >= 0.999f;
    }

    public void updateProgress(MovableEntity entity, float deltaTime, float speed) {
        if (!isMovementComplete(entity)) {
            float newProgress = entity.getMovementProgress() + deltaTime / speed;
            entity.setMovementProgress(Math.min(newProgress, 1.0f));
        }
    }

    private float interpolate(float from, float to, float progress) {
        return interpolation.apply(from, to, progress);
    }
}
