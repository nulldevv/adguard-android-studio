package androidx.core.view.animation;

/** PathInterpolatorCompat.java */
public final class PathInterpolatorCompat {
    private PathInterpolatorCompat() {}

    public static android.view.animation.Interpolator create(float value, float value2) {
        return androidx.core.view.animation.PathInterpolatorCompat$Api21Impl.createPathInterpolator(value, value2);
    }

    public static android.view.animation.Interpolator create(float value, float value2, float value3, float value4) {
        return androidx.core.view.animation.PathInterpolatorCompat$Api21Impl.createPathInterpolator(value, value2, value3, value4);
    }

    public static android.view.animation.Interpolator create(android.graphics.Path path) {
        return androidx.core.view.animation.PathInterpolatorCompat$Api21Impl.createPathInterpolator(path);
    }
}
