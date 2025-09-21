package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

import static ru.mipt.bit.platformer.util.utils.GeometryUtils.moveRectangleAtTileCenter;
import static ru.mipt.bit.platformer.util.utils.RenderingUtils.createBoundingRectangle;

public class Obstacle {
    private final TextureRegion graphics;
    private final Rectangle rectangle;
    private final GridPoint2 coordinates;

    public Obstacle(Texture texture, GridPoint2 coordinates, TiledMapTileLayer groundLayer) {
        this.graphics = new TextureRegion(texture);
        this.rectangle = createBoundingRectangle(graphics);
        this.coordinates = new GridPoint2(coordinates);
        
        moveRectangleAtTileCenter(groundLayer, rectangle, coordinates);
    }

    public TextureRegion getGraphics() {
        return graphics;
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public GridPoint2 getCoordinates() {
        return coordinates;
    }

    public void dispose() {
        // texture disposal handled externally
    }
}
