package androidx.core.view;

/** R8$$SyntheticClass */
public final class r implements androidx.core.view.DifferentialMotionFlingController$DifferentialVelocityProvider {
    public r() {}

    public final float getCurrentVelocity(android.view.VelocityTracker velocityTracker, android.view.MotionEvent motionEvent, int value) {
        return androidx.core.view.DifferentialMotionFlingController.b(velocityTracker, motionEvent, value);
    }
}
