package ru.samsung.gamestudio.screens;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.characters.Kot;
import ru.samsung.gamestudio.components.MoveBack;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.Schet;
import ru.samsung.gamestudio.characters.Paper;

public class ScreenGame implements Screen {

    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;

    MyGdxGame myGdxGame;

    Kot bird;
    Schet pointCounter;
    MoveBack background;

    int paperCount = 3;
    Paper[] papers;

    int gamePoints;
    boolean isGameOver;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        initPapers();
        background = new MoveBack("backgrounds/utrooffice.png");
        bird = new Kot(20, SCR_HEIGHT / 2, 10, 250, 200);
        pointCounter = new Schet(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);
    }


    @Override
    public void show() {
        gamePoints = 0;
        isGameOver = false;
        bird.setY(SCR_HEIGHT / 2);
        initPapers();
    }

    @Override
    public void render(float delta) {

        if (isGameOver) {
            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
        }

        if (gamePoints >= 50) {
            myGdxGame.setScreen(myGdxGame.screenWin);
            return;
        }

        if (Gdx.input.justTouched()) {
            bird.onClick();
        }

        background.move();
        bird.fly();
        if (!bird.isInField()) {
            System.out.println("not in field");
            isGameOver = true;
        }
        for (Paper paper : papers) {
            paper.move();
            if (paper.isHit(bird)) {
                isGameOver = true;
                System.out.println("hit");
            } else if (paper.needAddPoint(bird)) {
                gamePoints += 1;
                paper.setPointReceived();
                System.out.println(gamePoints);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        bird.draw(myGdxGame.batch);
        for (Paper paper : papers) paper.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);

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
        bird.dispose();
        background.dispose();
        pointCounter.dispose();
        for (int i = 0; i < paperCount; i++) {
            papers[i].dispose();
        }
    }

    void initPapers() {
        papers = new Paper[paperCount];
        for (int i = 0; i < paperCount; i++) {
            papers[i] = new Paper(paperCount, i);
        }
    }

}