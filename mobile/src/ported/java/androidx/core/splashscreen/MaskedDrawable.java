package androidx.core.splashscreen;

/** MaskedDrawable.kt */
public final class MaskedDrawable extends android.graphics.drawable.Drawable {
    private final android.graphics.drawable.Drawable drawable;
    private final android.graphics.Path mask;
    private final float maskDiameter;

    public MaskedDrawable(android.graphics.drawable.Drawable drawable, float value) {
        super();
        kotlin.jvm.internal.p.g((Object) drawable, "drawable");
        this.drawable = drawable;
        this.maskDiameter = value;
        android.graphics.Path path = new android.graphics.Path();
        float value2 = (value / 2.0f);
        android.graphics.Path.Direction direction = android.graphics.Path.Direction.CW;
        path.addCircle(0.0f, 0.0f, value2, direction);
        this.mask = path;
    }

    public void draw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.p.g((Object) canvas, "canvas");
        android.graphics.Path path = this.mask;
        canvas.clipPath(path);
        android.graphics.drawable.Drawable drawable2 = this.drawable;
        drawable2.draw(canvas);
    }

    public int getOpacity() {
        android.graphics.drawable.Drawable drawable2 = this.drawable;
        return drawable2.getOpacity();
    }

    public void onBoundsChange(android.graphics.Rect bounds) {
        kotlin.jvm.internal.p.g((Object) bounds, "bounds");
        super.onBoundsChange(bounds);
        android.graphics.drawable.Drawable drawable2 = this.drawable;
        drawable2.setBounds(bounds);
        android.graphics.Path path = this.mask;
        float value = bounds.exactCenterX();
        float value2 = bounds.exactCenterY();
        path.offset(value, value2);
    }

    public void setAlpha(int value) {
        android.graphics.drawable.Drawable drawable2 = this.drawable;
        drawable2.setAlpha(value);
    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        android.graphics.drawable.Drawable drawable2 = this.drawable;
        drawable2.setColorFilter(colorFilter);
    }
}
