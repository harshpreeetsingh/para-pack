package dev.appstract.iconpack;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

public final class IconShowcase extends View {
    private final Paint orbit = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Rect bounds = new Rect();
    private final Tile[] tiles;

    public IconShowcase(Context context, AttributeSet attributes) {
        super(context, attributes);
        orbit.setStyle(Paint.Style.STROKE);
        orbit.setColor(0x365D84C4);
        orbit.setStrokeWidth(getResources().getDisplayMetrics().density);
        tiles = new Tile[] {
                tile(R.drawable.custom_gemini, .26f, .28f, .22f, -13f),
                tile(R.drawable.custom_fortnite, .75f, .27f, .23f, 12f),
                tile(R.drawable.custom_dream_road, .24f, .72f, .23f, 10f),
                tile(R.drawable.custom_kling_ai, .76f, .72f, .22f, -12f),
                tile(R.drawable.custom_bump, .50f, .49f, .38f, -7f),
        };
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        int width = MeasureSpec.getSize(widthSpec);
        setMeasuredDimension(width, resolveSize(Math.round(width * .93f), heightSpec));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();

        canvas.save();
        canvas.rotate(-19, width / 2, height / 2);
        canvas.drawOval(width * .07f, height * .22f, width * .93f, height * .78f, orbit);
        canvas.drawOval(width * .13f, height * .28f, width * .87f, height * .72f, orbit);
        canvas.restore();

        for (Tile tile : tiles) {
            float x = tile.x * width;
            float y = tile.y * height;
            float radius = tile.size * width / 2;
            bounds.set(Math.round(x - radius), Math.round(y - radius),
                    Math.round(x + radius), Math.round(y + radius));
            canvas.save();
            canvas.rotate(tile.rotation, x, y);
            tile.artwork.setBounds(bounds);
            tile.artwork.draw(canvas);
            canvas.restore();
        }
    }

    private Tile tile(int artwork, float x, float y, float size, float rotation) {
        return new Tile(getContext().getDrawable(artwork), x, y, size, rotation);
    }

    private record Tile(Drawable artwork, float x, float y, float size, float rotation) {}
}
