package ru.mipt.bit.platformer.entities;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

import static ru.mipt.bit.platformer.util.utils.MapUtils.createSingleLayerMapRenderer;
import static ru.mipt.bit.platformer.util.utils.MapUtils.getSingleLayer;

public class GameLevel {
    private final TiledMap map;
    private final MapRenderer renderer;
    private final TiledMapTileLayer groundLayer;

    public GameLevel(TiledMap map, Batch batch) {
        this.map = map;
        this.renderer = createSingleLayerMapRenderer(map, batch);
        this.groundLayer = getSingleLayer(map);
    }

    public void render() {
        renderer.render();
    }

    public TiledMapTileLayer getGroundLayer() {
        return groundLayer;
    }

    public void dispose() {
        map.dispose();
    }
}
