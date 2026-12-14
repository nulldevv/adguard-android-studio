package androidx.core.widget;

/** EdgeEffectCompat.java */
public final class EdgeEffectCompat {
    private final android.widget.EdgeEffect mEdgeEffect;

    public EdgeEffectCompat(android.content.Context context) {
        android.widget.EdgeEffect edgeEffect = new android.widget.EdgeEffect(context);
        this.mEdgeEffect = edgeEffect;
    }

    public static android.widget.EdgeEffect create(android.content.Context context, android.util.AttributeSet attributeSet) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            return new android.widget.EdgeEffect(context);
        }
        return androidx.core.widget.EdgeEffectCompat$Api31Impl.create(context, attributeSet);
    }

    public static float getDistance(android.widget.EdgeEffect edgeEffect) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            return 0.0f;
        }
        return androidx.core.widget.EdgeEffectCompat$Api31Impl.getDistance(edgeEffect);
    }

    public static void onPull(android.widget.EdgeEffect edgeEffect, float value, float value2) {
        androidx.core.widget.EdgeEffectCompat$Api21Impl.onPull(edgeEffect, value, value2);
    }

    public static float onPullDistance(android.widget.EdgeEffect edgeEffect, float value, float value2) {
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 31) {
            androidx.core.widget.EdgeEffectCompat.onPull(edgeEffect, value, value2);
            return value;
        }
        return androidx.core.widget.EdgeEffectCompat$Api31Impl.onPullDistance(edgeEffect, value, value2);
    }

    public boolean draw(android.graphics.Canvas canvas) {
        android.widget.EdgeEffect edgeEffect = this.mEdgeEffect;
        return edgeEffect.draw(canvas);
    }

    public void finish() {
        android.widget.EdgeEffect edgeEffect = this.mEdgeEffect;
        edgeEffect.finish();
    }

    public boolean isFinished() {
        android.widget.EdgeEffect edgeEffect = this.mEdgeEffect;
        return edgeEffect.isFinished();
    }

    public boolean onAbsorb(int value) {
        android.widget.EdgeEffect edgeEffect = this.mEdgeEffect;
        edgeEffect.onAbsorb(value);
        return true;
    }

    public boolean onPull(float value) {
        android.widget.EdgeEffect edgeEffect = this.mEdgeEffect;
        edgeEffect.onPull(value);
        return true;
    }

    public boolean onPull(float value, float value2) {
        android.widget.EdgeEffect edgeEffect = this.mEdgeEffect;
        androidx.core.widget.EdgeEffectCompat.onPull(edgeEffect, value, value2);
        return true;
    }

    public boolean onRelease() {
        android.widget.EdgeEffect edgeEffect = this.mEdgeEffect;
        edgeEffect.onRelease();
        android.widget.EdgeEffect edgeEffect2 = this.mEdgeEffect;
        return edgeEffect2.isFinished();
    }

    public void setSize(int value, int value2) {
        android.widget.EdgeEffect edgeEffect = this.mEdgeEffect;
        edgeEffect.setSize(value, value2);
    }
}
