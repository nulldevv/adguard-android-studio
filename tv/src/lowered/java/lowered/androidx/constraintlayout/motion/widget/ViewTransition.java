package lowered.androidx.constraintlayout.motion.widget;

/** ViewTransition.java (androidx.constraintlayout.motion.widget.ViewTransition) */
public final class ViewTransition {
    public static final int ANTICIPATE = 6;
    public static final int BOUNCE = 4;
    public static final String CONSTRAINT_OVERRIDE = "ConstraintOverride";
    public static final String CUSTOM_ATTRIBUTE = "CustomAttribute";
    public static final String CUSTOM_METHOD = "CustomMethod";
    public static final int EASE_IN = 1;
    public static final int EASE_IN_OUT = 0;
    public static final int EASE_OUT = 2;
    public static final int INTERPOLATOR_REFERENCE_ID = -2;
    public static final String KEY_FRAME_SET_TAG = "KeyFrameSet";
    public static final int LINEAR = 3;
    public static final int ONSTATE_ACTION_DOWN = 1;
    public static final int ONSTATE_ACTION_DOWN_UP = 3;
    public static final int ONSTATE_ACTION_UP = 2;
    public static final int ONSTATE_SHARED_VALUE_SET = 4;
    public static final int ONSTATE_SHARED_VALUE_UNSET = 5;
    public static final int OVERSHOOT = 5;
    public static final int SPLINE_STRING = -1;
    public static String TAG;
    public static final int UNSET = -1;
    public static final int VIEWTRANSITIONMODE_ALLSTATES = 1;
    public static final int VIEWTRANSITIONMODE_CURRENTSTATE = 0;
    public static final int VIEWTRANSITIONMODE_NOSTATE = 2;
    public static final String VIEW_TRANSITION_TAG = "ViewTransition";
    public int mClearsTag;
    /** Landroidx/constraintlayout/widget/ConstraintSet$Constraint; */
    public Object mConstraintDelta;
    /** Landroid/content/Context; */
    public Object mContext;
    public int mDefaultInterpolator;
    public int mDefaultInterpolatorID;
    public String mDefaultInterpolatorString;
    public boolean mDisabled;
    public int mDuration;
    public int mId;
    public int mIfTagNotSet;
    public int mIfTagSet;
    /** Landroidx/constraintlayout/motion/widget/KeyFrames; */
    public Object mKeyFrames;
    public int mOnStateTransition;
    public int mPathMotionArc;
    public int mSetsTag;
    public int mSharedValueCurrent;
    public int mSharedValueID;
    public int mSharedValueTarget;
    public int mTargetId;
    public String mTargetString;
    public int mUpDuration;
    public int mViewTransitionMode;
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object set;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mOnStateTransition = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDisabled = i1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mPathMotionArc = i1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDuration = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mUpDuration = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolator = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorString = o2;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorID = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSetsTag = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mClearsTag = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mIfTagSet = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mIfTagNotSet = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueTarget = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueID = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueCurrent = i0;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mContext = arg1;
                case 1:
                    try {
                        i2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getEventType();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    i3 = 1;
                    if (i2 == i3) { block = 37; continue; }
                case 3:
                    o4 = "ViewTransition";
                    i5 = 3;
                    i6 = 2;
                    if (i2 == i6) { block = 10; continue; }
                case 4:
                    if (i2 == i5) { block = 6; continue; }
                case 5:
                    block = 33; continue;
                case 6:
                    try {
                        o2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                        i2 = ((api.java.lang.String) o4).$equals(o2);
                        if (i2 == 0) { block = 33; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        return;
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
                        block = 35; continue;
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
                        block = 36; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                        i7 = ((api.java.lang.String) o2).$hashCode();
                        i8 = 4;
                        switch (i7) {
                            case -1962203927: block = 20; continue;
                            case -1239391468: block = 18; continue;
                            case 61998586: block = 16; continue;
                            case 366511058: block = 14; continue;
                            case 1791837707: block = 12; continue;
                        }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        block = 22; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o4 = "CustomAttribute";
                        i4 = ((api.java.lang.String) o2).$equals(o4);
                        if (i4 == 0) { block = 22; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        i4 = i5;
                        block = 23; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        o4 = "CustomMethod";
                        i4 = ((api.java.lang.String) o2).$equals(o4);
                        if (i4 == 0) { block = 22; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        i4 = i8;
                        block = 23; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        i4 = ((api.java.lang.String) o2).$equals(o4);
                        if (i4 == 0) { block = 22; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        i4 = i1;
                        block = 23; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        o4 = "KeyFrameSet";
                        i4 = ((api.java.lang.String) o2).$equals(o4);
                        if (i4 == 0) { block = 22; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        i4 = i3;
                        block = 23; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        o4 = "ConstraintOverride";
                        i4 = ((api.java.lang.String) o2).$equals(o4);
                        if (i4 == 0) { block = 22; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        i4 = i6;
                        block = 23; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        i4 = i0;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        if (i4 == 0) { block = 32; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        if (i4 == i3) { block = 31; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        if (i4 == i6) { block = 30; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        if (i4 == i5) { block = 29; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        if (i4 == i8) { block = 29; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        o3 = api.androidx.constraintlayout.motion.widget.ViewTransition.TAG;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = api.androidx.constraintlayout.motion.widget.Debug.getLoc();
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o5 = " unknown tag ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.d(o3, o2);
                        o2 = api.androidx.constraintlayout.motion.widget.ViewTransition.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ".xml:";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        i4 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getLineNumber();
                        ((api.java.lang.StringBuilder) o3).append(i4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o3);
                        block = 33; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    try {
                        o2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mConstraintDelta;
                        o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o2).mCustomConstraints;
                        api.androidx.constraintlayout.widget.ConstraintAttribute.parse(arg1, arg2, o2);
                        block = 33; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 30:
                    try {
                        o2 = api.androidx.constraintlayout.widget.ConstraintSet.buildDelta(arg1, arg2);
                        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mConstraintDelta = o2;
                        block = 33; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 31:
                    try {
                        o2 = api.androidx.constraintlayout.motion.widget.KeyFrames.$allocate();
                        ((api.androidx.constraintlayout.motion.widget.KeyFrames) o2).$init(arg1, arg2);
                        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mKeyFrames = o2;
                        block = 33; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 32:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).parseViewTransitionTags(arg1, arg2);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 33:
                    try {
                        i2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 34:
                    block = 2; continue;
                case 35:
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 37; continue;
                case 36:
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).printStackTrace();
                case 37:
                    return;
            }
        }
    }

    /** a(Landroidx/constraintlayout/motion/widget/ViewTransition;[Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.ViewTransition) arg1).lambda$applyTransition$0(arg2);
        return;
    }

    /** lambda$applyTransition$0([Landroid/view/View;)V */
    public static void lambda$applyTransition$0(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSetsTag;
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    if (i0 == i2) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i1;
                case 2:
                    if (i3 >= i0) { block = 4; continue; }
                case 3:
                    o4 = ((Object[]) arg1)[i3];
                    i5 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSetsTag;
                    l6 = api.java.lang.System.nanoTime();
                    o6 = api.java.lang.Long.valueOf(l6);
                    ((api.android.view.View) o4).setTag(i5, o6);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mClearsTag;
                    if (i0 == i2) { block = 8; continue; }
                case 5:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                case 6:
                    if (i1 >= i0) { block = 8; continue; }
                case 7:
                    o2 = ((Object[]) arg1)[i1];
                    i3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mClearsTag;
                    i4 = 0;
                    o4 = null;
                    ((api.android.view.View) o2).setTag(i3, o4);
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** parseViewTransitionTags(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void parseViewTransitionTags(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.android.util.Xml.asAttributeSet(arg2);
                    o0 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA2) { block = 46; continue; }
                case 2:
                    i1 = ((api.android.content.res.TypedArray) arg1).getIndex(i0);
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_android_id;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mId;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mId = i1;
                    block = 45; continue;
                case 4:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_motionTarget;
                    i3 = 3;
                    i4 = -1;
                    if (i1 != i2) { block = 11; continue; }
                case 5:
                    i2 = api.androidx.constraintlayout.motion.widget.MotionLayout.IS_IN_EDIT_MODE;
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetId;
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetId = i2;
                    if (i2 != i4) { block = 45; continue; }
                case 7:
                    o1 = ((api.android.content.res.TypedArray) arg1).getString(i1);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetString = o1;
                    block = 45; continue;
                case 8:
                    o2 = ((api.android.content.res.TypedArray) arg1).peekValue(i1);
                    i2 = ((api.android.util.TypedValue) o2).type;
                    if (i2 != i3) { block = 10; continue; }
                case 9:
                    o1 = ((api.android.content.res.TypedArray) arg1).getString(i1);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetString = o1;
                    block = 45; continue;
                case 10:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetId;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetId = i1;
                    block = 45; continue;
                case 11:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_onStateTransition;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mOnStateTransition;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mOnStateTransition = i1;
                    block = 45; continue;
                case 13:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_transitionDisable;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDisabled;
                    i1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDisabled = i1;
                    block = 45; continue;
                case 15:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_pathMotionArc;
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mPathMotionArc;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mPathMotionArc = i1;
                    block = 45; continue;
                case 17:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_duration;
                    if (i1 != i2) { block = 19; continue; }
                case 18:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDuration;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDuration = i1;
                    block = 45; continue;
                case 19:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_upDuration;
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mUpDuration;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mUpDuration = i1;
                    block = 45; continue;
                case 21:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_viewTransitionMode;
                    if (i1 != i2) { block = 23; continue; }
                case 22:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mViewTransitionMode;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInt(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mViewTransitionMode = i1;
                    block = 45; continue;
                case 23:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_motionInterpolator;
                    if (i1 != i2) { block = 33; continue; }
                case 24:
                    o2 = ((api.android.content.res.TypedArray) arg1).peekValue(i1);
                    i2 = ((api.android.util.TypedValue) o2).type;
                    i5 = -2;
                    i6 = 1;
                    if (i2 != i6) { block = 27; continue; }
                case 25:
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i4);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorID = i1;
                    if (i1 == i4) { block = 45; continue; }
                case 26:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolator = i5;
                    block = 45; continue;
                case 27:
                    if (i2 != i3) { block = 32; continue; }
                case 28:
                    o2 = ((api.android.content.res.TypedArray) arg1).getString(i1);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorString = o2;
                    if (o2 == null) { block = 31; continue; }
                case 29:
                    o3 = "/";
                    i2 = ((api.java.lang.String) o2).indexOf(o3);
                    if (i2 <= 0) { block = 31; continue; }
                case 30:
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i4);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorID = i1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolator = i5;
                    block = 45; continue;
                case 31:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolator = i4;
                    block = 45; continue;
                case 32:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolator;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInteger(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolator = i1;
                    block = 45; continue;
                case 33:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_setsTag;
                    if (i1 != i2) { block = 35; continue; }
                case 34:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSetsTag;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSetsTag = i1;
                    block = 45; continue;
                case 35:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_clearsTag;
                    if (i1 != i2) { block = 37; continue; }
                case 36:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mClearsTag;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mClearsTag = i1;
                    block = 45; continue;
                case 37:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_ifTagSet;
                    if (i1 != i2) { block = 39; continue; }
                case 38:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mIfTagSet;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mIfTagSet = i1;
                    block = 45; continue;
                case 39:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_ifTagNotSet;
                    if (i1 != i2) { block = 41; continue; }
                case 40:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mIfTagNotSet;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mIfTagNotSet = i1;
                    block = 45; continue;
                case 41:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_SharedValueId;
                    if (i1 != i2) { block = 43; continue; }
                case 42:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueID;
                    i1 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueID = i1;
                    block = 45; continue;
                case 43:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ViewTransition_SharedValue;
                    if (i1 != i2) { block = 45; continue; }
                case 44:
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueTarget;
                    i1 = ((api.android.content.res.TypedArray) arg1).getInteger(i1, i2);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueTarget = i1;
                case 45:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 46:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** updateTransition(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;Landroid/view/View;)V */
    public static void updateTransition(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDuration;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).setDuration(i0);
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mPathMotionArc;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).setPathMotionArc(i0);
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolator;
                    o2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorString;
                    i3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorID;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).setInterpolatorInfo(i0, o2, i3);
                    iA2 = ((api.android.view.View) arg2).getId();
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mKeyFrames;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyFrames) o0).getKeyFramesForView(i1);
                    o1 = api.androidx.constraintlayout.motion.widget.KeyFrames.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.KeyFrames) o1).$init();
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.Key.class);
                    o2 = ((api.androidx.constraintlayout.motion.widget.Key) o2).$clone();
                    o2 = ((api.androidx.constraintlayout.motion.widget.Key) o2).setViewId(iA2);
                    ((api.androidx.constraintlayout.motion.widget.KeyFrames) o1).addKey(o2);
                    block = 4; continue;
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).addKeyFrame(o1);
                case 7:
                    return;
            }
        }
    }

    /** applyIndependentTransition(Landroidx/constraintlayout/motion/widget/ViewTransitionController;Landroidx/constraintlayout/motion/widget/MotionLayout;Landroid/view/View;)V */
    public static void applyIndependentTransition(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA3 = 0;
        long l4 = 0L;
        o6 = api.androidx.constraintlayout.motion.widget.MotionController.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionController) o6).$init(arg3);
        ((api.androidx.constraintlayout.motion.widget.MotionController) o6).setBothStates(arg3);
        arg3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mKeyFrames;
        ((api.androidx.constraintlayout.motion.widget.KeyFrames) arg3).addAllFrames(o6);
        i1 = ((api.android.view.View) arg2).getWidth();
        i2 = ((api.android.view.View) arg2).getHeight();
        iA3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDuration;
        i3 = Float.floatToRawIntBits((float) iA3);
        l4 = api.java.lang.System.nanoTime();
        o0 = o6;
        ((api.androidx.constraintlayout.motion.widget.MotionController) o0).setup(i1, i2, Float.intBitsToFloat(i3), l4);
        o0 = api.androidx.constraintlayout.motion.widget.ViewTransition$Animate.$allocate();
        i3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDuration;
        i4 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mUpDuration;
        i5 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mOnStateTransition;
        arg2 = ((api.android.view.View) arg2).getContext();
        arg2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).getInterpolator(arg2);
        i7 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSetsTag;
        i8 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mClearsTag;
        o1 = arg1;
        o2 = o6;
        o6 = arg2;
        ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) o0).$init(o1, o2, i3, i4, i5, o6, i7, i8);
        return;
    }

    /** applyTransition(Landroidx/constraintlayout/motion/widget/ViewTransitionController;Landroidx/constraintlayout/motion/widget/MotionLayout;ILandroidx/constraintlayout/widget/ConstraintSet;[Landroid/view/View;)V */
    public static void applyTransition(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDisabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mViewTransitionMode;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    oA3 = ((Object[]) arg5)[i2];
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).applyIndependentTransition(arg1, arg2, oA3);
                    return;
                case 4:
                    iA1 = 1;
                    if (i0 != iA1) { block = 15; continue; }
                case 5:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).getConstraintSetIds();
                    i0 = i2;
                case 6:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 15; continue; }
                case 7:
                    i1 = ((int[]) arg1)[i0];
                    if (i1 != arg3) { block = 9; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).getConstraintSet(i1);
                    i3 = java.lang.reflect.Array.getLength(arg5);
                    i4 = i2;
                case 10:
                    if (i4 >= i3) { block = 14; continue; }
                case 11:
                    o5 = ((Object[]) arg5)[i4];
                    i5 = ((api.android.view.View) o5).getId();
                    o5 = ((api.androidx.constraintlayout.widget.ConstraintSet) o1).getConstraint(i5);
                    o6 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mConstraintDelta;
                    if (o6 == null) { block = 13; continue; }
                case 12:
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o6).applyDelta(o5);
                    o5 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o5).mCustomConstraints;
                    o6 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mConstraintDelta;
                    o6 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o6).mCustomConstraints;
                    ((api.java.util.HashMap) o5).putAll(o6);
                case 13:
                    i4 = i4 + 1;
                    block = 10; continue;
                case 14:
                    i0 = i0 + 1;
                    block = 6; continue;
                case 15:
                    arg1 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg1).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg1).$clone$2(arg4);
                    i0 = java.lang.reflect.Array.getLength(arg5);
                    i1 = i2;
                case 16:
                    if (i1 >= i0) { block = 20; continue; }
                case 17:
                    o3 = ((Object[]) arg5)[i1];
                    i3 = ((api.android.view.View) o3).getId();
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg1).getConstraint(i3);
                    o4 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mConstraintDelta;
                    if (o4 == null) { block = 19; continue; }
                case 18:
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o4).applyDelta(o3);
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o3).mCustomConstraints;
                    o4 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mConstraintDelta;
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) o4).mCustomConstraints;
                    ((api.java.util.HashMap) o3).putAll(o4);
                case 19:
                    i1 = i1 + 1;
                    block = 16; continue;
                case 20:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).updateState(arg3, arg1);
                    iA1 = api.androidx.constraintlayout.widget.R$id.view_transition;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).updateState(iA1, arg4);
                    iA1 = api.androidx.constraintlayout.widget.R$id.view_transition;
                    iA4 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).setState(iA1, iA4, iA4);
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.$allocate();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).mScene;
                    i1 = api.androidx.constraintlayout.widget.R$id.view_transition;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).$init(iA4, o0, i1, arg3);
                    arg3 = java.lang.reflect.Array.getLength(arg5);
                case 21:
                    if (i2 >= arg3) { block = 23; continue; }
                case 22:
                    arg4 = ((Object[]) arg5)[i2];
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).updateTransition(arg1, arg4);
                    i2 = i2 + 1;
                    block = 21; continue;
                case 23:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).setTransition(arg1);
                    arg1 = api.androidx.constraintlayout.motion.widget.a.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.a) arg1).$init(self, arg5);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).transitionToEnd(arg1);
                    return;
            }
        }
    }

    /** checkTags(Landroid/view/View;)Z */
    public static int checkTags(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mIfTagSet;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = -1;
                    if (i0 != i3) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 5; continue;
                case 2:
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i0 = i1;
                case 5:
                    i4 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mIfTagNotSet;
                    if (i4 != i3) { block = 7; continue; }
                case 6:
                    iA1 = i2;
                    block = 10; continue;
                case 7:
                    arg1 = ((api.android.view.View) arg1).getTag(i4);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    iA1 = i1;
                case 10:
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    return i1;
            }
        }
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mId;
        return i0;
    }

    /** getInterpolator(Landroid/content/Context;)Landroid/view/animation/Interpolator; */
    public static Object getInterpolator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolator;
                    i1 = -2;
                    if (i0 == i1) { block = 16; continue; }
                case 1:
                    iA1 = -1;
                    if (i0 == iA1) { block = 15; continue; }
                case 2:
                    if (i0 == 0) { block = 14; continue; }
                case 3:
                    iA1 = 1;
                    if (i0 == iA1) { block = 13; continue; }
                case 4:
                    iA1 = 2;
                    if (i0 == iA1) { block = 12; continue; }
                case 5:
                    iA1 = 4;
                    if (i0 == iA1) { block = 11; continue; }
                case 6:
                    iA1 = 5;
                    if (i0 == iA1) { block = 10; continue; }
                case 7:
                    iA1 = 6;
                    if (i0 == iA1) { block = 9; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 9:
                    arg1 = api.android.view.animation.AnticipateInterpolator.$allocate();
                    ((api.android.view.animation.AnticipateInterpolator) arg1).$init();
                    return arg1;
                case 10:
                    arg1 = api.android.view.animation.OvershootInterpolator.$allocate();
                    ((api.android.view.animation.OvershootInterpolator) arg1).$init();
                    return arg1;
                case 11:
                    arg1 = api.android.view.animation.BounceInterpolator.$allocate();
                    ((api.android.view.animation.BounceInterpolator) arg1).$init();
                    return arg1;
                case 12:
                    arg1 = api.android.view.animation.DecelerateInterpolator.$allocate();
                    ((api.android.view.animation.DecelerateInterpolator) arg1).$init();
                    return arg1;
                case 13:
                    arg1 = api.android.view.animation.AccelerateInterpolator.$allocate();
                    ((api.android.view.animation.AccelerateInterpolator) arg1).$init();
                    return arg1;
                case 14:
                    arg1 = api.android.view.animation.AccelerateDecelerateInterpolator.$allocate();
                    ((api.android.view.animation.AccelerateDecelerateInterpolator) arg1).$init();
                    return arg1;
                case 15:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorString;
                    arg1 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(arg1);
                    o0 = api.androidx.constraintlayout.motion.widget.ViewTransition$1.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$1) o0).$init(self, arg1);
                    return o0;
                case 16:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDefaultInterpolatorID;
                    arg1 = api.android.view.animation.AnimationUtils.loadInterpolator(arg1, i0);
                    return arg1;
            }
        }
    }

    /** getSharedValue()I */
    public static int getSharedValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueTarget;
        return i0;
    }

    /** getSharedValueCurrent()I */
    public static int getSharedValueCurrent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueCurrent;
        return i0;
    }

    /** getSharedValueID()I */
    public static int getSharedValueID(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueID;
        return i0;
    }

    /** getStateTransition()I */
    public static int getStateTransition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mOnStateTransition;
        return i0;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDisabled;
        i0 = i0 ^ 1;
        return i0;
    }

    /** matchesView(Landroid/view/View;)Z */
    public static int matchesView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetId;
                    i2 = -1;
                    if (i1 != i2) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetString;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).checkTags(arg1);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i1 = ((api.android.view.View) arg1).getId();
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetId;
                    i3 = 1;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    return i3;
                case 9:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetString;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    return i0;
                case 11:
                    o1 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = (o1 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).constraintTag;
                    if (arg1 == null) { block = 15; continue; }
                case 13:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mTargetString;
                    iA1 = ((api.java.lang.String) arg1).matches(o1);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    return i3;
                case 15:
                    return i0;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        arg1 = arg1 ^ 1;
        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mDisabled = arg1;
        return;
    }

    /** setId(I)V */
    public static void setId(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mId = arg1;
        return;
    }

    /** setSharedValue(I)V */
    public static void setSharedValue(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueTarget = arg1;
        return;
    }

    /** setSharedValueCurrent(I)V */
    public static void setSharedValueCurrent(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueCurrent = arg1;
        return;
    }

    /** setSharedValueID(I)V */
    public static void setSharedValueID(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mSharedValueID = arg1;
        return;
    }

    /** setStateTransition(I)V */
    public static void setStateTransition(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mOnStateTransition = arg1;
        return;
    }

    /** supports(I)Z */
    public static int supports(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mOnStateTransition;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    i3 = 2;
                    if (i0 != i3) { block = 8; continue; }
                case 5:
                    if (arg1 != i2) { block = 7; continue; }
                case 6:
                    i1 = i2;
                case 7:
                    return i1;
                case 8:
                    i3 = 3;
                    if (i0 != i3) { block = 11; continue; }
                case 9:
                    if (arg1 != 0) { block = 11; continue; }
                case 10:
                    i1 = i2;
                case 11:
                    return i1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ViewTransition(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mContext;
        i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) self).mId;
        o1 = api.androidx.constraintlayout.motion.widget.Debug.getName(o1, i2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
