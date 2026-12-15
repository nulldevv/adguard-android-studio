package androidx.core.view;

import android.view.View;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation.Bounds;
import android.view.animation.Interpolator;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat;
import androidx.core.view.WindowInsetsAnimationCompat$Callback;
import androidx.core.view.WindowInsetsAnimationCompat$Impl;

/** WindowInsetsAnimationCompat.java */
class WindowInsetsAnimationCompat$Impl30 extends WindowInsetsAnimationCompat$Impl {
    private final WindowInsetsAnimation mWrapped;

    public WindowInsetsAnimationCompat$Impl30(int number, Interpolator interpolator, long number2) {
        this(V.a(number, interpolator, number2));
    }

    public WindowInsetsAnimationCompat$Impl30(WindowInsetsAnimation mWrapped) {
        super(0, null, 0L);
        this.mWrapped = mWrapped;
    }

    public static Bounds createPlatformBounds(WindowInsetsAnimationCompat$BoundsCompat boundsCompat) {
        L.a();
        return K.a(boundsCompat.getLowerBound().toPlatformInsets(), boundsCompat.getUpperBound().toPlatformInsets());
    }

    public static Insets getHigherBounds(Bounds bounds) {
        return Insets.toCompatInsets(S.a(bounds));
    }

    public static Insets getLowerBounds(Bounds bounds) {
        return Insets.toCompatInsets(T.a(bounds));
    }

    public static void setCallback(View view, WindowInsetsAnimationCompat$Callback callback) {
        WindowInsetsAnimationCompat$Impl30$ProxyCallback proxyCallback;
        if (callback != null) {
            proxyCallback = new WindowInsetsAnimationCompat$Impl30$ProxyCallback(callback);
        } else {
            proxyCallback = null;
        }

        U.a(view, proxyCallback);
    }

    public long getDurationMillis() {
        return J.a(this.mWrapped);
    }

    public float getFraction() {
        return P.a(this.mWrapped);
    }

    public float getInterpolatedFraction() {
        return Q.a(this.mWrapped);
    }

    public Interpolator getInterpolator() {
        return N.a(this.mWrapped);
    }

    public int getTypeMask() {
        return M.a(this.mWrapped);
    }

    public void setFraction(float amount) {
        O.a(this.mWrapped, amount);
    }
}
