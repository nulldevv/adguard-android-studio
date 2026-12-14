package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.MotionHelper */
public final class MotionHelper {
    public float mProgress;
    public boolean mUseOnHide;
    public boolean mUseOnShow;
    /** [Landroid/view/View; */
    public Object[] views;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnShow = iA1;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnHide = iA1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1, arg2);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnShow = iA1;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnHide = iA1;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).init(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1, arg2, arg3);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnShow = iA1;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnHide = iA1;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).init(arg2);
        return;
    }

    /** getProgress()F */
    public static float getProgress(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mProgress);
        return Float.intBitsToFloat(i0);
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$init(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.MotionHelper;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 8; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionHelper_onShow;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnShow;
                    i2 = ((api.android.content.res.TypedArray) arg1).getBoolean(i2, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnShow = i2;
                    block = 7; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionHelper_onHide;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnHide;
                    i2 = ((api.android.content.res.TypedArray) arg1).getBoolean(i2, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnHide = i2;
                case 7:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 8:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 9:
                    return;
            }
        }
    }

    /** isDecorator()Z */
    public static int isDecorator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isUseOnHide()Z */
    public static int isUseOnHide(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnHide;
        return i0;
    }

    /** isUsedOnShow()Z */
    public static int isUsedOnShow(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mUseOnShow;
        return i0;
    }

    /** onFinishedMotionScene(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void onFinishedMotionScene(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPostDraw(Landroid/graphics/Canvas;)V */
    public static void onPostDraw(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPreDraw(Landroid/graphics/Canvas;)V */
    public static void onPreDraw(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onPreSetup(Landroidx/constraintlayout/motion/widget/MotionLayout;Ljava/util/HashMap;)V */
    public static void onPreSetup(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onTransitionChange(Landroidx/constraintlayout/motion/widget/MotionLayout;IIF)V */
    public static void onTransitionChange(Object self, Object arg1, int arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        return;
    }

    /** onTransitionCompleted(Landroidx/constraintlayout/motion/widget/MotionLayout;I)V */
    public static void onTransitionCompleted(Object self, Object arg1, int arg2) throws Throwable {
        return;
    }

    /** onTransitionStarted(Landroidx/constraintlayout/motion/widget/MotionLayout;II)V */
    public static void onTransitionStarted(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        return;
    }

    /** onTransitionTrigger(Landroidx/constraintlayout/motion/widget/MotionLayout;IZF)V */
    public static void onTransitionTrigger(Object self, Object arg1, int arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        return;
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).mProgress = Float.intBitsToFloat(bits1);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).getViews(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).views = o0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i1 >= i0) { block = 10; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).views;
                    o0 = ((Object[]) o0)[i1];
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).setProgress(o0, Float.intBitsToFloat(bits1));
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i2 = ((api.android.view.ViewGroup) o0).getChildCount();
                case 5:
                    if (i1 >= i2) { block = 10; continue; }
                case 6:
                    o3 = ((api.android.view.ViewGroup) o0).getChildAt(i1);
                    i4 = (o3 instanceof api.androidx.constraintlayout.motion.widget.MotionHelper ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).setProgress(o3, Float.intBitsToFloat(bits1));
                case 9:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 10:
                    return;
            }
        }
    }

    /** setProgress(Landroid/view/View;F)V */
    public static void setProgress$2(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        return;
    }
}
