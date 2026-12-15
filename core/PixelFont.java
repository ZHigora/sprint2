package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.HashMap;
import java.util.Map;

public class PixelFont {
    private static final int GLYPH_W = 5;
    private static final int GLYPH_H = 7;

    private Texture whitePixel;

    private static final Map<Character, String[]> GLYPHS = new HashMap<>();

    static {
        String[] space = {".....", ".....", ".....", ".....", ".....", ".....", "....."};
        GLYPHS.put(' ', space);
        GLYPHS.put('а', new String[]{".....", ".XXX.", "X...X", "X...X", "XXXXX", "X...X", "X...X"});
        GLYPHS.put('б', new String[]{".XXX.", "X....", "X....", "XXXX.", "X...X", "X...X", ".XXX."});
        GLYPHS.put('в', new String[]{"XXXX.", "X...X", "X...X", "XXXX.", "X...X", "X...X", "XXXX."});
        GLYPHS.put('ц', new String[]{"X...X", "X...X", "X...X", "X...X", "X...X", "X...X", "XX..X"});
        GLYPHS.put('д', new String[]{".XXX.", "X...X", "X...X", "X...X", "X...X", "XXXXX", "X...X"});
        GLYPHS.put('е', new String[]{".XXX.", "X...X", "X...X", "XXXXX", "X....", "X...X", ".XXX."});
        GLYPHS.put('й', new String[]{".XXX.", "X...X", "X...X", "X..XX", "X.X.X", "XX..X", "X...X"});
        GLYPHS.put('и', new String[]{"X...X", "X...X", "X..XX", "X.X.X", "XX..X", "X...X", "X...X"});
        GLYPHS.put('л', new String[]{"...X.", "..XX.", ".X.X.", "X..X.", "X..X.", "X..X.", "X..X."});
        GLYPHS.put('н', new String[]{"X...X", "X...X", "X...X", "XXXXX", "X...X", "X...X", "X...X"});
        GLYPHS.put('о', new String[]{".XXX.", "X...X", "X...X", "X...X", "X...X", "X...X", ".XXX."});
        GLYPHS.put('п', new String[]{"XXXXX", "X...X", "X...X", "X...X", "X...X", "X...X", "X...X"});
        GLYPHS.put('р', new String[]{"XXXX.", "X...X", "X...X", "XXXX.", "X....", "X....", "X...."});
        GLYPHS.put('с', new String[]{".XXX.", "X...X", "X....", "X....", "X....", "X...X", ".XXX."});
        GLYPHS.put('т', new String[]{"XXXXX", "..X..", "..X..", "..X..", "..X..", "..X..", "..X.."});
        GLYPHS.put('у', new String[]{"X...X", "X...X", "X...X", ".XXXX", "...X.", "...X.", "..X.."});
        GLYPHS.put('ш', new String[]{"X.X.X", "X.X.X", "X.X.X", "X.X.X", "X.X.X", "X.X.X", "XXXXX"});
        GLYPHS.put('ы', new String[]{"X...X", "X...X", "X...X", "XXXX.", "X...X", "X...X", "XXXX."});
        GLYPHS.put('ь', new String[]{"X....", "X....", "X....", "XXXX.", "X...X", "X...X", "XXXX."});
    }

    public PixelFont() {
        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(1, 1, 1, 1);
        pixmap.fill();
        whitePixel = new Texture(pixmap);
        pixmap.dispose();
    }

    public void draw(Batch batch, String text, float x, float yTop, float scale) {
        int spacing = 1;
        float glyphAdvance = (GLYPH_W + spacing) * scale;
        float cursorX = x;
        for (char c : text.toCharArray()) {
            String[] rows = GLYPHS.get(c);
            if (rows == null) rows = GLYPHS.get(' ');
            for (int r = 0; r < GLYPH_H; r++) {
                for (int col = 0; col < GLYPH_W; col++) {
                    if (rows[r].charAt(col) == 'X') {
                        batch.draw(whitePixel,
                                cursorX + col * scale,
                                yTop - (r + 1) * scale,
                                scale, scale);
                    }
                }
            }
            cursorX += glyphAdvance;
        }
    }

    public void dispose() {
        whitePixel.dispose();
    }
}