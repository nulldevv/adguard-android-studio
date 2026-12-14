package androidx.core.view;

/** DifferentialMotionFlingTarget.java */
public interface DifferentialMotionFlingTarget {
    float getScaledScrollFactor();

    boolean startDifferentialMotionFling(float value);

    void stopDifferentialMotionFling();
}
