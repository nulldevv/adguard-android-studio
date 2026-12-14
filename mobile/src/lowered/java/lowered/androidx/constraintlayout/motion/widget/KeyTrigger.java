package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.KeyTrigger */
public final class KeyTrigger {
    public static final String CROSS = "CROSS";
    public static final int KEY_TYPE = 5;
    public static final String NAME = "KeyTrigger";
    public static final String NEGATIVE_CROSS = "negativeCross";
    public static final String POSITIVE_CROSS = "positiveCross";
    public static final String POST_LAYOUT = "postLayout";
    public static final String TAG = "KeyTrigger";
    public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
    public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
    public static final String TRIGGER_ID = "triggerID";
    public static final String TRIGGER_RECEIVER = "triggerReceiver";
    public static final String TRIGGER_SLACK = "triggerSlack";
    public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";
    /** Landroid/graphics/RectF; */
    public Object mCollisionRect;
    public String mCross;
    public int mCurveFit;
    public boolean mFireCrossReset;
    public float mFireLastPos;
    public boolean mFireNegativeReset;
    public boolean mFirePositiveReset;
    public float mFireThreshold;
    /** Ljava/util/HashMap; */
    public Object mMethodHashMap;
    public String mNegativeCross;
    public String mPositiveCross;
    public boolean mPostLayout;
    /** Landroid/graphics/RectF; */
    public Object mTargetRect;
    public int mTriggerCollisionId;
    /** Landroid/view/View; */
    public Object mTriggerCollisionView;
    public int mTriggerID;
    public int mTriggerReceiver;
    public float mTriggerSlack;
    public int mViewTransitionOnCross;
    public int mViewTransitionOnNegativeCross;
    public int mViewTransitionOnPositiveCross;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCurveFit = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCross = o0;
        i1 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerReceiver = i1;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mNegativeCross = o0;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPositiveCross = o0;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerID = i1;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionId = i1;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionView = o0;
        i0 = 0x3dcccccd;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerSlack = Float.intBitsToFloat(i0);
        i0 = 1;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset = i0;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireNegativeReset = i0;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFirePositiveReset = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireThreshold = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPostLayout = i0;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnNegativeCross = i1;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnPositiveCross = i1;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnCross = i1;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCollisionRect = o0;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTargetRect = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mMethodHashMap = o0;
        i0 = 5;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mType = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints = o0;
        return;
    }

    /** access$002(Landroidx/constraintlayout/motion/widget/KeyTrigger;F)F */
    public static float access$002(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mFireThreshold = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$102(Landroidx/constraintlayout/motion/widget/KeyTrigger;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$102(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mNegativeCross = arg2;
        return arg2;
    }

    /** access$202(Landroidx/constraintlayout/motion/widget/KeyTrigger;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$202(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mPositiveCross = arg2;
        return arg2;
    }

    /** access$302(Landroidx/constraintlayout/motion/widget/KeyTrigger;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$302(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mCross = arg2;
        return arg2;
    }

    /** access$400(Landroidx/constraintlayout/motion/widget/KeyTrigger;)I */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerID;
        return iA0;
    }

    /** access$402(Landroidx/constraintlayout/motion/widget/KeyTrigger;I)I */
    public static int access$402(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerID = arg2;
        return arg2;
    }

    /** access$500(Landroidx/constraintlayout/motion/widget/KeyTrigger;)I */
    public static int access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerCollisionId;
        return iA0;
    }

    /** access$502(Landroidx/constraintlayout/motion/widget/KeyTrigger;I)I */
    public static int access$502(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerCollisionId = arg2;
        return arg2;
    }

    /** access$600(Landroidx/constraintlayout/motion/widget/KeyTrigger;)Z */
    public static int access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mPostLayout;
        return iA0;
    }

    /** access$602(Landroidx/constraintlayout/motion/widget/KeyTrigger;Z)Z */
    public static int access$602(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mPostLayout = arg2;
        return arg2;
    }

    /** access$700(Landroidx/constraintlayout/motion/widget/KeyTrigger;)I */
    public static int access$700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerReceiver;
        return iA0;
    }

    /** access$702(Landroidx/constraintlayout/motion/widget/KeyTrigger;I)I */
    public static int access$702(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerReceiver = arg2;
        return arg2;
    }

    /** fire(Ljava/lang/String;Landroid/view/View;)V */
    public static void fire(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ".";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).fireCustom(arg1, arg2);
                    return;
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mMethodHashMap;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mMethodHashMap;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    if (o0 != null) { block = 8; continue; }
                case 6:
                    return;
                case 7:
                    o0 = o1;
                case 8:
                    o2 = " ";
                    o3 = "\"on class ";
                    o4 = "KeyTrigger";
                    if (o0 != null) { block = 12; continue; }
                case 9:
                    try {
                        o0 = ((api.java.lang.Object) arg2).$getClass();
                        o0 = ((api.java.lang.Class) o0).getMethod(arg1, o1);
                        o5 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mMethodHashMap;
                        ((api.java.util.HashMap) o5).put(arg1, o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mMethodHashMap;
                    ((api.java.util.HashMap) o0).put(arg1, o1);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Could not find method \"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    arg1 = ((api.java.lang.Object) arg2).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    arg1 = api.androidx.constraintlayout.motion.widget.Debug.getName(arg2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.w0.d(o4, arg1);
                    return;
                case 12:
                    try {
                        ((api.java.lang.reflect.Method) o0).invoke(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Exception in call \"";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCross;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    arg2 = api.androidx.constraintlayout.motion.widget.Debug.getName(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.w0.d(o4, arg1);
                case 15:
                    return;
            }
        }
    }

    /** fireCustom(Ljava/lang/String;Landroid/view/View;)V */
    public static void fireCustom(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    o1 = api.java.util.Locale.ROOT;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o1);
                case 5:
                    o1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o2).toLowerCase(o3);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    i3 = ((api.java.lang.String) o3).matches(arg1);
                    if (i3 == 0) { block = 6; continue; }
                case 9:
                    o3 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    o2 = ((api.java.util.HashMap) o3).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (o2 == null) { block = 6; continue; }
                case 10:
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) o2).applyCustom(arg2);
                    block = 6; continue;
                case 11:
                    return;
            }
        }
    }

    /** setUpRect(Landroid/graphics/RectF;Landroid/view/View;Z)V */
    public static void setUpRect(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg2).getTop();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) arg1).top = Float.intBitsToFloat(i0);
                    i0 = ((api.android.view.View) arg2).getBottom();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) arg1).bottom = Float.intBitsToFloat(i0);
                    i0 = ((api.android.view.View) arg2).getLeft();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) arg1).left = Float.intBitsToFloat(i0);
                    i0 = ((api.android.view.View) arg2).getRight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) arg1).right = Float.intBitsToFloat(i0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg2).getMatrix();
                    ((api.android.graphics.Matrix) arg2).mapRect(arg1);
                case 2:
                    return;
            }
        }
    }

    /** addValues(Ljava/util/HashMap;)V */
    public static void addValues(Object self, Object arg1) throws Throwable {
        return;
    }

    /** clone()Landroidx/constraintlayout/motion/widget/Key; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.widget.KeyTrigger.$allocate();
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) o0).$init();
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) o0).copy(self);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).$clone();
        return o0;
    }

    /** conditionallyFire(FLandroid/view/View;)V */
    public static void conditionallyFire(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionId;
                    i1 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i1) { block = 18; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) arg2).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionId;
                    o0 = ((api.android.view.View) o0).findViewById(i1);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionView = o0;
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCollisionRect;
                    o1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionView;
                    i4 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPostLayout;
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).setUpRect(o0, o1, i4);
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTargetRect;
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPostLayout;
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).setUpRect(o0, arg2, i1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCollisionRect;
                    o1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTargetRect;
                    i0 = ((api.android.graphics.RectF) o0).intersect(o1);
                    if (i0 == 0) { block = 11; continue; }
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset = i3;
                    i0 = i2;
                    block = 7; continue;
                case 6:
                    i0 = i3;
                case 7:
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFirePositiveReset;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFirePositiveReset = i3;
                    i1 = i2;
                    block = 10; continue;
                case 9:
                    i1 = i3;
                case 10:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireNegativeReset = i2;
                    block = 41; continue;
                case 11:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset;
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset = i2;
                    i0 = i2;
                    block = 14; continue;
                case 13:
                    i0 = i3;
                case 14:
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireNegativeReset;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireNegativeReset = i3;
                    i1 = i2;
                    block = 17; continue;
                case 16:
                    i1 = i3;
                case 17:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFirePositiveReset = i2;
                    i8 = i3;
                    i3 = i1;
                    i1 = i8;
                    block = 41; continue;
                case 18:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireThreshold);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireLastPos);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 23; continue; }
                case 20:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset = i3;
                    i0 = i2;
                    block = 24; continue;
                case 21:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireThreshold);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerSlack);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    if (i0 <= 0) { block = 23; continue; }
                case 22:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset = i2;
                case 23:
                    i0 = i3;
                case 24:
                    i4 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireNegativeReset;
                    if (i4 == 0) { block = 28; continue; }
                case 25:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireThreshold);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireLastPos);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i5));
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i1));
                    if (i4 >= 0) { block = 30; continue; }
                case 26:
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i1));
                    if (i4 >= 0) { block = 30; continue; }
                case 27:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireNegativeReset = i3;
                    i4 = i2;
                    block = 31; continue;
                case 28:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireThreshold);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerSlack);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i4 <= 0) { block = 30; continue; }
                case 29:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireNegativeReset = i2;
                case 30:
                    i4 = i3;
                case 31:
                    i5 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFirePositiveReset;
                    if (i5 == 0) { block = 38; continue; }
                case 32:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireThreshold);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireLastPos);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i6));
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i1));
                    if (i5 >= 0) { block = 35; continue; }
                case 33:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 35; continue; }
                case 34:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFirePositiveReset = i3;
                    block = 36; continue;
                case 35:
                    i2 = i3;
                case 36:
                    i1 = i2;
                case 37:
                    i3 = i4;
                    block = 41; continue;
                case 38:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireThreshold);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerSlack);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i5));
                    if (i1 <= 0) { block = 40; continue; }
                case 39:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFirePositiveReset = i2;
                case 40:
                    i1 = i3;
                    block = 37; continue;
                case 41:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireLastPos = Float.intBitsToFloat(bits1);
                    if (i3 != 0) { block = 44; continue; }
                case 42:
                    if (i0 != 0) { block = 44; continue; }
                case 43:
                    if (i1 == 0) { block = 45; continue; }
                case 44:
                    o2 = ((api.android.view.View) arg2).getParent();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    i4 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerID;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o2).fireTrigger(i4, i1, Float.intBitsToFloat(bits1));
                case 45:
                    bits1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerReceiver;
                    i2 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (bits1 != i2) { block = 47; continue; }
                case 46:
                    oA1 = arg2;
                    block = 48; continue;
                case 47:
                    oA1 = ((api.android.view.View) arg2).getParent();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerReceiver;
                    oA1 = ((api.android.view.View) oA1).findViewById(i2);
                case 48:
                    if (i3 == 0) { block = 53; continue; }
                case 49:
                    o2 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mNegativeCross;
                    if (o2 == null) { block = 51; continue; }
                case 50:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).fire(o2, oA1);
                case 51:
                    i2 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnNegativeCross;
                    i3 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i2 == i3) { block = 53; continue; }
                case 52:
                    o2 = ((api.android.view.View) arg2).getParent();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    i3 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnNegativeCross;
                    o4 = new api.android.view.View[] {(api.android.view.View) oA1};
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o2).viewTransition(i3, o4);
                case 53:
                    if (i1 == 0) { block = 58; continue; }
                case 54:
                    o1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPositiveCross;
                    if (o1 == null) { block = 56; continue; }
                case 55:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).fire(o1, oA1);
                case 56:
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnPositiveCross;
                    i2 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i1 == i2) { block = 58; continue; }
                case 57:
                    o1 = ((api.android.view.View) arg2).getParent();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnPositiveCross;
                    o3 = new api.android.view.View[] {(api.android.view.View) oA1};
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).viewTransition(i2, o3);
                case 58:
                    if (i0 == 0) { block = 63; continue; }
                case 59:
                    o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCross;
                    if (o0 == null) { block = 61; continue; }
                case 60:
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).fire(o0, oA1);
                case 61:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnCross;
                    i1 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i0 == i1) { block = 63; continue; }
                case 62:
                    arg2 = ((api.android.view.View) arg2).getParent();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnCross;
                    oA1 = new api.android.view.View[] {(api.android.view.View) oA1};
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg2).viewTransition(i0, oA1);
                case 63:
                    return;
            }
        }
    }

    /** copy(Landroidx/constraintlayout/motion/widget/Key;)Landroidx/constraintlayout/motion/widget/Key; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$parent$copy(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.KeyTrigger.class);
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mCurveFit;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCurveFit = i0;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mCross;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCross = o0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerReceiver;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerReceiver = i0;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mNegativeCross;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mNegativeCross = o0;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mPositiveCross;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPositiveCross = o0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerID;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerID = i0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerCollisionId;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionId = i0;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerCollisionView;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionView = o0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTriggerSlack);
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerSlack = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mFireCrossReset;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireCrossReset = i0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mFireNegativeReset;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireNegativeReset = i0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mFirePositiveReset;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFirePositiveReset = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mFireThreshold);
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireThreshold = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mFireLastPos);
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mFireLastPos = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mPostLayout;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPostLayout = i0;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mCollisionRect;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCollisionRect = o0;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mTargetRect;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTargetRect = o0;
        arg1 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) arg1).mMethodHashMap;
        ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mMethodHashMap = arg1;
        return self;
    }

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public static void getAttributeNames(Object self, Object arg1) throws Throwable {
        return;
    }

    /** getCurveFit()I */
    public static int getCurveFit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCurveFit;
        return i0;
    }

    /** load(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void load(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.R$styleable.KeyTrigger;
        arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        api.androidx.constraintlayout.motion.widget.KeyTrigger$Loader.read(self, arg2, arg1);
        return;
    }

    /** setValue(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1594793529: block = 35; continue;
                        case -966421266: block = 32; continue;
                        case -786670827: block = 29; continue;
                        case -648752941: block = 26; continue;
                        case -638126837: block = 23; continue;
                        case -76025313: block = 20; continue;
                        case -9754574: block = 17; continue;
                        case 64397344: block = 14; continue;
                        case 364489912: block = 11; continue;
                        case 1301930599: block = 8; continue;
                        case 1401391082: block = 5; continue;
                        case 1535404999: block = 2; continue;
                    }
                case 1:
                    block = 38; continue;
                case 2:
                    o0 = "triggerReceiver";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 38; continue;
                case 4:
                    i1 = 11;
                    block = 38; continue;
                case 5:
                    o0 = "postLayout";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 38; continue;
                case 7:
                    i1 = 10;
                    block = 38; continue;
                case 8:
                    o0 = "viewTransitionOnCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 38; continue;
                case 10:
                    i1 = 9;
                    block = 38; continue;
                case 11:
                    o0 = "triggerSlack";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 38; continue;
                case 13:
                    i1 = 8;
                    block = 38; continue;
                case 14:
                    o0 = "CROSS";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 38; continue;
                case 16:
                    i1 = 7;
                    block = 38; continue;
                case 17:
                    o0 = "viewTransitionOnNegativeCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 38; continue;
                case 19:
                    i1 = 6;
                    block = 38; continue;
                case 20:
                    o0 = "triggerCollisionView";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 38; continue;
                case 22:
                    i1 = 5;
                    block = 38; continue;
                case 23:
                    o0 = "negativeCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 38; continue;
                case 25:
                    i1 = 4;
                    block = 38; continue;
                case 26:
                    o0 = "triggerID";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    block = 38; continue;
                case 28:
                    i1 = 3;
                    block = 38; continue;
                case 29:
                    o0 = "triggerCollisionId";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    block = 38; continue;
                case 31:
                    i1 = 2;
                    block = 38; continue;
                case 32:
                    o0 = "viewTransitionOnPositiveCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 34; continue; }
                case 33:
                    block = 38; continue;
                case 34:
                    i1 = 1;
                    block = 38; continue;
                case 35:
                    o0 = "positiveCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    i1 = 0;
                    o1 = null;
                case 38:
                    switch (i1) {
                        case 0: block = 51; continue;
                        case 1: block = 50; continue;
                        case 2: block = 49; continue;
                        case 3: block = 48; continue;
                        case 4: block = 47; continue;
                        case 5: block = 46; continue;
                        case 6: block = 45; continue;
                        case 7: block = 44; continue;
                        case 8: block = 43; continue;
                        case 9: block = 42; continue;
                        case 10: block = 41; continue;
                        case 11: block = 40; continue;
                    }
                case 39:
                    block = 52; continue;
                case 40:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerReceiver = iA1;
                    block = 52; continue;
                case 41:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toBoolean(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPostLayout = iA1;
                    block = 52; continue;
                case 42:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnCross = iA1;
                    block = 52; continue;
                case 43:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerSlack = Float.intBitsToFloat(iA1);
                    block = 52; continue;
                case 44:
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mCross = arg1;
                    block = 52; continue;
                case 45:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnNegativeCross = iA1;
                    block = 52; continue;
                case 46:
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionView = arg2;
                    block = 52; continue;
                case 47:
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mNegativeCross = arg1;
                    block = 52; continue;
                case 48:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerID = iA1;
                    block = 52; continue;
                case 49:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mTriggerCollisionId = iA1;
                    block = 52; continue;
                case 50:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mViewTransitionOnPositiveCross = iA1;
                    block = 52; continue;
                case 51:
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) self).mPositiveCross = arg1;
                case 52:
                    return;
            }
        }
    }
}
