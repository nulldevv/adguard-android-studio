package androidx.constraintlayout.motion.widget;

/** ViewTransition.java */
class ViewTransition$1 implements android.view.animation.Interpolator {
    final androidx.constraintlayout.motion.widget.ViewTransition this$0;
    final androidx.constraintlayout.core.motion.utils.Easing val$easing;

    public ViewTransition$1(androidx.constraintlayout.motion.widget.ViewTransition viewTransition, androidx.constraintlayout.core.motion.utils.Easing easing) {
        this.this$0 = viewTransition;
        this.val$easing = easing;
    }

    public float getInterpolation(float value) {
        androidx.constraintlayout.core.motion.utils.Easing easing = this.val$easing;
        double value2 = (double) value;
        double value3 = easing.get(value2);
        return (float) value3;
    }
}
