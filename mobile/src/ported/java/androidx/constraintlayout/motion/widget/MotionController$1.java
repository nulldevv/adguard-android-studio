package androidx.constraintlayout.motion.widget;

/** MotionController.java */
class MotionController$1 implements android.view.animation.Interpolator {
    final androidx.constraintlayout.core.motion.utils.Easing val$easing;

    public MotionController$1(androidx.constraintlayout.core.motion.utils.Easing easing) {
        this.val$easing = easing;
    }

    public float getInterpolation(float value) {
        androidx.constraintlayout.core.motion.utils.Easing easing = this.val$easing;
        double value2 = (double) value;
        double value3 = easing.get(value2);
        return (float) value3;
    }
}
