package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.ViewTransition$Animate */
public final class ViewTransition$Animate {
    public boolean hold_at_100;
    /** Landroidx/constraintlayout/core/motion/utils/KeyCache; */
    public Object mCache;
    public int mClearsTag;
    public float mDpositionDt;
    public int mDuration;
    /** Landroid/view/animation/Interpolator; */
    public Object mInterpolator;
    public long mLastRender;
    /** Landroidx/constraintlayout/motion/widget/MotionController; */
    public Object mMC;
    public float mPosition;
    public int mSetsTag;
    public long mStart;
    /** Landroid/graphics/Rect; */
    public Object mTempRec;
    public int mUpDuration;
    /** Landroidx/constraintlayout/motion/widget/ViewTransitionController; */
    public Object mVtController;
    public boolean reverse;

    /** <init>(Landroidx/constraintlayout/motion/widget/ViewTransitionController;Landroidx/constraintlayout/motion/widget/MotionController;IIILandroid/view/animation/Interpolator;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.androidx.constraintlayout.core.motion.utils.KeyCache.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCache) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mCache = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).reverse = i0;
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mTempRec = o1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).hold_at_100 = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mVtController = arg1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mMC = arg2;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mDuration = arg3;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mUpDuration = arg4;
                    lA1 = api.java.lang.System.nanoTime();
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mStart = lA1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mLastRender = lA1;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mVtController;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) arg1).addAnimation(self);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mInterpolator = arg6;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mSetsTag = arg7;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mClearsTag = arg8;
                    iA1 = 3;
                    if (arg5 != iA1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).hold_at_100 = iA1;
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0x7f7fffff;
                    block = 5; continue;
                case 4:
                    iA1 = 0x3f800000;
                    iA2 = Float.floatToRawIntBits((float) arg3);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(iA2));
                case 5:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mDpositionDt = Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mutate();
                    return;
            }
        }
    }

    /** mutate()V */
    public static void mutate(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).reverse;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mutateReverse();
                    block = 3; continue;
                case 2:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mutateForward();
                case 3:
                    return;
            }
        }
    }

    /** mutateForward()V */
    public static void mutateForward(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l3 = api.java.lang.System.nanoTime();
                    l0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mLastRender;
                    l0 = l3 - l0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mLastRender = l3;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                    l0 = Double.doubleToRawLongBits((double) l0);
                    l5 = 4517329193108106637L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l5));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mDpositionDt);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition = Float.intBitsToFloat(i2);
                    i6 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6));
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition = Float.intBitsToFloat(i6);
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mInterpolator;
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                case 4:
                    i2 = i0;
                    block = 6; continue;
                case 5:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                    i0 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o0).getInterpolation(Float.intBitsToFloat(i1)));
                    block = 4; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mMC;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mView;
                    o5 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mCache;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).interpolate(o1, Float.intBitsToFloat(i2), l3, o5);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i6));
                    if (i1 < 0) { block = 13; continue; }
                case 7:
                    i1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mSetsTag;
                    i2 = -1;
                    if (i1 == i2) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mMC;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o1).getView();
                    i3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mSetsTag;
                    l4 = api.java.lang.System.nanoTime();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.android.view.View) o1).setTag(i3, o4);
                case 9:
                    i1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mClearsTag;
                    if (i1 == i2) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mMC;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o1).getView();
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mClearsTag;
                    i3 = 0;
                    o3 = null;
                    ((api.android.view.View) o1).setTag(i2, o3);
                case 11:
                    i1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).hold_at_100;
                    if (i1 != 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mVtController;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o1).removeAnimation(self);
                case 13:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i6));
                    if (i1 < 0) { block = 15; continue; }
                case 14:
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mVtController;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).invalidate();
                case 16:
                    return;
            }
        }
    }

    /** mutateReverse()V */
    public static void mutateReverse(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l3 = api.java.lang.System.nanoTime();
                    l0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mLastRender;
                    l0 = l3 - l0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mLastRender = l3;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                    l0 = Double.doubleToRawLongBits((double) l0);
                    l5 = 4517329193108106637L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l5));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mDpositionDt);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition = Float.intBitsToFloat(i2);
                    i6 = 0;
                    o6 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition = Float.intBitsToFloat(i6);
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mInterpolator;
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                case 4:
                    i2 = i0;
                    block = 6; continue;
                case 5:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                    i0 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o0).getInterpolation(Float.intBitsToFloat(i1)));
                    block = 4; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mMC;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mView;
                    o5 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mCache;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).interpolate(o1, Float.intBitsToFloat(i2), l3, o5);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i6));
                    if (i1 > 0) { block = 12; continue; }
                case 7:
                    i1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mSetsTag;
                    i2 = -1;
                    if (i1 == i2) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mMC;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o1).getView();
                    i3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mSetsTag;
                    l4 = api.java.lang.System.nanoTime();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.android.view.View) o1).setTag(i3, o4);
                case 9:
                    i1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mClearsTag;
                    if (i1 == i2) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mMC;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o1).getView();
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mClearsTag;
                    i3 = 0;
                    o3 = null;
                    ((api.android.view.View) o1).setTag(i2, o3);
                case 11:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mVtController;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o1).removeAnimation(self);
                case 12:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mPosition);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i6));
                    if (i1 > 0) { block = 14; continue; }
                case 13:
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mVtController;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).invalidate();
                case 15:
                    return;
            }
        }
    }

    /** reactTo(IFF)V */
    public static void reactTo(Object self, int arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (arg1 == i1) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mMC;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) oA1).getView();
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mTempRec;
                    ((api.android.view.View) oA1).getHitRect(o1);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mTempRec;
                    bits2 = (int) Float.intBitsToFloat(bits2);
                    bits3 = (int) Float.intBitsToFloat(bits3);
                    arg1 = ((api.android.graphics.Rect) oA1).contains(bits2, bits3);
                    if (arg1 != 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).reverse;
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).reverse(i0);
                case 6:
                    return;
                case 7:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).reverse;
                    if (arg1 != 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).reverse(i0);
                case 9:
                    return;
            }
        }
    }

    /** reverse(Z)V */
    public static void reverse(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).reverse = arg1;
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mUpDuration;
                    i0 = -1;
                    if (arg1 == i0) { block = 6; continue; }
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = 0x7f7fffff;
                    block = 5; continue;
                case 4:
                    i0 = 0x3f800000;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(arg1));
                case 5:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mDpositionDt = Float.intBitsToFloat(arg1);
                case 6:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mVtController;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) oA1).invalidate();
                    l0 = api.java.lang.System.nanoTime();
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) self).mLastRender = l0;
                    return;
            }
        }
    }
}
