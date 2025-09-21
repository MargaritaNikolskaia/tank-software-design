package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import ru.mipt.bit.platformer.entities.*;
import ru.mipt.bit.platformer.util.TileMovement;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;
import static ru.mipt.bit.platformer.util.utils.RenderingUtils.drawTextureRegionUnscaled;

public class GameDesktopLauncher implements ApplicationListener {

    private Batch batch;
    private GameLevel level;
    private TileMovement tileMovement;
    private InputHandler inputHandler;

    private Tank player;
    private Obstacle treeObstacle;

    private Texture blueTankTexture;
    private Texture greenTreeTexture;

    @Override
    public void create() {
        batch = new SpriteBatch();
        inputHandler = new InputHandler();
    
        var tiledMap = new TmxMapLoader().load("level.tmx");
        level = new GameLevel(tiledMap, batch);
        
        tileMovement = new TileMovement(level.getGroundLayer(), Interpolation.smooth);
    
        blueTankTexture = new Texture("images/tank_blue.png");
        player = new Tank(blueTankTexture, new GridPoint2(1, 1));
        tileMovement.updateEntityPosition(player);
    
        greenTreeTexture = new Texture("images/greenTree.png");
        treeObstacle = new Obstacle(greenTreeTexture, new GridPoint2(1, 3), level.getGroundLayer());
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        float deltaTime = Gdx.graphics.getDeltaTime();

        Direction movementDirection = inputHandler.getMovementDirection();
        if (movementDirection != null) {
            player.tryMove(movementDirection, treeObstacle.getCoordinates());
        }

        tileMovement.updateProgress(player, deltaTime, inputHandler.getMovementSpeed());
        tileMovement.updateEntityPosition(player);
        tileMovement.completeMovement(player);

        level.render();
        batch.begin();
        drawTextureRegionUnscaled(batch, player.getGraphics(), player.getBounds(), player.getRotation());
        drawTextureRegionUnscaled(batch, treeObstacle.getGraphics(), treeObstacle.getRectangle(), 0f);
        batch.end();
}

    @Override
    public void resize(int width, int height) {
        // do not react to window resizing
    }

    @Override
    public void pause() {
        // game doesn't get paused
    }

    @Override
    public void resume() {
        // game doesn't get paused
    }

    @Override
    public void dispose() {
        player.dispose();
        treeObstacle.dispose();
        level.dispose();
        blueTankTexture.dispose();
        greenTreeTexture.dispose();
        batch.dispose();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}
