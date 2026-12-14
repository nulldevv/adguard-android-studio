package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.MotionLayout$StateCache */
public final class MotionLayout$StateCache {
    public String KeyEndState;
    public String KeyProgress;
    public String KeyStartState;
    public String KeyVelocity;
    public int endState;
    public float mProgress;
    public float mVelocity;
    public int startState;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object this$0;

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        iA1 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mVelocity = Float.intBitsToFloat(iA1);
        iA1 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).startState = iA1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState = iA1;
        arg1 = "motion.progress";
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).KeyProgress = arg1;
        arg1 = "motion.velocity";
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).KeyVelocity = arg1;
        arg1 = "motion.StartState";
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).KeyStartState = arg1;
        arg1 = "motion.EndState";
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).KeyEndState = arg1;
        return;
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).startState;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState;
                    if (i2 == i1) { block = 8; continue; }
                case 2:
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).transitionToState(i2);
                    block = 7; continue;
                case 4:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState;
                    if (i2 != i1) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o2).setState(i0, i1, i1);
                    block = 7; continue;
                case 6:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o3).setTransition(i0, i2);
                case 7:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
                    o2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setState(o2);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mVelocity);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setProgress(Float.intBitsToFloat(i1));
                    return;
                case 12:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mVelocity);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setProgress(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    i0 = 0x7fc00000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mVelocity = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).startState = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState = i1;
                    return;
            }
        }
    }

    /** getTransitionState()Landroid/os/Bundle; */
    public static Object getTransitionState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "motion.progress";
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress);
        ((api.android.os.Bundle) o0).putFloat(o1, Float.intBitsToFloat(i2));
        o1 = "motion.velocity";
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mVelocity);
        ((api.android.os.Bundle) o0).putFloat(o1, Float.intBitsToFloat(i2));
        o1 = "motion.StartState";
        i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).startState;
        ((api.android.os.BaseBundle) o0).putInt(o1, i2);
        o1 = "motion.EndState";
        i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState;
        ((api.android.os.BaseBundle) o0).putInt(o1, i2);
        return o0;
    }

    /** recordState()V */
    public static void recordState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
        i0 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$100(o0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState = i0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
        i0 = api.androidx.constraintlayout.motion.widget.MotionLayout.access$200(o0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).startState = i0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getVelocity());
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mVelocity = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).this$0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getProgress());
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress = Float.intBitsToFloat(i0);
        return;
    }

    /** setEndState(I)V */
    public static void setEndState(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState = arg1;
        return;
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress = Float.intBitsToFloat(bits1);
        return;
    }

    /** setStartState(I)V */
    public static void setStartState(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).startState = arg1;
        return;
    }

    /** setTransitionState(Landroid/os/Bundle;)V */
    public static void setTransitionState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "motion.progress";
        i0 = Float.floatToRawIntBits(((api.android.os.Bundle) arg1).getFloat(o0));
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mProgress = Float.intBitsToFloat(i0);
        o0 = "motion.velocity";
        i0 = Float.floatToRawIntBits(((api.android.os.Bundle) arg1).getFloat(o0));
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mVelocity = Float.intBitsToFloat(i0);
        o0 = "motion.StartState";
        i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).startState = i0;
        o0 = "motion.EndState";
        iA1 = ((api.android.os.BaseBundle) arg1).getInt(o0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).endState = iA1;
        return;
    }

    /** setVelocity(F)V */
    public static void setVelocity(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) self).mVelocity = Float.intBitsToFloat(bits1);
        return;
    }
}
