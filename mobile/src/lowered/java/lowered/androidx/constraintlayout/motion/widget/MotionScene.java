package lowered.androidx.constraintlayout.motion.widget;

/** MotionScene.java (androidx.constraintlayout.motion.widget.MotionScene) */
public final class MotionScene {
    public static final int ANTICIPATE = 6;
    public static final int BOUNCE = 4;
    public static final String CONSTRAINTSET_TAG = "ConstraintSet";
    public static final boolean DEBUG = false;
    public static final int EASE_IN = 1;
    public static final int EASE_IN_OUT = 0;
    public static final int EASE_OUT = 2;
    public static final String INCLUDE_TAG = "include";
    public static final String INCLUDE_TAG_UC = "Include";
    public static final int INTERPOLATOR_REFERENCE_ID = -2;
    public static final String KEYFRAMESET_TAG = "KeyFrameSet";
    public static final int LAYOUT_HONOR_REQUEST = 1;
    public static final int LAYOUT_IGNORE_REQUEST = 0;
    public static final int LINEAR = 3;
    public static final int MIN_DURATION = 8;
    public static final String MOTIONSCENE_TAG = "MotionScene";
    public static final String ONCLICK_TAG = "OnClick";
    public static final String ONSWIPE_TAG = "OnSwipe";
    public static final int OVERSHOOT = 5;
    public static final int SPLINE_STRING = -1;
    public static final String STATESET_TAG = "StateSet";
    public static final String TAG = "MotionScene";
    public static final int TRANSITION_BACKWARD = 0;
    public static final int TRANSITION_FORWARD = 1;
    public static final String TRANSITION_TAG = "Transition";
    public static final int UNSET = -1;
    public static final String VIEW_TRANSITION = "ViewTransition";
    public boolean DEBUG_DESKTOP;
    /** Ljava/util/ArrayList; */
    public Object mAbstractTransitionList;
    /** Ljava/util/HashMap; */
    public Object mConstraintSetIdMap;
    /** Landroid/util/SparseArray; */
    public Object mConstraintSetMap;
    /** Landroidx/constraintlayout/motion/widget/MotionScene$Transition; */
    public Object mCurrentTransition;
    public int mDefaultDuration;
    /** Landroidx/constraintlayout/motion/widget/MotionScene$Transition; */
    public Object mDefaultTransition;
    /** Landroid/util/SparseIntArray; */
    public Object mDeriveMap;
    public boolean mDisableAutoTransition;
    public boolean mIgnoreTouch;
    /** Landroid/view/MotionEvent; */
    public Object mLastTouchDown;
    public float mLastTouchX;
    public float mLastTouchY;
    public int mLayoutDuringTransition;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object mMotionLayout;
    public boolean mMotionOutsideRegion;
    public boolean mRtl;
    /** Landroidx/constraintlayout/widget/StateSet; */
    public Object mStateSet;
    /** Ljava/util/ArrayList; */
    public Object mTransitionList;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$MotionTracker; */
    public Object mVelocityTracker;
    /** Landroidx/constraintlayout/motion/widget/ViewTransitionController; */
    public Object mViewTransitionController;

