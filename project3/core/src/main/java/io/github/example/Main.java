package io.github.example;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.Iterator;

public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private SpriteManager spriteManager;

    private float birdY;
    private float birdVelocity;
    private float gravity = -0.5f;

    private ArrayList<Pipe> pipes;
    private float pipeSpawnTimer;

    private boolean gameOver;

    @Override
    public void create() {
        batch = new SpriteBatch();
        spriteManager = new SpriteManager();
        spriteManager.register("bird", new Texture("bird.png"));
        spriteManager.register("bg", new Texture("background.png"));
        spriteManager.register("pipe", new Texture("pipe.png"));

        resetGame();
    }

    private void resetGame() {
        birdY = Gdx.graphics.getHeight() / 2f;
        birdVelocity = 0;
        pipes = new ArrayList<>();
        pipeSpawnTimer = 0;
        gameOver = false;
    }

    @Override
    public void render() {
        if (Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) Gdx.app.exit();
        if (gameOver && Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) resetGame();

        update();

        ScreenUtils.clear(0.2f, 0.6f, 1f, 1);
        batch.begin();
        batch.draw(spriteManager.get("bg"), 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.draw(spriteManager.get("bird"), 100, birdY, 50, 50);

        for (Pipe pipe : pipes) {
            batch.draw(spriteManager.get("pipe"), pipe.x, pipe.topY, pipe.width, pipe.height);
            batch.draw(spriteManager.get("pipe"), pipe.x, pipe.bottomY - pipe.height, pipe.width, pipe.height);
        }

        batch.end();
    }

    private void update() {
        if (gameOver) return;

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            birdVelocity = 8;
        }
        birdVelocity += gravity;
        birdY += birdVelocity;

        pipeSpawnTimer += Gdx.graphics.getDeltaTime();
        if (pipeSpawnTimer > 1.5f) {
            pipeSpawnTimer = 0;
            float gapY = 200 + (float) Math.random() * (Gdx.graphics.getHeight() - 400);
            pipes.add(new Pipe(Gdx.graphics.getWidth(), gapY, 60, 150));
        }

        Iterator<Pipe> it = pipes.iterator();
        while (it.hasNext()) {
            Pipe p = it.next();
            p.x -= 4;
            if (p.x + p.width < 0) it.remove();

            if (100 + 50 > p.x && 100 < p.x + p.width) {
                if (birdY + 50 > p.topY || birdY < p.bottomY) {
                    gameOver = true;
                }
            }
        }

        if (birdY <= 0 || birdY + 50 >= Gdx.graphics.getHeight()) {
            gameOver = true;
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        spriteManager.dispose();
    }
}

