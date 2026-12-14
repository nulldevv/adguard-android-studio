package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.MotionScene$Transition */
public final class MotionScene$Transition {
    public static final int AUTO_ANIMATE_TO_END = 4;
    public static final int AUTO_ANIMATE_TO_START = 3;
    public static final int AUTO_JUMP_TO_END = 2;
    public static final int AUTO_JUMP_TO_START = 1;
    public static final int AUTO_NONE = 0;
    public static final int TRANSITION_FLAG_FIRST_DRAW = 1;
    public static final int TRANSITION_FLAG_INTRA_AUTO = 2;
    public int mAutoTransition;
    public int mConstraintSetEnd;
    public int mConstraintSetStart;
    public int mDefaultInterpolator;
    public int mDefaultInterpolatorID;
    public String mDefaultInterpolatorString;
    public boolean mDisable;
    public int mDuration;
    public int mId;
    public boolean mIsAbstract;
    /** Ljava/util/ArrayList; */
    public Object mKeyFramesList;
    public int mLayoutDuringTransition;
    /** Landroidx/constraintlayout/motion/widget/MotionScene; */
    public Object mMotionScene;
    /** Ljava/util/ArrayList; */
    public Object mOnClicks;
    public int mPathMotionArc;
    public float mStagger;
    /** Landroidx/constraintlayout/motion/widget/TouchResponse; */
    public Object mTouchResponse;
    public int mTransitionFlags;

    /** <init>(ILandroidx/constraintlayout/motion/widget/MotionScene;II)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mId = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mIsAbstract = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorString = o2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorID = i0;
        i3 = 400;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = i3;
        i3 = 0;
        o3 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mStagger = Float.intBitsToFloat(i3);
        o3 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mKeyFramesList = o3;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTouchResponse = o2;
        o2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o2).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks = o2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mAutoTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDisable = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mPathMotionArc = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTransitionFlags = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mId = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mMotionScene = arg2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart = arg3;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd = arg4;
        arg1 = api.androidx.constraintlayout.motion.widget.MotionScene.access$900(arg2);
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = arg1;
        arg1 = api.androidx.constraintlayout.motion.widget.MotionScene.access$1000(arg2);
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition = arg1;
        return;
    }

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionScene;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mId = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mIsAbstract = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorString = o2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorID = i0;
        i3 = 400;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = i3;
        i3 = 0;
        o3 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mStagger = Float.intBitsToFloat(i3);
        o3 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mKeyFramesList = o3;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTouchResponse = o2;
        o2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o2).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks = o2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mAutoTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDisable = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mPathMotionArc = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTransitionFlags = i1;
        i0 = api.androidx.constraintlayout.motion.widget.MotionScene.access$900(arg1);
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = i0;
        i0 = api.androidx.constraintlayout.motion.widget.MotionScene.access$1000(arg1);
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mMotionScene = arg1;
        arg3 = api.android.util.Xml.asAttributeSet(arg3);
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).fillFromAttributeList(arg1, arg2, arg3);
        return;
    }

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionScene;Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mId = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mIsAbstract = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorString = o2;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorID = i0;
                    i3 = 400;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = i3;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mStagger = Float.intBitsToFloat(i3);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mKeyFramesList = o3;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTouchResponse = o2;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks = o2;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mAutoTransition = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDisable = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mPathMotionArc = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTransitionFlags = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mMotionScene = arg1;
                    iA1 = api.androidx.constraintlayout.motion.widget.MotionScene.access$900(arg1);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = iA1;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).mPathMotionArc;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mPathMotionArc = iA1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).mDefaultInterpolator;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = iA1;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).mDefaultInterpolatorString;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorString = arg1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).mDefaultInterpolatorID;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorID = iA1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).mDuration;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = iA1;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).mKeyFramesList;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mKeyFramesList = arg1;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).mStagger);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mStagger = Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).mLayoutDuringTransition;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition = iA1;
                case 2:
                    return;
            }
        }
    }

    /** access$000(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mConstraintSetEnd;
        return iA0;
    }

    /** access$002(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;I)I */
    public static int access$002(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mConstraintSetEnd = arg2;
        return arg2;
    }

    /** access$100(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mConstraintSetStart;
        return iA0;
    }

    /** access$102(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;I)I */
    public static int access$102(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mConstraintSetStart = arg2;
        return arg2;
    }

