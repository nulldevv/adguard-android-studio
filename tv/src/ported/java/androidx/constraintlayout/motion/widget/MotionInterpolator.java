package androidx.constraintlayout.motion.widget;

/** MotionInterpolator.java */
public abstract class MotionInterpolator implements android.view.animation.Interpolator {
    public MotionInterpolator() {}

    public abstract float getInterpolation(float value);

    public abstract float getVelocity();
}
