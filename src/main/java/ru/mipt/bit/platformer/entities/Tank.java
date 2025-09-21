package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

public class Tank implements MovableEntity {
    private final TextureRegion graphics;
    private final Rectangle bounds;
    private GridPoint2 currentCoordinates;
    private GridPoint2 targetCoordinates;
    private float movementProgress = 1f;
    private float rotation;

    public Tank(Texture texture, GridPoint2 initialPosition) {
        this.graphics = new TextureRegion(texture);
        this.bounds = new Rectangle(0, 0, graphics.getRegionWidth(), graphics.getRegionHeight());
        this.currentCoordinates = new GridPoint2(initialPosition);
        this.targetCoordinates = new GridPoint2(initialPosition);
    }

    @Override
    public GridPoint2 getCurrentCoordinates() { return currentCoordinates; }
    
    @Override
    public void setCurrentCoordinates(GridPoint2 coordinates) { 
        this.currentCoordinates = new GridPoint2(coordinates); 
    }
    
    @Override
    public GridPoint2 getTargetCoordinates() { return targetCoordinates; }
    
    @Override
    public void setTargetCoordinates(GridPoint2 coordinates) { 
        this.targetCoordinates = new GridPoint2(coordinates); 
    }
    
    @Override
    public Rectangle getBounds() { return bounds; }
    
    @Override
    public float getMovementProgress() { return movementProgress; }
    
    @Override
    public void setMovementProgress(float progress) { 
        this.movementProgress = Math.max(0f, Math.min(1f, progress)); 
    }
    
    @Override
    public float getRotation() { return rotation; }
    
    @Override
    public void setRotation(float rotation) { this.rotation = rotation; }

    public TextureRegion getGraphics() { return graphics; }
    
    public boolean tryMove(Direction direction, GridPoint2 obstacleCoordinates) {
        if (getMovementProgress() < 0.999f) {
            return false; 
        }

        GridPoint2 newTarget = new GridPoint2(
            getCurrentCoordinates().x + direction.getDx(),
            getCurrentCoordinates().y + direction.getDy()
        );

        if (obstacleCoordinates.equals(newTarget)) {
            return false; 
        }

        setTargetCoordinates(newTarget);
        setMovementProgress(0f);
        setRotation(direction.getRotation());
        return true;
    }
    
    public void dispose() {
        // texture disposal handled externally
    }
}
