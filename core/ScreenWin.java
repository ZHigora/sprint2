package ru.samsung.gamestudio.screens;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.components.MoveBack;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.PixelFont;

public class ScreenWin implements Screen {

    MyGdxGame myGdxGame;

    MoveBack background;
    PixelFont pixelFont;

    String winMessage = "вы отработали целый день успешно";
    int scale = 6;

    public ScreenWin(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        background = new MoveBack("backgrounds/nightoffice.png");
        pixelFont = new PixelFont();
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {
            myGdxGame.setScreen(myGdxGame.screenGame);
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);

        int glyphAdvance = 6;
        int totalWidth = winMessage.length() * glyphAdvance * scale;
        int startX = (SCR_WIDTH - totalWidth) / 2;
        int yTop = SCR_HEIGHT / 2 + (7 * scale) / 2;
        pixelFont.draw(myGdxGame.batch, winMessage, startX, yTop, scale);

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        background.dispose();
        pixelFont.dispose();
    }
}