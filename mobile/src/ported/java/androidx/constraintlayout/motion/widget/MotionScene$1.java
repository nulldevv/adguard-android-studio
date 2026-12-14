package androidx.constraintlayout.motion.widget;

/** MotionScene.java */
class MotionScene$1 implements android.view.animation.Interpolator {
    final androidx.constraintlayout.motion.widget.MotionScene this$0;
    final androidx.constraintlayout.core.motion.utils.Easing val$easing;

    public MotionScene$1(androidx.constraintlayout.motion.widget.MotionScene motionScene, androidx.constraintlayout.core.motion.utils.Easing easing) {
        this.this$0 = motionScene;
        this.val$easing = easing;
    }

    public float getInterpolation(float value) {
        androidx.constraintlayout.core.motion.utils.Easing easing = this.val$easing;
        double value2 = (double) value;
        double value3 = easing.get(value2);
        return (float) value3;
    }
}
