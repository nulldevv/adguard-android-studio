package androidx.constraintlayout.motion.widget;

/** MotionLayout.java */
public interface MotionLayout$MotionTracker {
    void addMovement(android.view.MotionEvent motionEvent);

    void clear();

    void computeCurrentVelocity(int value);

    void computeCurrentVelocity(int value, float value2);

    float getXVelocity();

    float getXVelocity(int value);

    float getYVelocity();

    float getYVelocity(int value);

    void recycle();
}
