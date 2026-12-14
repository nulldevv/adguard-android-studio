package androidx.constraintlayout.core.motion.utils;

/** StopEngine.java */
public interface StopEngine {
    String debug(String text, float value);

    float getInterpolation(float value);

    float getVelocity();

    float getVelocity(float value);

    boolean isStopped();
}
