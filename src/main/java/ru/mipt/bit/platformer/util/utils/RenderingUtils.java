package ru.mipt.bit.platformer.util.utils;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public final class RenderingUtils {

    private RenderingUtils() {
    }

    public static void drawTextureRegionUnscaled(Batch batch, TextureRegion region, Rectangle rectangle, float rotation) {
        int regionWidth = region.getRegionWidth();
        int regionHeight = region.getRegionHeight();
        float regionOriginX = regionWidth / 2f;
        float regionOriginY = regionHeight / 2f;
        
        batch.draw(region, 
                  rectangle.x, rectangle.y, 
                  regionOriginX, regionOriginY, 
                  regionWidth, regionHeight, 
                  1f, 1f, 
                  rotation);
    }

    public static Rectangle createBoundingRectangle(TextureRegion region) {
        return GeometryUtils.createBoundingRectangle(region.getRegionWidth(), region.getRegionHeight());
    }
}
