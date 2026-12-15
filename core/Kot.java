package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Kot {

    int x, y;
    int width, height;

    int speed;
    int jumpHeight;
    final int maxHeightOfJump = 100;
    boolean jump = true;

    Texture normalTexture;
    Texture jumpTexture;
    int jumpVisualTimer = 0;

    public Kot(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;

        normalTexture = new Texture("kotiki/kotobich.png");
        jumpTexture = new Texture("kotiki/kot.png");
    }

    public void setY(int y) {
        this.y = y;
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
        jumpVisualTimer = 30;
    }

    public void fly() {
        if (jumpVisualTimer > 0) jumpVisualTimer--;

        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;
        return true;
    }

    public void draw(Batch batch) {
        Texture texture = jumpVisualTimer > 0 ? jumpTexture : normalTexture;
        batch.draw(texture, x, y, width, height);
    }

    public void dispose() {
        normalTexture.dispose();
        jumpTexture.dispose();
    }

}