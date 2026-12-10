package dev.appstract.iconpack;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

final class ParaWallpaper extends Drawable {
    private final Bitmap artwork;
    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG);
    private final Rect crop = new Rect();
    private final int overlay;

    ParaWallpaper(Resources resources, int overlay) {
        artwork = BitmapFactory.decodeResource(resources, R.drawable.para_wallpaper);
        this.overlay = overlay;
    }

    @Override
    protected void onBoundsChange(Rect bounds) {
        if (bounds.isEmpty()) {
            return;
        }
        float scale = Math.max((float) bounds.width() / artwork.getWidth(),
                (float) bounds.height() / artwork.getHeight());
        int width = Math.round(bounds.width() / scale);
        int height = Math.round(bounds.height() / scale);
        int left = (artwork.getWidth() - width) / 2;
        int top = (artwork.getHeight() - height) / 2;
        crop.set(left, top, left + width, top + height);
    }

    @Override
    public void draw(Canvas canvas) {
        canvas.drawBitmap(artwork, crop, getBounds(), paint);
        canvas.save();
        canvas.clipRect(getBounds());
        canvas.drawColor(overlay);
        canvas.restore();
    }

    @Override
    public void setAlpha(int alpha) {
        paint.setAlpha(alpha);
        invalidateSelf();
    }

    @Override
    public void setColorFilter(ColorFilter filter) {
        paint.setColorFilter(filter);
        invalidateSelf();
    }

    @Override
    public int getOpacity() {
        return PixelFormat.TRANSLUCENT;
    }
}
