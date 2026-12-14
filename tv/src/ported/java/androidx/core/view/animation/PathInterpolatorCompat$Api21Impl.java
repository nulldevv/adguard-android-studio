package androidx.core.view.animation;

/** PathInterpolatorCompat.java */
class PathInterpolatorCompat$Api21Impl {
    private PathInterpolatorCompat$Api21Impl() {}

    public static android.view.animation.Interpolator createPathInterpolator(float value, float value2) {
        android.view.animation.PathInterpolator pathInterpolator = new android.view.animation.PathInterpolator(value, value2);
        return pathInterpolator;
    }

    public static android.view.animation.Interpolator createPathInterpolator(float value, float value2, float value3, float value4) {
        android.view.animation.PathInterpolator pathInterpolator = new android.view.animation.PathInterpolator(value, value2, value3, value4);
        return pathInterpolator;
    }

    public static android.view.animation.Interpolator createPathInterpolator(android.graphics.Path path) {
        android.view.animation.PathInterpolator pathInterpolator = new android.view.animation.PathInterpolator(path);
        return pathInterpolator;
    }
}