    /** <init>(Landroid/content/Context;Landroidx/constraintlayout/motion/widget/MotionLayout;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mStateSet = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDisableAutoTransition = i1;
        o2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o2).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList = o2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultTransition = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mAbstractTransitionList = o0;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetIdMap = o0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDeriveMap = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).DEBUG_DESKTOP = i1;
        i0 = 400;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultDuration = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLayoutDuringTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mIgnoreTouch = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionOutsideRegion = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout = arg2;
        o0 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.$allocate();
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).$init(arg2);
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mViewTransitionController = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).load(arg1, arg3);
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
        iA2 = api.androidx.constraintlayout.widget.R$id.motion_base;
        oA3 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintSet) oA3).$init();
        ((api.android.util.SparseArray) arg1).put(iA2, oA3);
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetIdMap;
        iA2 = api.androidx.constraintlayout.widget.R$id.motion_base;
        arg2 = api.java.lang.Integer.valueOf(iA2);
        oA3 = "motion_base";
        ((api.java.util.HashMap) arg1).put(oA3, arg2);
        return;
    }

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mStateSet = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDisableAutoTransition = i1;
        o2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o2).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList = o2;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultTransition = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mAbstractTransitionList = o0;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetIdMap = o0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDeriveMap = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).DEBUG_DESKTOP = i1;
        i0 = 400;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultDuration = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLayoutDuringTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mIgnoreTouch = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionOutsideRegion = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout = arg1;
        o0 = api.androidx.constraintlayout.motion.widget.ViewTransitionController.$allocate();
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).$init(arg1);
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mViewTransitionController = o0;
        return;
    }

    /** access$1000(Landroidx/constraintlayout/motion/widget/MotionScene;)I */
    public static int access$1000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).mLayoutDuringTransition;
        return iA0;
    }

    /** access$1100(Landroidx/constraintlayout/motion/widget/MotionScene;)Landroid/util/SparseArray; */
    public static Object access$1100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).mConstraintSetMap;
        return arg1;
    }

    /** access$1200(Landroidx/constraintlayout/motion/widget/MotionScene;Landroid/content/Context;I)I */
    public static int access$1200(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).parseInclude(arg2, arg3);
        return iA0;
    }

    /** access$700(Landroidx/constraintlayout/motion/widget/MotionScene;)Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public static Object access$700(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).mMotionLayout;
        return arg1;
    }

    /** access$900(Landroidx/constraintlayout/motion/widget/MotionScene;)I */
    public static int access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).mDefaultDuration;
        return iA0;
    }

    /** getId(Landroid/content/Context;Ljava/lang/String;)I */
    public static int getId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "/";
                    i0 = ((api.java.lang.String) arg2).contains(o0);
                    i1 = 1;
                    i2 = -1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = 47;
                    i0 = ((api.java.lang.String) arg2).indexOf(i0);
                    i0 = i0 + i1;
                    o0 = ((api.java.lang.String) arg2).substring(i0);
                    o3 = ((api.android.content.Context) arg1).getResources();
                    o4 = "id";
                    arg1 = ((api.android.content.Context) arg1).getPackageName();
                    iA1 = ((api.android.content.res.Resources) o3).getIdentifier(o0, o4, arg1);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).DEBUG_DESKTOP;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.java.lang.System.out;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "id getMap res = ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(iA1);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.PrintStream) o0).println(o3);
                    block = 4; continue;
                case 3:
                    iA1 = i2;
                case 4:
                    if (iA1 != i2) { block = 8; continue; }
                case 5:
                    i0 = ((api.java.lang.String) arg2).length();
                    if (i0 <= i1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.String) arg2).substring(i1);
                    iA1 = api.java.lang.Integer.parseInt(arg1);
                    block = 8; continue;
                case 7:
                    arg2 = "MotionScene";
                    o0 = "error in parsing id";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg2, o0);
                case 8:
                    return iA1;
            }
        }
    }

    /** getIndex(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)I */
    public static int getIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$300(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 6; continue; }
                case 3:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$300(o2);
                    if (i2 != iA1) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 6:
                    return i0;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The transition must have an id";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getLine(Landroid/content/Context;ILorg/xmlpull/v1/XmlPullParser;)Ljava/lang/String; */
    public static Object getLine(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ".(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg1 = api.androidx.constraintlayout.motion.widget.Debug.getName(arg1, arg2);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ".xml:";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        iA0 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getLineNumber();
        ((api.java.lang.StringBuilder) o0).append(iA0);
        arg1 = ") \"";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.org.xmlpull.v1.XmlPullParser) arg3).getName();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "\"";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** getRealID(I)I */
    public static int getRealID(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mStateSet;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = -1;
                    i0 = ((api.androidx.constraintlayout.widget.StateSet) o0).stateGetConstraintID(arg1, i1, i1);
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    return arg1;
            }
        }
    }

    /** hasCycleDependency(I)Z */
    public static int hasCycleDependency(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDeriveMap;
                    i0 = ((api.android.util.SparseIntArray) o0).get(arg1);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDeriveMap;
                    i1 = ((api.android.util.SparseIntArray) o1).size();
                case 1:
                    if (i0 <= 0) { block = 7; continue; }
                case 2:
                    i2 = 1;
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i3 = i1 + -1;
                    if (i1 >= 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDeriveMap;
                    i0 = ((api.android.util.SparseIntArray) o1).get(i0);
                    i1 = i3;
                    block = 1; continue;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** isProcessingTouch()Z */
    public static int isProcessingTouch(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mVelocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** load(Landroid/content/Context;I)V */
    public static void load(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getXml(arg2);
                case 1:
                    try {
                        i1 = ((api.org.xmlpull.v1.XmlPullParser) o0).getEventType();
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i3 = 1;
                        if (i1 == i3) { block = 63; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        if (i1 == 0) { block = 58; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i4 = 2;
                        if (i1 == i4) { block = 6; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.org.xmlpull.v1.XmlPullParser) o0).getName();
                        i5 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).DEBUG_DESKTOP;
                        if (i5 == 0) { block = 10; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o5 = api.java.lang.System.out;
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        o7 = "parsing = ";
                        ((api.java.lang.StringBuilder) o6).append(o7);
                        ((api.java.lang.StringBuilder) o6).append(o1);
                        o6 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.java.io.PrintStream) o5).println(o6);
                        block = 10; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 61; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 62; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.java.lang.String) o1).$hashCode();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    o6 = "MotionScene";
                    i7 = -1;
                    switch (i5) {
                        case -1349929691: block = 31; continue;
                        case -1239391468: block = 29; continue;
                        case -687739768: block = 27; continue;
                        case 61998586: block = 25; continue;
                        case 269306229: block = 23; continue;
                        case 312750793: block = 21; continue;
                        case 327855227: block = 19; continue;
                        case 793277014: block = 17; continue;
                        case 1382829617: block = 15; continue;
                        case 1942574248: block = 13; continue;
                    }
                case 12:
                    block = 33; continue;
                case 13:
                    try {
                        o3 = "include";
                        i1 = ((api.java.lang.String) o1).$equals(o3);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        i3 = 6;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o3 = "StateSet";
                        i1 = ((api.java.lang.String) o1).$equals(o3);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        i3 = 4;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        i1 = ((api.java.lang.String) o1).$equals(o6);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        i3 = 0;
                        o3 = null;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        o3 = "OnSwipe";
                        i1 = ((api.java.lang.String) o1).$equals(o3);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        i3 = i4;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        o3 = "OnClick";
                        i1 = ((api.java.lang.String) o1).$equals(o3);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        i3 = 3;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        o4 = "Transition";
                        i1 = ((api.java.lang.String) o1).$equals(o4);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        o3 = "ViewTransition";
                        i1 = ((api.java.lang.String) o1).$equals(o3);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        i3 = 9;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        o3 = "Include";
                        i1 = ((api.java.lang.String) o1).$equals(o3);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        i3 = 7;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    try {
                        o3 = "KeyFrameSet";
                        i1 = ((api.java.lang.String) o1).$equals(o3);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 30:
                    try {
                        i3 = 8;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 31:
                    try {
                        o3 = "ConstraintSet";
                        i1 = ((api.java.lang.String) o1).$equals(o3);
                        if (i1 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 32:
                    try {
                        i3 = 5;
                        block = 34; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 33:
                    try {
                        i3 = i7;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 34:
                    try {
                        switch (i3) {
                            case 0: block = 57; continue;
                            case 1: block = 48; continue;
                            case 2: block = 44; continue;
                            case 3: block = 42; continue;
                            case 4: block = 41; continue;
                            case 5: block = 40; continue;
                            case 6: block = 39; continue;
                            case 7: block = 39; continue;
                            case 8: block = 37; continue;
                            case 9: block = 36; continue;
                        }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 35:
                    try {
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 36:
                    try {
                        o1 = api.androidx.constraintlayout.motion.widget.ViewTransition.$allocate();
                        ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).$init(arg1, o0);
                        o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mViewTransitionController;
                        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o3).add(o1);
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 37:
                    try {
                        o1 = api.androidx.constraintlayout.motion.widget.KeyFrames.$allocate();
                        ((api.androidx.constraintlayout.motion.widget.KeyFrames) o1).$init(arg1, o0);
                        if (o2 == null) { block = 59; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 38:
                    try {
                        o3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1400(o2);
                        ((api.java.util.ArrayList) o3).add(o1);
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 39:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).parseInclude(arg1, o0);
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 40:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).parseConstraintSet(arg1, o0);
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 41:
                    try {
                        o1 = api.androidx.constraintlayout.widget.StateSet.$allocate();
                        ((api.androidx.constraintlayout.widget.StateSet) o1).$init(arg1, o0);
                        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mStateSet = o1;
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 42:
                    try {
                        if (o2 == null) { block = 59; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 43:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o2).addOnClick(arg1, o0);
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 44:
                    try {
                        if (o2 != null) { block = 46; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 45:
                    try {
                        o1 = ((api.android.content.Context) arg1).getResources();
                        o1 = ((api.android.content.res.Resources) o1).getResourceEntryName(arg2);
                        i3 = ((api.org.xmlpull.v1.XmlPullParser) o0).getLineNumber();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = " OnSwipe (";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        o1 = ".xml:";
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        ((api.java.lang.StringBuilder) o4).append(i3);
                        o1 = ")";
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o4).$toString();
                        api.android.util.Log.v(o6, o1);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 46:
                    try {
                        if (o2 == null) { block = 59; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 47:
                    try {
                        o1 = api.androidx.constraintlayout.motion.widget.TouchResponse.$allocate();
                        o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                        ((api.androidx.constraintlayout.motion.widget.TouchResponse) o1).$init(arg1, o3, o0);
                        api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$202(o2, o1);
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 48:
                    try {
                        o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                        o2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.$allocate();
                        ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o2).$init(self, arg1, o0);
                        ((api.java.util.ArrayList) o1).add(o2);
                        o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                        if (o1 != null) { block = 52; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 49:
                    try {
                        i1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1300(o2);
                        if (i1 != 0) { block = 52; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 50:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition = o2;
                        o1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o2);
                        if (o1 == null) { block = 52; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 51:
                    try {
                        o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                        o1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o1);
                        i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mRtl;
                        ((api.androidx.constraintlayout.motion.widget.TouchResponse) o1).setRTL(i3);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 52:
                    try {
                        i1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1300(o2);
                        if (i1 == 0) { block = 59; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 53:
                    try {
                        i1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o2);
                        if (i1 != i7) { block = 55; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 54:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultTransition = o2;
                        block = 56; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 55:
                    try {
                        o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mAbstractTransitionList;
                        ((api.java.util.ArrayList) o1).add(o2);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 56:
                    try {
                        o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                        ((api.java.util.ArrayList) o1).remove(o2);
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 57:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).parseMotionSceneTags(arg1, o0);
                        block = 59; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 58:
                    try {
                        ((api.org.xmlpull.v1.XmlPullParser) o0).getName();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 59:
                    try {
                        i1 = ((api.org.xmlpull.v1.XmlPullParser) o0).next();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 60:
                    block = 2; continue;
                case 61:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 63; continue;
                case 62:
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).printStackTrace();
                case 63:
                    return;
            }
        }
    }

    /** parseConstraintSet(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)I */
    public static int parseConstraintSet(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).$init();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).setForceId(i1);
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getAttributeCount();
                    i3 = -1;
                    i4 = i1;
                    i5 = i3;
                    i6 = i5;
                case 1:
                    i7 = 1;
                    if (i4 >= i2) { block = 20; continue; }
                case 2:
                    o8 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getAttributeName(i4);
                    o9 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getAttributeValue(i4);
                    i10 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).DEBUG_DESKTOP;
                    if (i10 == 0) { block = 4; continue; }
                case 3:
                    o10 = api.java.lang.System.out;
                    o11 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o11).$init();
                    o12 = "id string = ";
                    ((api.java.lang.StringBuilder) o11).append(o12);
                    ((api.java.lang.StringBuilder) o11).append(o9);
                    o11 = ((api.java.lang.StringBuilder) o11).$toString();
                    ((api.java.io.PrintStream) o10).println(o11);
                case 4:
                    ((api.java.lang.String) o8).$hashCode();
                    i10 = ((api.java.lang.String) o8).$hashCode();
                    switch (i10) {
                        case -1995929160: block = 11; continue;
                        case -1496482599: block = 9; continue;
                        case 3355: block = 6; continue;
                    }
                case 5:
                    i7 = i3;
                    block = 14; continue;
                case 6:
                    o7 = "id";
                    i7 = ((api.java.lang.String) o8).$equals(o7);
                    if (i7 != 0) { block = 8; continue; }
                case 7:
                    block = 5; continue;
                case 8:
                    i7 = 2;
                    block = 14; continue;
                case 9:
                    o10 = "deriveConstraintsFrom";
                    i8 = ((api.java.lang.String) o8).$equals(o10);
                    if (i8 != 0) { block = 14; continue; }
                case 10:
                    block = 5; continue;
                case 11:
                    o7 = "ConstraintRotate";
                    i7 = ((api.java.lang.String) o8).$equals(o7);
                    if (i7 != 0) { block = 13; continue; }
                case 12:
                    block = 5; continue;
                case 13:
                    i7 = i1;
                case 14:
                    switch (i7) {
                        case 0: block = 18; continue;
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                    }
                case 15:
                    block = 19; continue;
                case 16:
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).getId(arg1, o9);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetIdMap;
                    o8 = api.androidx.constraintlayout.motion.widget.MotionScene.stripID(o9);
                    o9 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.HashMap) o7).put(o8, o9);
                    o7 = api.androidx.constraintlayout.motion.widget.Debug.getName(arg1, i5);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).mIdString = o7;
                    block = 19; continue;
                case 17:
                    i6 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).getId(arg1, o9);
                    block = 19; continue;
                case 18:
                    i7 = api.java.lang.Integer.parseInt(o9);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).mRotate = i7;
                case 19:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 20:
                    if (i5 == i3) { block = 26; continue; }
                case 21:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mDebugPath;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).setValidateOnParse(i7);
                case 23:
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).load(arg1, arg2);
                    if (i6 == i3) { block = 25; continue; }
                case 24:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDeriveMap;
                    ((api.android.util.SparseIntArray) arg1).put(i5, i6);
                case 25:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    ((api.android.util.SparseArray) arg1).put(i5, o0);
                case 26:
                    return i5;
            }
        }
    }

    /** parseInclude(Landroid/content/Context;I)I */
    public static int parseInclude(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getResources();
                    oA2 = ((api.android.content.res.Resources) o0).getXml(arg2);
                case 1:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getEventType();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        if (i0 == i1) { block = 12; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getName();
                        i2 = 2;
                        if (i2 != i0) { block = 8; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o0 = "ConstraintSet";
                        i0 = ((api.java.lang.String) o0).$equals(o1);
                        if (i0 == 0) { block = 8; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).parseConstraintSet(arg1, oA2);
                        return iA1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) oA2).next();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    block = 2; continue;
                case 10:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 12; continue;
                case 11:
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).printStackTrace();
                case 12:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** parseInclude(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void parseInclude$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.android.util.Xml.asAttributeSet(arg2);
                    o0 = api.androidx.constraintlayout.widget.R$styleable.include;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    i0 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((api.android.content.res.TypedArray) arg2).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.include_constraintSet;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    i3 = -1;
                    i2 = ((api.android.content.res.TypedArray) arg2).getResourceId(i2, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).parseInclude(arg1, i2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
            }
        }
    }

    /** parseMotionSceneTags(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void parseMotionSceneTags(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.android.util.Xml.asAttributeSet(arg2);
                    o0 = api.androidx.constraintlayout.widget.R$styleable.MotionScene;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= iA2) { block = 8; continue; }
                case 2:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionScene_defaultDuration;
                    if (i2 != i3) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultDuration;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultDuration = i2;
                    i3 = 8;
                    if (i2 >= i3) { block = 7; continue; }
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultDuration = i3;
                    block = 7; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionScene_layoutDuringTransition;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i2 = ((api.android.content.res.TypedArray) arg1).getInteger(i2, i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLayoutDuringTransition = i2;
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** readConstraintChain(ILandroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void readConstraintChain(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    o0 = ((api.android.util.SparseArray) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintSet.class);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet) o0).mIdString;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).derivedState = o1;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDeriveMap;
                    arg1 = ((api.android.util.SparseIntArray) o1).get(arg1);
                    if (arg1 <= 0) { block = 4; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).readConstraintChain(arg1, arg2);
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    arg2 = ((api.android.util.SparseArray) arg2).get(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.constraintlayout.widget.ConstraintSet.class);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "ERROR! invalid deriveConstraintsFrom: @id/";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    o0 = ((api.android.view.View) o0).getContext();
                    oA1 = api.androidx.constraintlayout.motion.widget.Debug.getName(o0, arg1);
                    ((api.java.lang.StringBuilder) arg2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = "MotionScene";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg2, oA1);
                    return;
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet) o0).derivedState;
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    o1 = "/";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).derivedState;
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).derivedState = oA1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).readFallback(arg2);
                    block = 5; continue;
                case 4:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet) o0).derivedState;
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    o1 = "  layout";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).derivedState = oA1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).readFallback$2(arg2);
                case 5:
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).applyDeltaFrom(o0);
                    return;
            }
        }
    }

    /** stripID(Ljava/lang/String;)Ljava/lang/String; */
    public static Object stripID(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    return arg1;
                case 2:
                    i0 = 47;
                    i0 = ((api.java.lang.String) arg1).indexOf(i0);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    return arg1;
            }
        }
    }

    /** addOnClickListeners(Landroidx/constraintlayout/motion/widget/MotionLayout;I)V */
    public static void addOnClickListeners(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    o2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$400(o1);
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i2 <= 0) { block = 1; continue; }
                case 3:
                    o1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$400(o1);
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o2).removeOnClickListeners(arg1);
                    block = 4; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mAbstractTransitionList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    o2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$400(o1);
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i2 <= 0) { block = 7; continue; }
                case 9:
                    o1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$400(o1);
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o2).removeOnClickListeners(arg1);
                    block = 10; continue;
                case 12:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 13:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 14:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    o2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$400(o1);
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i2 <= 0) { block = 13; continue; }
                case 15:
                    o2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$400(o1);
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 16:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 17:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o3).addOnClickListeners(arg1, arg2, o1);
                    block = 16; continue;
                case 18:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mAbstractTransitionList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 19:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 24; continue; }
                case 20:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    o2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$400(o1);
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i2 <= 0) { block = 19; continue; }
                case 21:
                    o2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$400(o1);
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 22:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 23:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick) o3).addOnClickListeners(arg1, arg2, o1);
                    block = 22; continue;
                case 24:
                    return;
            }
        }
    }

    /** addTransition(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)V */
    public static void addTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).getIndex(arg1);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    ((api.java.util.ArrayList) o1).set(i0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** applyViewTransition(ILandroidx/constraintlayout/motion/widget/MotionController;)Z */
    public static int applyViewTransition(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mViewTransitionController;
        arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).applyViewTransition(arg1, arg2);
        return arg1;
    }

    /** autoTransition(Landroidx/constraintlayout/motion/widget/MotionLayout;I)Z */
    public static int autoTransition(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).isProcessingTouch();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDisableAutoTransition;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 25; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$600(o2);
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    block = 5; continue;
                case 8:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    i4 = 2;
                    if (o3 != o2) { block = 11; continue; }
                case 9:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o3).isTransitionFlag(i4);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 5; continue;
                case 11:
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o2);
                    i5 = 1;
                    if (arg2 != i3) { block = 18; continue; }
                case 12:
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$600(o2);
                    i6 = 4;
                    if (i3 == i6) { block = 14; continue; }
                case 13:
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$600(o2);
                    if (i3 != i4) { block = 18; continue; }
                case 14:
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(oA2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setTransition(o2);
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$600(o2);
                    if (i0 != i6) { block = 16; continue; }
                case 15:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).transitionToEnd();
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(oA2);
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(oA2);
                    block = 17; continue;
                case 16:
                    i0 = 0x3f800000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setProgress(Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).evaluate(i5);
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(o0);
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(oA2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).onNewStateAttachHandlers();
                case 17:
                    return i5;
                case 18:
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o2);
                    if (arg2 != i3) { block = 5; continue; }
                case 19:
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$600(o2);
                    i4 = 3;
                    if (i3 == i4) { block = 21; continue; }
                case 20:
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$600(o2);
                    if (i3 != i5) { block = 5; continue; }
                case 21:
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(oA2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setTransition(o2);
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$600(o2);
                    if (i0 != i4) { block = 23; continue; }
                case 22:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).transitionToStart();
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(oA2);
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(oA2);
                    block = 24; continue;
                case 23:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setProgress(Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).evaluate(i5);
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(o0);
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setState(oA2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).onNewStateAttachHandlers();
                case 24:
                    return i5;
                case 25:
                    return i1;
            }
        }
    }

    /** bestTransitionFor(IFFLandroid/view/MotionEvent;)Landroidx/constraintlayout/motion/widget/MotionScene$Transition; */
    public static Object bestTransitionFor(Object self, int arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l9 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg1;
                    i2 = bits2;
                    i3 = bits3;
                    i4 = -1;
                    if (i1 == i4) { block = 24; continue; }
                case 1:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).getTransitionsWithState(arg1);
                    o5 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o5).$init();
                    o4 = ((api.java.util.List) o4).iterator();
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                case 2:
                    i8 = ((api.java.util.Iterator) o4).hasNext();
                    if (i8 == 0) { block = 23; continue; }
                case 3:
                    o8 = ((api.java.util.Iterator) o4).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i9 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$500(o8);
                    if (i9 == 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    o9 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o8);
                    if (o9 == null) { block = 2; continue; }
                case 6:
                    o9 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o8);
                    i10 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mRtl;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o9).setRTL(i10);
                    o9 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o8);
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mMotionLayout;
                    o9 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o9).getTouchRegion(o10, o5);
                    if (o9 == null) { block = 10; continue; }
                case 7:
                    if (arg4 == null) { block = 10; continue; }
                case 8:
                    i10 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg4).getX());
                    i11 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg4).getY());
                    i9 = ((api.android.graphics.RectF) o9).contains(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    if (i9 != 0) { block = 10; continue; }
                case 9:
                    block = 2; continue;
                case 10:
                    o9 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o8);
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mMotionLayout;
                    o9 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o9).getLimitBoundsTo(o10, o5);
                    if (o9 == null) { block = 14; continue; }
                case 11:
                    if (arg4 == null) { block = 14; continue; }
                case 12:
                    i10 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg4).getX());
                    i11 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg4).getY());
                    i9 = ((api.android.graphics.RectF) o9).contains(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    if (i9 != 0) { block = 14; continue; }
                case 13:
                    block = 2; continue;
                case 14:
                    o9 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o8);
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o9).dot(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)));
                    o10 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o8);
                    i10 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o10).mIsRotateMode;
                    if (i10 == 0) { block = 17; continue; }
                case 15:
                    if (arg4 == null) { block = 17; continue; }
                case 16:
                    i9 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg4).getX());
                    o10 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o8);
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o10).mRotateCenterX);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i10));
                    i10 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg4).getY());
                    o11 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o8);
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o11).mRotateCenterY);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i11));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i9));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i10));
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l12), Double.longBitsToDouble(l14)));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l13), Double.longBitsToDouble(l9)));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l9));
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i10 = 0x41200000;
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i10));
                case 17:
                    i10 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o8);
                    if (i10 != i1) { block = 20; continue; }
                case 18:
                    i10 = -1082130432;
                case 19:
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i10));
                    block = 21; continue;
                case 20:
                    i10 = 0x3f8ccccd;
                    block = 19; continue;
                case 21:
                    i10 = bridge.Runtime.cmpl(Float.intBitsToFloat(i9), Float.intBitsToFloat(i6));
                    if (i10 <= 0) { block = 2; continue; }
                case 22:
                    o7 = o8;
                    i6 = i9;
                    block = 2; continue;
                case 23:
                    return o7;
                case 24:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mCurrentTransition;
                    return o1;
            }
        }
    }

    /** disableAutoTransition(Z)V */
    public static void disableAutoTransition(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDisableAutoTransition = arg1;
        return;
    }

    /** enableViewTransition(IZ)V */
    public static void enableViewTransition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mViewTransitionController;
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).enableViewTransition(arg1, arg2);
        return;
    }

    /** gatPathMotionArc()I */
    public static int gatPathMotionArc(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1900(o0);
                    block = 3; continue;
                case 2:
                    i0 = -1;
                case 3:
                    return i0;
            }
        }
    }

    /** getAutoCompleteMode()I */
    public static int getAutoCompleteMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getAutoCompleteMode();
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** getConstraintSet(I)Landroidx/constraintlayout/widget/ConstraintSet; */
    public static Object getConstraintSet(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        i0 = -1;
        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).getConstraintSet(arg1, i0, i0);
        return oA1;
    }

    /** getConstraintSet(III)Landroidx/constraintlayout/widget/ConstraintSet; */
    public static Object getConstraintSet$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).DEBUG_DESKTOP;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.System.out;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "id ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "size ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    i2 = ((api.android.util.SparseArray) o2).size();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mStateSet;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    arg2 = ((api.androidx.constraintlayout.widget.StateSet) o0).stateGetConstraintID(arg1, arg2, arg3);
                    arg3 = -1;
                    if (arg2 == arg3) { block = 5; continue; }
                case 4:
                    arg1 = arg2;
                case 5:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    oA2 = ((api.android.util.SparseArray) oA2).get(arg1);
                    if (oA2 != null) { block = 7; continue; }
                case 6:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "Warning could not find ConstraintSet id/";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    oA3 = ((api.android.view.View) oA3).getContext();
                    oA1 = api.androidx.constraintlayout.motion.widget.Debug.getName(oA3, arg1);
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = " In MotionScene";
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "MotionScene";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA2, oA1);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    arg2 = 0;
                    oA2 = null;
                    arg2 = ((api.android.util.SparseArray) oA1).keyAt(arg2);
                    oA1 = ((api.android.util.SparseArray) oA1).get(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.ConstraintSet.class);
                    return oA1;
                case 7:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    oA1 = ((api.android.util.SparseArray) oA2).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.ConstraintSet.class);
                    return oA1;
            }
        }
    }

    /** getConstraintSet(Landroid/content/Context;Ljava/lang/String;)Landroidx/constraintlayout/widget/ConstraintSet; */
    public static Object getConstraintSet$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).DEBUG_DESKTOP;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.System.out;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "id ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "size ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    i2 = ((api.android.util.SparseArray) o2).size();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    i1 = ((api.android.util.SparseArray) o1).size();
                    if (i0 >= i1) { block = 9; continue; }
                case 4:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    i1 = ((api.android.util.SparseArray) o1).keyAt(i0);
                    o2 = ((api.android.content.Context) arg1).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getResourceName(i1);
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).DEBUG_DESKTOP;
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = api.java.lang.System.out;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Id for <";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o5 = "> is <";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o5 = "> looking for <";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(arg2);
                    o5 = ">";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.io.PrintStream) o3).println(o4);
                case 6:
                    i2 = ((api.java.lang.String) arg2).$equals(o2);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    arg1 = ((api.android.util.SparseArray) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintSet.class);
                    return arg1;
                case 8:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getConstraintSetIds()[I */
    public static Object getConstraintSetIds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    i0 = ((api.android.util.SparseArray) o0).size();
                    o1 = new int[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    i3 = ((api.android.util.SparseArray) o3).keyAt(i2);
                    ((int[]) o1)[i2] = i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** getDefinedTransitions()Ljava/util/ArrayList; */
    public static Object getDefinedTransitions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
        return o0;
    }

    /** getDuration()I */
    public static int getDuration(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1800(o0);
                    return i0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultDuration;
                    return i0;
            }
        }
    }

    /** getEndId()I */
    public static int getEndId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o0);
                    return i0;
            }
        }
    }

    /** getInterpolator()Landroid/view/animation/Interpolator; */
    public static Object getInterpolator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1500(o0);
                    i1 = -2;
                    if (i0 == i1) { block = 16; continue; }
                case 1:
                    i1 = -1;
                    if (i0 == i1) { block = 15; continue; }
                case 2:
                    if (i0 == 0) { block = 14; continue; }
                case 3:
                    i1 = 1;
                    if (i0 == i1) { block = 13; continue; }
                case 4:
                    i1 = 2;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 4;
                    if (i0 == i1) { block = 11; continue; }
                case 6:
                    i1 = 5;
                    if (i0 == i1) { block = 10; continue; }
                case 7:
                    i1 = 6;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 9:
                    o0 = api.android.view.animation.AnticipateInterpolator.$allocate();
                    ((api.android.view.animation.AnticipateInterpolator) o0).$init();
                    return o0;
                case 10:
                    o0 = api.android.view.animation.OvershootInterpolator.$allocate();
                    ((api.android.view.animation.OvershootInterpolator) o0).$init();
                    return o0;
                case 11:
                    o0 = api.android.view.animation.BounceInterpolator.$allocate();
                    ((api.android.view.animation.BounceInterpolator) o0).$init();
                    return o0;
                case 12:
                    o0 = api.android.view.animation.DecelerateInterpolator.$allocate();
                    ((api.android.view.animation.DecelerateInterpolator) o0).$init();
                    return o0;
                case 13:
                    o0 = api.android.view.animation.AccelerateInterpolator.$allocate();
                    ((api.android.view.animation.AccelerateInterpolator) o0).$init();
                    return o0;
                case 14:
                    o0 = api.android.view.animation.AccelerateDecelerateInterpolator.$allocate();
                    ((api.android.view.animation.AccelerateDecelerateInterpolator) o0).$init();
                    return o0;
                case 15:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1600(o0);
                    o0 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(o0);
                    o1 = api.androidx.constraintlayout.motion.widget.MotionScene$1.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$1) o1).$init(self, o0);
                    return o1;
                case 16:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    i1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1700(o1);
                    o0 = api.android.view.animation.AnimationUtils.loadInterpolator(o0, i1);
                    return o0;
            }
        }
    }

    /** getKeyFrame(Landroid/content/Context;III)Landroidx/constraintlayout/motion/widget/Key; */
    public static Object getKeyFrame(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1400(arg1);
                    arg1 = ((api.java.util.ArrayList) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.KeyFrames.class);
                    o2 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) o1).getKeys();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o3).intValue();
                    if (arg3 != i4) { block = 5; continue; }
                case 7:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    o3 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) o1).getKeyFramesForView(i3);
                    o3 = ((api.java.util.ArrayList) o3).iterator();
                case 8:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 9:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.Key.class);
                    i5 = ((api.androidx.constraintlayout.motion.widget.Key) o4).mFramePosition;
                    if (i5 != arg4) { block = 8; continue; }
                case 10:
                    i5 = ((api.androidx.constraintlayout.motion.widget.Key) o4).mType;
                    if (i5 != arg2) { block = 8; continue; }
                case 11:
                    return o4;
                case 12:
                    return o0;
            }
        }
    }

    /** getKeyFrames(Landroidx/constraintlayout/motion/widget/MotionController;)V */
    public static void getKeyFrames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultTransition;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1400(o0);
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.KeyFrames.class);
                    ((api.androidx.constraintlayout.motion.widget.KeyFrames) o1).addFrames(arg1);
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1400(o0);
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.KeyFrames.class);
                    ((api.androidx.constraintlayout.motion.widget.KeyFrames) o1).addFrames(arg1);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** getMaxAcceleration()F */
    public static float getMaxAcceleration(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getMaxAcceleration());
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getMaxVelocity()F */
    public static float getMaxVelocity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getMaxVelocity());
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getMoveWhenScrollAtTop()Z */
    public static int getMoveWhenScrollAtTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getMoveWhenScrollAtTop();
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** getPathPercent(Landroid/view/View;I)F */
    public static float getPathPercent(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return Float.intBitsToFloat(iA1);
    }

    /** getProgressDirection(FF)F */
    public static float getProgressDirection(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getProgressDirection(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2)));
                    return Float.intBitsToFloat(bits1);
                case 3:
                    bits1 = 0;
                    oA1 = null;
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** getSpringBoundary()I */
    public static int getSpringBoundary(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getSpringBoundary();
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** getSpringDamping()F */
    public static float getSpringDamping(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getSpringDamping());
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getSpringMass()F */
    public static float getSpringMass(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getSpringMass());
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getSpringStiffiness()F */
    public static float getSpringStiffiness(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getSpringStiffness());
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getSpringStopThreshold()F */
    public static float getSpringStopThreshold(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getSpringStopThreshold());
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getStaggered()F */
    public static float getStaggered(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$2000(o0));
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getStartId()I */
    public static int getStartId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    i0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o0);
                    return i0;
            }
        }
    }

    /** getTransitionById(I)Landroidx/constraintlayout/motion/widget/MotionScene$Transition; */
    public static Object getTransitionById(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$300(o1);
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getTransitionDirection(I)I */
    public static int getTransitionDirection(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o1);
                    if (i1 != arg1) { block = 1; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 4:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** getTransitionsWithState(I)Ljava/util/List; */
    public static Object getTransitionsWithState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).getRealID(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o2);
                    if (i3 == arg1) { block = 4; continue; }
                case 3:
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o2);
                    if (i3 != arg1) { block = 1; continue; }
                case 4:
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** hasKeyFramePosition(Landroid/view/View;I)Z */
    public static int hasKeyFramePosition(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1400(o0);
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.KeyFrames.class);
                    i3 = ((api.android.view.View) arg1).getId();
                    o2 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) o2).getKeyFramesForView(i3);
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.Key.class);
                    i3 = ((api.androidx.constraintlayout.motion.widget.Key) o3).mFramePosition;
                    if (i3 != arg2) { block = 5; continue; }
                case 7:
                    iA1 = 1;
                    return iA1;
                case 8:
                    return i1;
            }
        }
    }

    /** isViewTransitionEnabled(I)Z */
    public static int isViewTransitionEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mViewTransitionController;
        arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).isViewTransitionEnabled(arg1);
        return arg1;
    }

    /** lookUpConstraintId(Ljava/lang/String;)I */
    public static int lookUpConstraintId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetIdMap;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    return iA1;
            }
        }
    }

    /** lookUpConstraintName(I)Ljava/lang/String; */
    public static Object lookUpConstraintName(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetIdMap;
                    o0 = ((api.java.util.HashMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 != arg1) { block = 1; continue; }
                case 5:
                    oA1 = ((api.java.util.Map$Entry) o1).getKey();
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
                    return oA1;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        return;
    }

    /** processScrollMove(FF)V */
    public static void processScrollMove(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).scrollMove(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                case 3:
                    return;
            }
        }
    }

    /** processScrollUp(FF)V */
    public static void processScrollUp(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).scrollUp(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                case 3:
                    return;
            }
        }
    }

    /** processTouchEvent(Landroid/view/MotionEvent;ILandroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void processTouchEvent(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA3 = 0;
        long l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mVelocityTracker;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).obtainVelocityTracker();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mVelocityTracker = o1;
                case 2:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mVelocityTracker;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) o1).addMovement(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    i3 = 1;
                    if (arg2 == i2) { block = 27; continue; }
                case 3:
                    i4 = ((api.android.view.MotionEvent) arg1).getAction();
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 17; continue; }
                case 4:
                    i6 = 2;
                    if (i4 == i6) { block = 6; continue; }
                case 5:
                    block = 27; continue;
                case 6:
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mIgnoreTouch;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 27; continue;
                case 8:
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchY);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchX);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i7));
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l9 = 0L;
                    i7 = bridge.Runtime.cmpl(Double.longBitsToDouble(l7), Double.longBitsToDouble(l9));
                    if (i7 != 0) { block = 10; continue; }
                case 9:
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    i7 = bridge.Runtime.cmpl(Double.longBitsToDouble(l7), Double.longBitsToDouble(l9));
                    if (i7 == 0) { block = 11; continue; }
                case 10:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown;
                    if (o7 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).bestTransitionFor(arg2, Float.intBitsToFloat(i6), Float.intBitsToFloat(i4), o7);
                    if (o4 == null) { block = 27; continue; }
                case 13:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg3).setTransition(o4);
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o4 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o4);
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o4).getTouchRegion(o6, o0);
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown;
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o4).getX());
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown;
                    i6 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o6).getY());
                    i0 = ((api.android.graphics.RectF) o0).contains(Float.intBitsToFloat(i4), Float.intBitsToFloat(i6));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    i5 = i3;
                case 16:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionOutsideRegion = i5;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchX);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchY);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).setUpTouchEvent(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    block = 27; continue;
                case 17:
                    arg2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchX = Float.intBitsToFloat(arg2);
                    arg2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchY = Float.intBitsToFloat(arg2);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown = arg1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mIgnoreTouch = i5;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(arg1);
                    if (arg1 == null) { block = 26; continue; }
                case 18:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(arg1);
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) arg1).getLimitBoundsTo(oA2, o0);
                    if (arg1 == null) { block = 21; continue; }
                case 19:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown;
                    arg2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) oA2).getX());
                    arg3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown;
                    iA3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    iA1 = ((api.android.graphics.RectF) arg1).contains(Float.intBitsToFloat(arg2), Float.intBitsToFloat(iA3));
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown = o1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mIgnoreTouch = i3;
                    return;
                case 21:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(arg1);
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) arg1).getTouchRegion(oA2, o0);
                    if (arg1 == null) { block = 24; continue; }
                case 22:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown;
                    arg2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) oA2).getX());
                    arg3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchDown;
                    iA3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    iA1 = ((api.android.graphics.RectF) arg1).contains(Float.intBitsToFloat(arg2), Float.intBitsToFloat(iA3));
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionOutsideRegion = i3;
                    block = 25; continue;
                case 24:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionOutsideRegion = i5;
                case 25:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(arg1);
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchX);
                    iA3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchY);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) arg1).setDown(Float.intBitsToFloat(arg2), Float.intBitsToFloat(iA3));
                case 26:
                    return;
                case 27:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mIgnoreTouch;
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    return;
                case 29:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 33; continue; }
                case 30:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionOutsideRegion;
                    if (i0 != 0) { block = 33; continue; }
                case 32:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mVelocityTracker;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).processTouchEvent(arg1, o4, arg2, self);
                case 33:
                    arg2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchX = Float.intBitsToFloat(arg2);
                    arg2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mLastTouchY = Float.intBitsToFloat(arg2);
                    iA1 = ((api.android.view.MotionEvent) arg1).getAction();
                    if (iA1 != i3) { block = 37; continue; }
                case 34:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mVelocityTracker;
                    if (arg1 == null) { block = 37; continue; }
                case 35:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg1).recycle();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mVelocityTracker = o1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg3).mCurrentState;
                    if (iA1 == i2) { block = 37; continue; }
                case 36:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).autoTransition(arg3, iA1);
                case 37:
                    return;
            }
        }
    }

    /** readFallback(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void readFallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    i1 = ((api.android.util.SparseArray) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
                    i1 = ((api.android.util.SparseArray) o1).keyAt(i0);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).hasCycleDependency(i1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "MotionScene";
                    o0 = "Cannot be derived from yourself";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, o0);
                    return;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).readConstraintChain(i1, arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** removeTransition(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)V */
    public static void removeTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).getIndex(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    ((api.java.util.ArrayList) o0).remove(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setConstraintSet(ILandroidx/constraintlayout/widget/ConstraintSet;)V */
    public static void setConstraintSet(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mConstraintSetMap;
        ((api.android.util.SparseArray) o0).put(arg1, arg2);
        return;
    }

    /** setDuration(I)V */
    public static void setDuration(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).setDuration(arg1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultDuration = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setKeyframe(Landroid/view/View;ILjava/lang/String;Ljava/lang/Object;)V */
    public static void setKeyframe(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$1400(o0);
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.KeyFrames.class);
                    i2 = ((api.android.view.View) arg1).getId();
                    o1 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) o1).getKeyFramesForView(i2);
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.Key.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.Key) o2).mFramePosition;
                    if (i2 != arg2) { block = 5; continue; }
                case 7:
                    if (arg4 == null) { block = 9; continue; }
                case 8:
                    o2 = arg4;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                case 9:
                    o2 = "app:PerpendicularPath_percent";
                    ((api.java.lang.String) arg3).equalsIgnoreCase(o2);
                    block = 5; continue;
                case 10:
                    return;
            }
        }
    }

    /** setRtl(Z)V */
    public static void setRtl(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mRtl = arg1;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    oA1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(oA1);
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    oA1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(oA1);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mRtl;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) oA1).setRTL(i0);
                case 3:
                    return;
            }
        }
    }

    /** setTransition(II)V */
    public static void setTransition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mStateSet;
                    i1 = -1;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.widget.StateSet) o0).stateGetConstraintID(arg1, i1, i1);
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = arg1;
                case 4:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mStateSet;
                    i2 = ((api.androidx.constraintlayout.widget.StateSet) o2).stateGetConstraintID(arg2, i1, i1);
                    if (i2 == i1) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i2 = arg2;
                    block = 8; continue;
                case 7:
                    i0 = arg1;
                    block = 6; continue;
                case 8:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o3 == null) { block = 12; continue; }
                case 9:
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o3);
                    if (i3 != arg2) { block = 12; continue; }
                case 10:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    i3 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o3);
                    if (i3 != arg1) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o3 = ((api.java.util.ArrayList) o3).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 22; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i5 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o4);
                    if (i5 != i2) { block = 16; continue; }
                case 15:
                    i5 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o4);
                    if (i5 == i0) { block = 18; continue; }
                case 16:
                    i5 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o4);
                    if (i5 != arg2) { block = 13; continue; }
                case 17:
                    i5 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$100(o4);
                    if (i5 != arg1) { block = 13; continue; }
                case 18:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition = o4;
                    if (o4 == null) { block = 21; continue; }
                case 19:
                    oA1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o4);
                    if (oA1 == null) { block = 21; continue; }
                case 20:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    oA1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(oA1);
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mRtl;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) oA1).setRTL(arg2);
                case 21:
                    return;
                case 22:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mDefaultTransition;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mAbstractTransitionList;
                    o3 = ((api.java.util.ArrayList) o3).iterator();
                case 23:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 26; continue; }
                case 24:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i5 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$000(o4);
                    if (i5 != arg2) { block = 23; continue; }
                case 25:
                    oA1 = o4;
                    block = 23; continue;
                case 26:
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) oA2).$init(self, oA1);
                    api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$102(oA2, i0);
                    api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$002(oA2, i2);
                    if (i0 == i1) { block = 28; continue; }
                case 27:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    ((api.java.util.ArrayList) oA1).add(oA2);
                case 28:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition = oA2;
                    return;
            }
        }
    }

    /** setTransition(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)V */
    public static void setTransition$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition = arg1;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(arg1);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mRtl;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) arg1).setRTL(i0);
                case 3:
                    return;
            }
        }
    }

    /** setupTouch()V */
    public static void setupTouch(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).setupTouch();
                case 3:
                    return;
            }
        }
    }

    /** supportTouch()Z */
    public static int supportTouch(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mTransitionList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    o1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o1);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mCurrentTransition;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.access$200(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    return i2;
            }
        }
    }

    /** validateLayout(Landroidx/constraintlayout/motion/widget/MotionLayout;)Z */
    public static int validateLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mMotionLayout;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mScene;
                    if (arg1 != self) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** viewTransition(I[Landroid/view/View;)V */
    public static void viewTransition(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) self).mViewTransitionController;
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).viewTransition(arg1, arg2);
        return;
    }
}
