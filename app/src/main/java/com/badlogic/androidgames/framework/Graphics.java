package com.badlogic.androidgames.framework;

import android.graphics.Typeface;

public interface Graphics {

    enum PixmapFormat {
        ARGB8888, RGB565
    }

    enum HorizontalAlign {LEFT, CENTER, RIGHT}

    enum VerticalAlign {TOP, CENTER, BOTTOM}

    Pixmap newPixmap(String fileName, PixmapFormat format);

    void clear(int color);

    void drawPixel(float x, float y, int color);

    void drawLine(float x, float y, float x2, float y2, int color);

    void drawRect(float x, float y, float width, float height, int color);

    void drawRectOutline(float x, float y, float width, float height, int color);

    void drawCircle(float x, float y, float radius, int color);

    void drawCircleOutline(float x, float y, float radius, int color);

    void drawPixmap(Pixmap pixmap, float x, float y, float dstWidth, float dstHeight, int srcX, int srcY, int srcWidth, int srcHeight);

    void drawPixmap(Pixmap pixmap, float x, float y, int srcX, int srcY, int srcWidth, int srcHeight);

    void drawPixmap(Pixmap pixmap, float x, float y);

    Typeface loadFont(String path);

    void drawText(String text, int size, Typeface font, float x, float y, HorizontalAlign horizontalAlign, VerticalAlign verticalAlign, int color);

    float getAlpha();

    void setAlpha(float alpha);

    void saveCanvas();

    void rotateCanvas(float angle, float pivotX, float pivotY);

    void translateCanvas(float dx, float dy);

    void scaleCanvas(float sx, float sy);

    void restoreCanvas();

    void restoreCanvasToInitialState();

    int getWidth();

    int getHeight();
}
