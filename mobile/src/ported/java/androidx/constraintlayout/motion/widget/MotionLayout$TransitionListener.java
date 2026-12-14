package androidx.constraintlayout.motion.widget;

/** MotionLayout.java */
public interface MotionLayout$TransitionListener {
    void onTransitionChange(androidx.constraintlayout.motion.widget.MotionLayout motionLayout, int value, int value2, float value3);

    void onTransitionCompleted(androidx.constraintlayout.motion.widget.MotionLayout motionLayout, int value);

    void onTransitionStarted(androidx.constraintlayout.motion.widget.MotionLayout motionLayout, int value, int value2);

    void onTransitionTrigger(androidx.constraintlayout.motion.widget.MotionLayout motionLayout, int value, boolean flag, float value2);
}
