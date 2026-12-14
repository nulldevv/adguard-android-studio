package androidx.constraintlayout.core.motion.utils;

/** DifferentialInterpolator.java */
public interface DifferentialInterpolator {
    float getInterpolation(float value);

    float getVelocity();
}
