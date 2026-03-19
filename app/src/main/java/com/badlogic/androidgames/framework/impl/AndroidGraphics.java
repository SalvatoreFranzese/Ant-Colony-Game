package com.badlogic.androidgames.framework.impl;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;

import com.badlogic.androidgames.framework.Graphics;
import com.badlogic.androidgames.framework.Pixmap;

import java.io.IOException;
import java.io.InputStream;

public class AndroidGraphics implements Graphics {
    private final AssetManager assets;
    private final Bitmap frameBuffer;
    private final Canvas canvas;
    private final Paint paint;
    private final Rect srcRect = new Rect();
    private final RectF dstRectF = new RectF();
    private float currentAlpha = 1f;
    private int savedStateCount;

    public AndroidGraphics(AssetManager assets, Bitmap frameBuffer) {
        this.assets = assets;
        this.frameBuffer = frameBuffer;
        this.canvas = new Canvas(frameBuffer);
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
    }

    @Override
    public Pixmap newPixmap(String fileName, PixmapFormat format) {
        Config config = (format == PixmapFormat.RGB565) ? Config.RGB_565 : Config.ARGB_8888;

        Options options = new Options();
        options.inPreferredConfig = config;

        Bitmap bitmap;
        try (InputStream in = assets.open(fileName)) {
            bitmap = BitmapFactory.decodeStream(in, null, options);
            if (bitmap == null)
                throw new RuntimeException("Couldn't load bitmap from asset '" + fileName + "'");
        } catch (IOException e) {
            throw new RuntimeException("Couldn't load bitmap from asset '" + fileName + "'");
        }

        if (bitmap.getConfig() == Config.RGB_565)
            format = PixmapFormat.RGB565;
        else
            format = PixmapFormat.ARGB8888;

        return new AndroidPixmap(bitmap, format);
    }

    @Override
    public void clear(int color) {
        canvas.drawRGB((color & 0xff0000) >> 16, (color & 0xff00) >> 8, (color & 0xff));
    }

    @Override
    public void drawPixel(float x, float y, int color) {
        paint.setColor(color);
        paint.setAlpha((int) (currentAlpha * 255));
        canvas.drawPoint(x, y, paint);
    }

    @Override
    public void drawLine(float x, float y, float x2, float y2, int color) {
        paint.setColor(color);
        paint.setAlpha((int) currentAlpha * 255);
        canvas.drawLine(x, y, x2, y2, paint);
    }

    @Override
    public void drawRect(float x, float y, float width, float height, int color) {
        paint.setColor(color);
        paint.setAlpha((int) (currentAlpha * 255));
        paint.setStyle(Style.FILL);
        canvas.drawRect(x, y, x + width, y + height, paint);
    }

    @Override
    public void drawRectOutline(float x, float y, float width, float height, int color) {
        paint.setColor(color);
        paint.setAlpha((int) (currentAlpha * 255));
        paint.setStyle(Style.STROKE);
        canvas.drawRect(x, y, x + width, y + height, paint);
    }

    @Override
    public void drawCircle(float x, float y, float radius, int color) {
        paint.setColor(color);
        paint.setAlpha((int) (currentAlpha * 255));
        paint.setStyle(Style.FILL);
        canvas.drawCircle(x, y, radius, paint);
    }

    @Override
    public void drawCircleOutline(float x, float y, float radius, int color) {
        paint.setColor(color);
        paint.setAlpha((int) (currentAlpha * 255));
        paint.setStyle(Style.STROKE);
        canvas.drawCircle(x, y, radius, paint);
    }

    @Override
    public void drawPixmap(Pixmap pixmap, float x, float y, float dstWidth, float dstHeight, int srcX, int srcY, int srcWidth, int srcHeight) {
        srcRect.set(srcX, srcY, srcX + srcWidth, srcY + srcHeight);
        dstRectF.set(x, y, x + dstWidth, y + dstHeight);

        canvas.drawBitmap(((AndroidPixmap) pixmap).bitmap, srcRect, dstRectF, paint);
    }

    @Override
    public void drawPixmap(Pixmap pixmap, float x, float y, int srcX, int srcY, int srcWidth, int srcHeight) {
        drawPixmap(pixmap, x, y, srcWidth, srcHeight, srcX, srcY, srcWidth, srcHeight);
    }

    @Override
    public void drawPixmap(Pixmap pixmap, float x, float y) {
        canvas.drawBitmap(((AndroidPixmap) pixmap).bitmap, x, y, null);
    }

    @Override
    public Typeface loadFont(String path) {
        return Typeface.createFromAsset(assets, path);
    }

    @Override
    public void drawText(String text, int size, Typeface font, float x, float y, HorizontalAlign horizontalAlign, VerticalAlign verticalAlign, int color) {
        paint.setTypeface(font);
        paint.setTextSize(size);
        paint.setStyle(Style.FILL);
        paint.setColor(color);
        paint.setAlpha((int) (currentAlpha * 255));

        switch (horizontalAlign) {
            case LEFT:
                paint.setTextAlign(Paint.Align.LEFT);
                break;
            case CENTER:
                paint.setTextAlign(Paint.Align.CENTER);
                break;
            case RIGHT:
                paint.setTextAlign(Paint.Align.RIGHT);
                break;
        }

        Paint.FontMetrics fm = paint.getFontMetrics();

        switch (verticalAlign) {
            case TOP:
                y -= fm.descent;
                break;
            case BOTTOM:
                y -= fm.ascent;
                break;
            case CENTER:
                y -= (fm.ascent + fm.descent) * 0.5f;
                break;
        }

        canvas.drawText(text, x, y, paint);
    }

    @Override
    public float getAlpha() {
        return currentAlpha;
    }

    @Override
    public void setAlpha(float alpha) {
        currentAlpha = Math.max(0f, Math.min(1f, alpha));
        int alphaInt = (int) (currentAlpha * 255);
        paint.setAlpha(alphaInt);
    }

    @Override
    public void saveCanvas() {
        canvas.save();
        savedStateCount++;
    }

    @Override
    public void rotateCanvas(float angle, float pivotX, float pivotY) {
        canvas.rotate(-angle, pivotX, pivotY);
    }

    @Override
    public void translateCanvas(float dx, float dy) {
        canvas.translate(dx, dy);
    }

    @Override
    public void scaleCanvas(float sx, float sy) {
        canvas.scale(sx, sy);
    }

    @Override
    public void restoreCanvas() {
        if (savedStateCount > 0) {
            canvas.restore();
            savedStateCount--;
        }
    }

    @Override
    public void restoreCanvasToInitialState() {
        while (savedStateCount > 0) {
            canvas.restore();
            savedStateCount--;
        }
    }

    @Override
    public int getWidth() {
        return frameBuffer.getWidth();
    }

    @Override
    public int getHeight() {
        return frameBuffer.getHeight();
    }
}
