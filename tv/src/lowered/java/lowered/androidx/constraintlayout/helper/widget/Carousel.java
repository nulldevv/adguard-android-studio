package lowered.androidx.constraintlayout.helper.widget;

/** Carousel.java (androidx.constraintlayout.helper.widget.Carousel) */
public final class Carousel {
    public static final boolean DEBUG = false;
    public static final String TAG = "Carousel";
    public static final int TOUCH_UP_CARRY_ON = 2;
    public static final int TOUCH_UP_IMMEDIATE_STOP = 1;
    public int backwardTransition;
    public float dampening;
    public int emptyViewBehavior;
    public int firstViewReference;
    public int forwardTransition;
    public boolean infiniteCarousel;
    /** Landroidx/constraintlayout/helper/widget/Carousel$Adapter; */
    public Object mAdapter;
    public int mAnimateTargetDelay;
    public int mIndex;
    public int mLastStartId;
    /** Ljava/util/ArrayList; */
    public Object mList;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object mMotionLayout;
    public int mPreviousIndex;
    public int mTargetIndex;
    /** Ljava/lang/Runnable; */
    public Object mUpdateRunnable;
    public int nextState;
    public int previousState;
    public int startIndex;
    public int touchUpMode;
    public float velocityThreshold;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mList = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mPreviousIndex = iA1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = iA1;
        i0 = -1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).firstViewReference = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).infiniteCarousel = iA1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).previousState = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).nextState = i0;
        i1 = 0x3f666666;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).dampening = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).startIndex = iA1;
        iA1 = 4;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior = iA1;
        iA1 = 1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).touchUpMode = iA1;
        iA1 = 0x40000000;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).velocityThreshold = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mTargetIndex = i0;
        iA1 = 200;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay = iA1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mLastStartId = i0;
        arg1 = api.androidx.constraintlayout.helper.widget.Carousel$1.$allocate();
        ((api.androidx.constraintlayout.helper.widget.Carousel$1) arg1).$init(self);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mUpdateRunnable = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).$init(arg1, arg2);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mList = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mPreviousIndex = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = i0;
        i1 = -1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).firstViewReference = i1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).infiniteCarousel = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition = i1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition = i1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).previousState = i1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).nextState = i1;
        i2 = 0x3f666666;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).dampening = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).startIndex = i0;
        i0 = 4;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior = i0;
        i0 = 1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).touchUpMode = i0;
        i0 = 0x40000000;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).velocityThreshold = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mTargetIndex = i1;
        i0 = 200;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mLastStartId = i1;
        o0 = api.androidx.constraintlayout.helper.widget.Carousel$1.$allocate();
        ((api.androidx.constraintlayout.helper.widget.Carousel$1) o0).$init(self);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mUpdateRunnable = o0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionHelper) self).$init(arg1, arg2, arg3);
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter = oA3;
        oA3 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA3).$init();
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mList = oA3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mPreviousIndex = arg3;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = arg3;
        i0 = -1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).firstViewReference = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).infiniteCarousel = arg3;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).previousState = i0;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).nextState = i0;
        i1 = 0x3f666666;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).dampening = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).startIndex = arg3;
        arg3 = 4;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior = arg3;
        arg3 = 1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).touchUpMode = arg3;
        arg3 = 0x40000000;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).velocityThreshold = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mTargetIndex = i0;
        arg3 = 200;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay = arg3;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mLastStartId = i0;
        oA3 = api.androidx.constraintlayout.helper.widget.Carousel$1.$allocate();
        ((api.androidx.constraintlayout.helper.widget.Carousel$1) oA3).$init(self);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mUpdateRunnable = oA3;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).init(arg1, arg2);
        return;
    }

    /** a(Landroidx/constraintlayout/helper/widget/Carousel;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.helper.widget.Carousel) arg1).lambda$updateItems$0();
        return;
    }

    /** access$000(Landroidx/constraintlayout/helper/widget/Carousel;)Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.helper.widget.Carousel) arg1).mMotionLayout;
        return arg1;
    }

    /** access$100(Landroidx/constraintlayout/helper/widget/Carousel;)V */
    public static void access$100(Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.helper.widget.Carousel) arg1).updateItems();
        return;
    }

    /** access$200(Landroidx/constraintlayout/helper/widget/Carousel;)I */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.helper.widget.Carousel) arg1).mIndex;
        return iA0;
    }

    /** access$300(Landroidx/constraintlayout/helper/widget/Carousel;)Landroidx/constraintlayout/helper/widget/Carousel$Adapter; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.helper.widget.Carousel) arg1).mAdapter;
        return arg1;
    }

    /** access$400(Landroidx/constraintlayout/helper/widget/Carousel;)I */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.helper.widget.Carousel) arg1).touchUpMode;
        return iA0;
    }

    /** access$500(Landroidx/constraintlayout/helper/widget/Carousel;)F */
    public static float access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Carousel) arg1).velocityThreshold);
        return Float.intBitsToFloat(iA0);
    }

    /** access$600(Landroidx/constraintlayout/helper/widget/Carousel;)F */
    public static float access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Carousel) arg1).dampening);
        return Float.intBitsToFloat(iA0);
    }

    /** access$700(Landroidx/constraintlayout/helper/widget/Carousel;)I */
    public static int access$700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.helper.widget.Carousel) arg1).mPreviousIndex;
        return iA0;
    }

    /** enableAllTransitions(Z)V */
    public static void enableAllTransitions(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getDefinedTransitions();
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o1).setEnabled(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** enableTransition(IZ)Z */
    public static int enableTransition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getTransition(arg1);
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) oA1).isEnabled();
                    if (arg2 != i0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) oA1).setEnabled(arg2);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** init(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 25; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.widget.R$styleable.Carousel;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i0 = 0;
                    o0 = null;
                case 2:
                    if (i0 >= iA2) { block = 24; continue; }
                case 3:
                    i1 = ((api.android.content.res.TypedArray) arg1).getIndex(i0);
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_firstView;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).firstViewReference;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).firstViewReference = i1;
                    block = 23; continue;
                case 5:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_backwardTransition;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition = i1;
                    block = 23; continue;
                case 7:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_forwardTransition;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition = i1;
                    block = 23; continue;
                case 9:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_emptyViewsBehavior;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior = i1;
                    block = 23; continue;
                case 11:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_previousState;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).previousState;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).previousState = i1;
                    block = 23; continue;
                case 13:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_nextState;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).nextState;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).nextState = i1;
                    block = 23; continue;
                case 15:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_touchUp_dampeningFactor;
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Carousel) self).dampening);
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i1, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).dampening = Float.intBitsToFloat(i1);
                    block = 23; continue;
                case 17:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_touchUpMode;
                    if (i1 != i2) { block = 19; continue; }
                case 18:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).touchUpMode;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).touchUpMode = i1;
                    block = 23; continue;
                case 19:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_touchUp_velocityThreshold;
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Carousel) self).velocityThreshold);
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i1, Float.intBitsToFloat(i2)));
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).velocityThreshold = Float.intBitsToFloat(i1);
                    block = 23; continue;
                case 21:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.Carousel_carousel_infinite;
                    if (i1 != i2) { block = 23; continue; }
                case 22:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).infiniteCarousel;
                    i1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).infiniteCarousel = i1;
                case 23:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 24:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 25:
                    return;
            }
        }
    }

    /** lambda$updateItems$0()V */
    public static void lambda$updateItems$0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    i1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setTransitionDuration(i1);
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mTargetIndex;
                    i1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    i1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).previousState;
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).transitionToState(i1, i2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    i1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).nextState;
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).transitionToState(i1, i2);
                case 3:
                    return;
            }
        }
    }

    /** updateItems()V */
    public static void updateItems(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o0).count();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 7:
                    if (i2 >= i0) { block = 32; continue; }
                case 8:
                    o3 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mList;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    i4 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    i4 = i4 + i2;
                    i5 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).startIndex;
                    i4 = i4 - i5;
                    i5 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).infiniteCarousel;
                    if (i5 == 0) { block = 26; continue; }
                case 9:
                    i5 = 4;
                    if (i4 >= 0) { block = 16; continue; }
                case 10:
                    i6 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior;
                    if (i6 == i5) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i6);
                    block = 13; continue;
                case 12:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i1);
                case 13:
                    o5 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i5 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o5).count();
                    i5 = i4 % i5;
                    if (i5 != 0) { block = 15; continue; }
                case 14:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o4).populate(o3, i1);
                    block = 31; continue;
                case 15:
                    o5 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i6 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o5).count();
                    o7 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i7 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o7).count();
                    i4 = i4 % i7;
                    i6 = i6 + i4;
                    ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o5).populate(o3, i6);
                    block = 31; continue;
                case 16:
                    o6 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i6 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o6).count();
                    if (i4 < i6) { block = 25; continue; }
                case 17:
                    o6 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i6 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o6).count();
                    if (i4 != i6) { block = 19; continue; }
                case 18:
                    i4 = i1;
                    block = 21; continue;
                case 19:
                    o6 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i6 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o6).count();
                    if (i4 <= i6) { block = 21; continue; }
                case 20:
                    o6 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i6 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o6).count();
                    i4 = i4 % i6;
                case 21:
                    i6 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior;
                    if (i6 == i5) { block = 23; continue; }
                case 22:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i6);
                    block = 24; continue;
                case 23:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i1);
                case 24:
                    o5 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o5).populate(o3, i4);
                    block = 31; continue;
                case 25:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i1);
                    o5 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o5).populate(o3, i4);
                    block = 31; continue;
                case 26:
                    if (i4 >= 0) { block = 28; continue; }
                case 27:
                    i4 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i4);
                    block = 31; continue;
                case 28:
                    o5 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i5 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o5).count();
                    if (i4 < i5) { block = 30; continue; }
                case 29:
                    i4 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i4);
                    block = 31; continue;
                case 30:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i1);
                    o5 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o5).populate(o3, i4);
                case 31:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 32:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mTargetIndex;
                    i2 = -1;
                    if (i0 == i2) { block = 35; continue; }
                case 33:
                    i3 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    if (i0 == i3) { block = 35; continue; }
                case 34:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    o3 = api.androidx.constraintlayout.helper.widget.a.$allocate();
                    ((api.androidx.constraintlayout.helper.widget.a) o3).$init(self);
                    ((api.android.view.View) o0).post(o3);
                    block = 37; continue;
                case 35:
                    i3 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    if (i0 != i3) { block = 37; continue; }
                case 36:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mTargetIndex = i2;
                case 37:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition;
                    if (i0 == i2) { block = 49; continue; }
                case 38:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition;
                    if (i0 != i2) { block = 40; continue; }
                case 39:
                    block = 49; continue;
                case 40:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).infiniteCarousel;
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    return;
                case 42:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o0).count();
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    i3 = 1;
                    if (i2 != 0) { block = 44; continue; }
                case 43:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).enableTransition(i2, i1);
                    block = 45; continue;
                case 44:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).enableTransition(i2, i3);
                    o2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    i4 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o2).setTransition(i4);
                case 45:
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    i0 = i0 - i3;
                    if (i2 != i0) { block = 47; continue; }
                case 46:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).enableTransition(i0, i1);
                    block = 48; continue;
                case 47:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).enableTransition(i0, i3);
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    i1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setTransition(i1);
                case 48:
                    return;
                case 49:
                    o0 = "Carousel";
                    o1 = "No backward or forward transitions defined for Carousel!";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    return;
            }
        }
    }

    /** updateViewVisibility(ILandroid/view/View;I)Z */
    public static int updateViewVisibility(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getConstraintSet(arg1);
                    i0 = 0;
                    o0 = null;
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = ((api.android.view.View) arg2).getId();
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet) oA1).getConstraint(i1);
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) oA1).propertySet;
                    i0 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) oA1).mVisibilityMode = i0;
                    ((api.android.view.View) arg2).setVisibility(arg3);
                    return i0;
            }
        }
    }

    /** updateViewVisibility(Landroid/view/View;I)Z */
    public static int updateViewVisibility$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getConstraintSetIds();
                    i2 = i1;
                case 3:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    i3 = ((int[]) o0)[i1];
                    i3 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(i3, arg1, arg2);
                    i2 = i2 | i3;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** getCount()I */
    public static int getCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o0).count();
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** getCurrentIndex()I */
    public static int getCurrentIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
        return i0;
    }

    /** jumpToIndex(I)V */
    public static void jumpToIndex(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).getCount();
        i0 = i0 + -1;
        arg1 = api.java.lang.Math.min(i0, arg1);
        i0 = 0;
        o0 = null;
        arg1 = api.java.lang.Math.max(i0, arg1);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = arg1;
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).refresh();
        return;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$onAttachedToWindow();
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.androidx.constraintlayout.motion.widget.MotionLayout ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    i1 = 0;
                    o1 = null;
                case 2:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i1 >= i2) { block = 6; continue; }
                case 3:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i2 = ((int[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).getViewById(i2);
                    i4 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).firstViewReference;
                    if (i4 != i2) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).startIndex = i1;
                case 5:
                    o2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mList;
                    ((api.java.util.ArrayList) o2).add(o3);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 6:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout = o0;
                    i1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).touchUpMode;
                    i2 = 2;
                    if (i1 != i2) { block = 11; continue; }
                case 7:
                    i1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).forwardTransition;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getTransition(i1);
                    i1 = 5;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).setOnTouchUp(i1);
                case 9:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    i2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).backwardTransition;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getTransition(i2);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).setOnTouchUp(i1);
                case 11:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateItems();
                case 12:
                    return;
            }
        }
    }

    /** onTransitionChange(Landroidx/constraintlayout/motion/widget/MotionLayout;IIF)V */
    public static void onTransitionChange(Object self, Object arg1, int arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mLastStartId = arg2;
        return;
    }

    /** onTransitionCompleted(Landroidx/constraintlayout/motion/widget/MotionLayout;I)V */
    public static void onTransitionCompleted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mPreviousIndex = iA1;
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).nextState;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    iA1 = iA1 + 1;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = iA1;
                    block = 4; continue;
                case 2:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).previousState;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    iA1 = iA1 + -1;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = iA1;
                case 4:
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).infiniteCarousel;
                    arg2 = 0;
                    oA2 = null;
                    if (iA1 == 0) { block = 9; continue; }
                case 5:
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o0).count();
                    if (iA1 < i0) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = arg2;
                case 7:
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    if (iA1 >= 0) { block = 13; continue; }
                case 8:
                    arg1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) arg1).count();
                    iA1 = iA1 + -1;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = iA1;
                    block = 13; continue;
                case 9:
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o0).count();
                    if (iA1 < i0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) arg1).count();
                    iA1 = iA1 + -1;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = iA1;
                case 11:
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    if (iA1 >= 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex = arg2;
                case 13:
                    iA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mPreviousIndex;
                    arg2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    if (iA1 == arg2) { block = 15; continue; }
                case 14:
                    arg1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    oA2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mUpdateRunnable;
                    ((api.android.view.View) arg1).post(oA2);
                case 15:
                    return;
            }
        }
    }

    /** refresh()V */
    public static void refresh(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mList;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    o4 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter;
                    i4 = ((api.androidx.constraintlayout.helper.widget.Carousel$Adapter) o4).count();
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).emptyViewBehavior;
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i4);
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateViewVisibility(o3, i1);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).rebuildScene();
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).updateItems();
                    return;
            }
        }
    }

    /** setAdapter(Landroidx/constraintlayout/helper/widget/Carousel$Adapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAdapter = arg1;
        return;
    }

    /** transitionToIndex(II)V */
    public static void transitionToIndex(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).getCount();
                    i0 = i0 + -1;
                    i0 = api.java.lang.Math.min(i0, arg1);
                    i1 = 0;
                    o1 = null;
                    i0 = api.java.lang.Math.max(i1, i0);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mTargetIndex = i0;
                    arg2 = api.java.lang.Math.max(i1, arg2);
                    ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay = arg2;
                    o0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setTransitionDuration(arg2);
                    arg2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mIndex;
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    arg2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).previousState;
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).transitionToState(arg2, i0);
                    block = 3; continue;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mMotionLayout;
                    arg2 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).nextState;
                    i0 = ((api.androidx.constraintlayout.helper.widget.Carousel) self).mAnimateTargetDelay;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).transitionToState(arg2, i0);
                case 3:
                    return;
            }
        }
    }
}
