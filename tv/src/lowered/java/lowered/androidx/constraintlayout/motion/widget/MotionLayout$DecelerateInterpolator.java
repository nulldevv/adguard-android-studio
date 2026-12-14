package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator */
public final class MotionLayout$DecelerateInterpolator {
    public float currentP;
    public float initalV;
    public float maxA;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object this$0;

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).this$0 = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionInterpolator) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).initalV = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).currentP = Float.intBitsToFloat(iA1);
        return;
    }

    /** config(FFF)V */
    public static void config(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).initalV = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).currentP = Float.intBitsToFloat(bits2);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).maxA = Float.intBitsToFloat(bits3);
        return;
    }

    /** getInterpolation(F)F */
    public static float getInterpolation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).initalV);
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i2 = 0x40000000;
                    if (i1 <= 0) { block = 5; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).maxA);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1));
                    if (i3 >= 0) { block = 3; continue; }
                case 2:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                case 3:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).this$0;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o3).mLastVelocity = Float.intBitsToFloat(i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).currentP);
                case 4:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits1));
                    return Float.intBitsToFloat(i0);
                case 5:
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).maxA);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    if (i1 >= 0) { block = 7; continue; }
                case 6:
                    bits1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i3));
                case 7:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).this$0;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mLastVelocity = Float.intBitsToFloat(i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).currentP);
                    block = 4; continue;
            }
        }
    }

    /** getVelocity()F */
    public static float getVelocity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) self).this$0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mLastVelocity);
        return Float.intBitsToFloat(i0);
    }
}
