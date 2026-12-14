package androidx.core.view;

/** WindowInsetsAnimationCompat.java */
public final class WindowInsetsAnimationCompat {
    private static final boolean DEBUG = false;
    private static final String TAG = "WindowInsetsAnimCompat";
    private androidx.core.view.WindowInsetsAnimationCompat$Impl mImpl;

    public WindowInsetsAnimationCompat(int value, android.view.animation.Interpolator interpolator, long value2) {
        int value3 = android.os.Build.VERSION.SDK_INT;
        if (value3 < 30) {
            androidx.core.view.WindowInsetsAnimationCompat$Impl21 impl21 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21(value, interpolator, value2);
            this.mImpl = impl21;
            return;
        }
        androidx.core.view.WindowInsetsAnimationCompat$Impl30 impl30 = new androidx.core.view.WindowInsetsAnimationCompat$Impl30(value, interpolator, value2);
        this.mImpl = impl30;
    }

    private WindowInsetsAnimationCompat(android.view.WindowInsetsAnimation windowInsetsAnimation) {
        this(0, (android.view.animation.Interpolator) null, 0L);
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            return;
        }
        androidx.core.view.WindowInsetsAnimationCompat$Impl30 impl30 = new androidx.core.view.WindowInsetsAnimationCompat$Impl30(windowInsetsAnimation);
        this.mImpl = impl30;
    }

    public static void setCallback(android.view.View view, androidx.core.view.WindowInsetsAnimationCompat$Callback callback) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            androidx.core.view.WindowInsetsAnimationCompat$Impl21.setCallback(view, callback);
            return;
        }
        androidx.core.view.WindowInsetsAnimationCompat$Impl30.setCallback(view, callback);
    }

    public static androidx.core.view.WindowInsetsAnimationCompat toWindowInsetsAnimationCompat(android.view.WindowInsetsAnimation windowInsetsAnimation) {
        return new androidx.core.view.WindowInsetsAnimationCompat(windowInsetsAnimation);
    }

    public float getAlpha() {
        androidx.core.view.WindowInsetsAnimationCompat$Impl impl = this.mImpl;
        return impl.getAlpha();
    }

    public long getDurationMillis() {
        androidx.core.view.WindowInsetsAnimationCompat$Impl impl = this.mImpl;
        return impl.getDurationMillis();
    }

    public float getFraction() {
        androidx.core.view.WindowInsetsAnimationCompat$Impl impl = this.mImpl;
        return impl.getFraction();
    }

    public float getInterpolatedFraction() {
        androidx.core.view.WindowInsetsAnimationCompat$Impl impl = this.mImpl;
        return impl.getInterpolatedFraction();
    }

    public android.view.animation.Interpolator getInterpolator() {
        androidx.core.view.WindowInsetsAnimationCompat$Impl impl = this.mImpl;
        return impl.getInterpolator();
    }

    public int getTypeMask() {
        androidx.core.view.WindowInsetsAnimationCompat$Impl impl = this.mImpl;
        return impl.getTypeMask();
    }

    public void setAlpha(float value) {
        androidx.core.view.WindowInsetsAnimationCompat$Impl impl = this.mImpl;
        impl.setAlpha(value);
    }

    public void setFraction(float value) {
        androidx.core.view.WindowInsetsAnimationCompat$Impl impl = this.mImpl;
        impl.setFraction(value);
    }
}
