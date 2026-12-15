package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Paper {

    Texture textureUpperPaper;
    Texture textureDownPaper;

    Random random;

    int x, gapY;
    int distanceBetweenPapers;

    boolean isPointReceived;

    int speed = 8;
    final int width = 200;
    final int height = 700;
    int gapHeight = 400;
    int padding = 100;

    public Paper(int paperCount, int paperIdx) {
        random = new Random();

        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenPapers = (SCR_WIDTH + width) / (paperCount - 1);
        x = distanceBetweenPapers * paperIdx + SCR_WIDTH;

        textureUpperPaper = new Texture("papers/paper2.png");
        textureDownPaper = new Texture("papers/paper.png");

        isPointReceived = false;
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperPaper, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownPaper, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenPapers;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
    }

    public boolean isHit(Kot bird) {

        int inset = 40;
        int birdLeft = bird.x + inset;
        int birdRight = bird.x + bird.width - inset;
        int birdBottom = bird.y + inset;
        int birdTop = bird.y + bird.height - inset;

        // down paper collision
        if (birdBottom <= gapY - gapHeight / 2 && birdRight >= x && birdLeft <= x + width)
            return true;
        // upper paper collision
        if (birdTop >= gapY + gapHeight / 2 && birdRight >= x && birdLeft <= x + width)
            return true;

        return false;
    }

    public boolean needAddPoint(Kot bird) {
        return !isPointReceived && bird.x > x + width;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void dispose() {
        textureDownPaper.dispose();
        textureUpperPaper.dispose();
    }
}