    /** access$1300(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)Z */
    public static int access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mIsAbstract;
        return iA0;
    }

    /** access$1400(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)Ljava/util/ArrayList; */
    public static Object access$1400(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mKeyFramesList;
        return arg1;
    }

    /** access$1500(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int access$1500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mDefaultInterpolator;
        return iA0;
    }

    /** access$1600(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)Ljava/lang/String; */
    public static Object access$1600(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mDefaultInterpolatorString;
        return arg1;
    }

    /** access$1700(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int access$1700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mDefaultInterpolatorID;
        return iA0;
    }

    /** access$1800(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int access$1800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mDuration;
        return iA0;
    }

    /** access$1900(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int access$1900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mPathMotionArc;
        return iA0;
    }

    /** access$200(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)Landroidx/constraintlayout/motion/widget/TouchResponse; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mTouchResponse;
        return arg1;
    }

    /** access$2000(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)F */
    public static float access$2000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mStagger);
        return Float.intBitsToFloat(iA0);
    }

    /** access$202(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;Landroidx/constraintlayout/motion/widget/TouchResponse;)Landroidx/constraintlayout/motion/widget/TouchResponse; */
    public static Object access$202(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mTouchResponse = arg2;
        return arg2;
    }

    /** access$300(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mId;
        return iA0;
    }

    /** access$400(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)Ljava/util/ArrayList; */
    public static Object access$400(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mOnClicks;
        return arg1;
    }

    /** access$500(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)Z */
    public static int access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mDisable;
        return iA0;
    }

    /** access$600(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mAutoTransition;
        return iA0;
    }

    /** access$800(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)Landroidx/constraintlayout/motion/widget/MotionScene; */
    public static Object access$800(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).mMotionScene;
        return arg1;
    }

    /** fill(Landroidx/constraintlayout/motion/widget/MotionScene;Landroid/content/Context;Landroid/content/res/TypedArray;)V */
    public static void fill(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.res.TypedArray) arg3).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 1;
                    i4 = -1;
                    if (i2 >= i0) { block = 40; continue; }
                case 2:
                    i5 = ((api.android.content.res.TypedArray) arg3).getIndex(i2);
                    i6 = api.androidx.constraintlayout.widget.R$styleable.Transition_constraintSetEnd;
                    o7 = "xml";
                    o8 = "layout";
                    if (i5 != i6) { block = 7; continue; }
                case 3:
                    i3 = ((api.android.content.res.TypedArray) arg3).getResourceId(i5, i4);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd = i3;
                    o3 = ((api.android.content.Context) arg2).getResources();
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd;
                    o3 = ((api.android.content.res.Resources) o3).getResourceTypeName(i4);
                    i4 = ((api.java.lang.String) o8).$equals(o3);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o3 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o3).$init();
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o3).load(arg2, i4);
                    o4 = api.androidx.constraintlayout.motion.widget.MotionScene.access$1100(arg1);
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd;
                    ((api.android.util.SparseArray) o4).append(i5, o3);
                    block = 39; continue;
                case 5:
                    i3 = ((api.java.lang.String) o7).$equals(o3);
                    if (i3 == 0) { block = 39; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd;
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene.access$1200(arg1, arg2, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd = i3;
                    block = 39; continue;
                case 7:
                    i6 = api.androidx.constraintlayout.widget.R$styleable.Transition_constraintSetStart;
                    if (i5 != i6) { block = 12; continue; }
                case 8:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
                    i3 = ((api.android.content.res.TypedArray) arg3).getResourceId(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart = i3;
                    o3 = ((api.android.content.Context) arg2).getResources();
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
                    o3 = ((api.android.content.res.Resources) o3).getResourceTypeName(i4);
                    i4 = ((api.java.lang.String) o8).$equals(o3);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o3 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o3).$init();
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o3).load(arg2, i4);
                    o4 = api.androidx.constraintlayout.motion.widget.MotionScene.access$1100(arg1);
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
                    ((api.android.util.SparseArray) o4).append(i5, o3);
                    block = 39; continue;
                case 10:
                    i3 = ((api.java.lang.String) o7).$equals(o3);
                    if (i3 == 0) { block = 39; continue; }
                case 11:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene.access$1200(arg1, arg2, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart = i3;
                    block = 39; continue;
                case 12:
                    i6 = api.androidx.constraintlayout.widget.R$styleable.Transition_motionInterpolator;
                    if (i5 != i6) { block = 22; continue; }
                case 13:
                    o6 = ((api.android.content.res.TypedArray) arg3).peekValue(i5);
                    i6 = ((api.android.util.TypedValue) o6).type;
                    i7 = -2;
                    if (i6 != i3) { block = 16; continue; }
                case 14:
                    i3 = ((api.android.content.res.TypedArray) arg3).getResourceId(i5, i4);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorID = i3;
                    if (i3 == i4) { block = 39; continue; }
                case 15:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = i7;
                    block = 39; continue;
                case 16:
                    i3 = 3;
                    if (i6 != i3) { block = 21; continue; }
                case 17:
                    o3 = ((api.android.content.res.TypedArray) arg3).getString(i5);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorString = o3;
                    if (o3 == null) { block = 39; continue; }
                case 18:
                    o6 = "/";
                    i3 = ((api.java.lang.String) o3).indexOf(o6);
                    if (i3 <= 0) { block = 20; continue; }
                case 19:
                    i3 = ((api.android.content.res.TypedArray) arg3).getResourceId(i5, i4);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorID = i3;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = i7;
                    block = 39; continue;
                case 20:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = i4;
                    block = 39; continue;
                case 21:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator;
                    i3 = ((api.android.content.res.TypedArray) arg3).getInteger(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = i3;
                    block = 39; continue;
                case 22:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Transition_duration;
                    if (i5 != i3) { block = 25; continue; }
                case 23:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration;
                    i3 = ((api.android.content.res.TypedArray) arg3).getInt(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = i3;
                    i4 = 8;
                    if (i3 >= i4) { block = 39; continue; }
                case 24:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = i4;
                    block = 39; continue;
                case 25:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Transition_staggered;
                    if (i5 != i3) { block = 27; continue; }
                case 26:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mStagger);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg3).getFloat(i5, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mStagger = Float.intBitsToFloat(i3);
                    block = 39; continue;
                case 27:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Transition_autoTransition;
                    if (i5 != i3) { block = 29; continue; }
                case 28:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mAutoTransition;
                    i3 = ((api.android.content.res.TypedArray) arg3).getInteger(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mAutoTransition = i3;
                    block = 39; continue;
                case 29:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Transition_android_id;
                    if (i5 != i3) { block = 31; continue; }
                case 30:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mId;
                    i3 = ((api.android.content.res.TypedArray) arg3).getResourceId(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mId = i3;
                    block = 39; continue;
                case 31:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Transition_transitionDisable;
                    if (i5 != i3) { block = 33; continue; }
                case 32:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDisable;
                    i3 = ((api.android.content.res.TypedArray) arg3).getBoolean(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDisable = i3;
                    block = 39; continue;
                case 33:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Transition_pathMotionArc;
                    if (i5 != i3) { block = 35; continue; }
                case 34:
                    i3 = ((api.android.content.res.TypedArray) arg3).getInteger(i5, i4);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mPathMotionArc = i3;
                    block = 39; continue;
                case 35:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Transition_layoutDuringTransition;
                    if (i5 != i3) { block = 37; continue; }
                case 36:
                    i3 = ((api.android.content.res.TypedArray) arg3).getInteger(i5, i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition = i3;
                    block = 39; continue;
                case 37:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.Transition_transitionFlags;
                    if (i5 != i3) { block = 39; continue; }
                case 38:
                    i3 = ((api.android.content.res.TypedArray) arg3).getInteger(i5, i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTransitionFlags = i3;
                case 39:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 40:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
                    if (iA1 != i4) { block = 42; continue; }
                case 41:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mIsAbstract = i3;
                case 42:
                    return;
            }
        }
    }

    /** fillFromAttributeList(Landroidx/constraintlayout/motion/widget/MotionScene;Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void fillFromAttributeList(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.R$styleable.Transition;
        arg3 = ((api.android.content.Context) arg2).obtainStyledAttributes(arg3, o0);
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).fill(arg1, arg2, arg3);
        ((api.android.content.res.TypedArray) arg3).recycle();
        return;
    }

    /** addKeyFrame(Landroidx/constraintlayout/motion/widget/KeyFrames;)V */
    public static void addKeyFrame(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mKeyFramesList;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** addOnClick(II)V */
    public static void addOnClick(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o1).mTargetId;
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o1).mMode = arg2;
                    return;
                case 4:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o0).$init(self, arg1, arg2);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks;
                    ((api.java.util.ArrayList) oA1).add(o0);
                    return;
            }
        }
    }

    /** addOnClick(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void addOnClick$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks;
        o1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o1).$init(arg1, self, arg2);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** debugString(Landroid/content/Context;)Ljava/lang/String; */
    public static Object debugString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = "null";
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.content.Context) arg1).getResources();
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
                    o0 = ((api.android.content.res.Resources) o0).getResourceEntryName(i2);
                case 3:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd;
                    if (i2 != i1) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = " -> null";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 6; continue;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " -> ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd;
                    arg1 = ((api.android.content.res.Resources) arg1).getResourceEntryName(i0);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 6:
                    return arg1;
            }
        }
    }

    /** getAutoTransition()I */
    public static int getAutoTransition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mAutoTransition;
        return i0;
    }

    /** getDuration()I */
    public static int getDuration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration;
        return i0;
    }

    /** getEndConstraintSetId()I */
    public static int getEndConstraintSetId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetEnd;
        return i0;
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mId;
        return i0;
    }

    /** getKeyFrameList()Ljava/util/List; */
    public static Object getKeyFrameList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mKeyFramesList;
        return o0;
    }

    /** getLayoutDuringTransition()I */
    public static int getLayoutDuringTransition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition;
        return i0;
    }

    /** getOnClickList()Ljava/util/List; */
    public static Object getOnClickList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks;
        return o0;
    }

    /** getPathMotionArc()I */
    public static int getPathMotionArc(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mPathMotionArc;
        return i0;
    }

    /** getStagger()F */
    public static float getStagger(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mStagger);
        return Float.intBitsToFloat(i0);
    }

    /** getStartConstraintSetId()I */
    public static int getStartConstraintSetId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mConstraintSetStart;
        return i0;
    }

    /** getTouchResponse()Landroidx/constraintlayout/motion/widget/TouchResponse; */
    public static Object getTouchResponse(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTouchResponse;
        return o0;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDisable;
        i0 = i0 ^ 1;
        return i0;
    }

    /** isTransitionFlag(I)Z */
    public static int isTransitionFlag(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTransitionFlags;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** removeOnClick(I)V */
    public static void removeOnClick(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o1).mTargetId;
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mOnClicks;
                    ((api.java.util.ArrayList) oA1).remove(o1);
                case 7:
                    return;
            }
        }
    }

    /** setAutoTransition(I)V */
    public static void setAutoTransition(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mAutoTransition = arg1;
        return;
    }

    /** setDuration(I)V */
    public static void setDuration(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 8;
        arg1 = api.java.lang.Math.max(arg1, i0);
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDuration = arg1;
        return;
    }

    /** setEnable(Z)V */
    public static void setEnable(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).setEnabled(arg1);
        return;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        arg1 = arg1 ^ 1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDisable = arg1;
        return;
    }

    /** setInterpolatorInfo(ILjava/lang/String;I)V */
    public static void setInterpolatorInfo(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolator = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorString = arg2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mDefaultInterpolatorID = arg3;
        return;
    }

    /** setLayoutDuringTransition(I)V */
    public static void setLayoutDuringTransition(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mLayoutDuringTransition = arg1;
        return;
    }

    /** setOnSwipe(Landroidx/constraintlayout/motion/widget/OnSwipe;)V */
    public static void setOnSwipe(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.constraintlayout.motion.widget.TouchResponse.$allocate();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mMotionScene;
                    o1 = api.androidx.constraintlayout.motion.widget.MotionScene.access$700(o1);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).$init(o1, arg1);
                    arg1 = o0;
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTouchResponse = arg1;
                    return;
            }
        }
    }

    /** setOnTouchUp(I)V */
    public static void setOnTouchUp(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).getTouchResponse();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).setTouchUpMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setPathMotionArc(I)V */
    public static void setPathMotionArc(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mPathMotionArc = arg1;
        return;
    }

    /** setStagger(F)V */
    public static void setStagger(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mStagger = Float.intBitsToFloat(bits1);
        return;
    }

    /** setTransitionFlag(I)V */
    public static void setTransitionFlag(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) self).mTransitionFlags = arg1;
        return;
    }
}
