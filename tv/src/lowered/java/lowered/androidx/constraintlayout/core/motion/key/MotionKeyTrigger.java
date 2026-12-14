package lowered.androidx.constraintlayout.core.motion.key;

/** androidx.constraintlayout.core.motion.key.MotionKeyTrigger */
public final class MotionKeyTrigger {
    public static final String CROSS = "CROSS";
    public static final int KEY_TYPE = 5;
    public static final String NEGATIVE_CROSS = "negativeCross";
    public static final String POSITIVE_CROSS = "positiveCross";
    public static final String POST_LAYOUT = "postLayout";
    public static final String TAG = "KeyTrigger";
    public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
    public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
    public static final String TRIGGER_ID = "triggerID";
    public static final String TRIGGER_RECEIVER = "triggerReceiver";
    public static final String TRIGGER_SLACK = "triggerSlack";
    public static final int TYPE_CROSS = 312;
    public static final int TYPE_NEGATIVE_CROSS = 310;
    public static final int TYPE_POSITIVE_CROSS = 309;
    public static final int TYPE_POST_LAYOUT = 304;
    public static final int TYPE_TRIGGER_COLLISION_ID = 307;
    public static final int TYPE_TRIGGER_COLLISION_VIEW = 306;
    public static final int TYPE_TRIGGER_ID = 308;
    public static final int TYPE_TRIGGER_RECEIVER = 311;
    public static final int TYPE_TRIGGER_SLACK = 305;
    public static final int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
    public static final int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
    public static final int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
    public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";
    /** Landroidx/constraintlayout/core/motion/utils/FloatRect; */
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
    /** Landroidx/constraintlayout/core/motion/utils/FloatRect; */
    public Object mTargetRect;
    public int mTriggerCollisionId;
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
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mCurveFit = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mCross = o0;
        i1 = api.androidx.constraintlayout.core.motion.key.MotionKey.UNSET;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerReceiver = i1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mNegativeCross = o0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mPositiveCross = o0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerID = i1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerCollisionId = i1;
        i0 = 0x3dcccccd;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerSlack = Float.intBitsToFloat(i0);
        i0 = 1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFireCrossReset = i0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFireNegativeReset = i0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFirePositiveReset = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFireThreshold = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mPostLayout = i0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mViewTransitionOnNegativeCross = i1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mViewTransitionOnPositiveCross = i1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mViewTransitionOnCross = i1;
        o0 = api.androidx.constraintlayout.core.motion.utils.FloatRect.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o0).$init();
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mCollisionRect = o0;
        o0 = api.androidx.constraintlayout.core.motion.utils.FloatRect.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o0).$init();
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTargetRect = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mMethodHashMap = o0;
        i0 = 5;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mType = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom = o0;
        return;
    }

    /** fireCustom(Ljava/lang/String;Landroidx/constraintlayout/core/motion/MotionWidget;)V */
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
                    o1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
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
                    o3 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
                    o2 = ((api.java.util.HashMap) o3).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    if (o2 == null) { block = 6; continue; }
                case 10:
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).applyToWidget(arg2);
                    block = 6; continue;
                case 11:
                    return;
            }
        }
    }

    /** addValues(Ljava/util/HashMap;)V */
    public static void addValues(Object self, Object arg1) throws Throwable {
        return;
    }

    /** clone()Landroidx/constraintlayout/core/motion/key/MotionKey; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger.$allocate();
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) o0).$init();
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) o0).copy(self);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).$clone();
        return o0;
    }

    /** conditionallyFire(FLandroidx/constraintlayout/core/motion/MotionWidget;)V */
    public static void conditionallyFire(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        return;
    }

    /** copy(Landroidx/constraintlayout/core/motion/key/MotionKey;)Landroidx/constraintlayout/core/motion/key/MotionKey; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).copy(arg1);
        return arg1;
    }

    /** copy(Landroidx/constraintlayout/core/motion/key/MotionKey;)Landroidx/constraintlayout/core/motion/key/MotionKeyTrigger; */
    public static Object copy$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$copy(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger.class);
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mCurveFit;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mCurveFit = i0;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mCross;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mCross = o0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mTriggerReceiver;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerReceiver = i0;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mNegativeCross;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mNegativeCross = o0;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mPositiveCross;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mPositiveCross = o0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mTriggerID;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerID = i0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mTriggerCollisionId;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerCollisionId = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mTriggerSlack);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerSlack = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mFireCrossReset;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFireCrossReset = i0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mFireNegativeReset;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFireNegativeReset = i0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mFirePositiveReset;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFirePositiveReset = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mFireThreshold);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFireThreshold = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mFireLastPos);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mFireLastPos = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mPostLayout;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mPostLayout = i0;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mCollisionRect;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mCollisionRect = o0;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mTargetRect;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTargetRect = o0;
        arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) arg1).mMethodHashMap;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mMethodHashMap = arg1;
        return self;
    }

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public static void getAttributeNames(Object self, Object arg1) throws Throwable {
        return;
    }

    /** getId(Ljava/lang/String;)I */
    public static int getId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1594793529: block = 32; continue;
                        case -966421266: block = 29; continue;
                        case -786670827: block = 26; continue;
                        case -648752941: block = 23; continue;
                        case -638126837: block = 20; continue;
                        case -76025313: block = 17; continue;
                        case -9754574: block = 14; continue;
                        case 364489912: block = 11; continue;
                        case 1301930599: block = 8; continue;
                        case 1401391082: block = 5; continue;
                        case 1535404999: block = 2; continue;
                    }
                case 1:
                    iA1 = i1;
                    block = 35; continue;
                case 2:
                    o0 = "triggerReceiver";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    iA1 = 10;
                    block = 35; continue;
                case 5:
                    o0 = "postLayout";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    iA1 = 9;
                    block = 35; continue;
                case 8:
                    o0 = "viewTransitionOnCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    iA1 = 8;
                    block = 35; continue;
                case 11:
                    o0 = "triggerSlack";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    iA1 = 7;
                    block = 35; continue;
                case 14:
                    o0 = "viewTransitionOnNegativeCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 1; continue;
                case 16:
                    iA1 = 6;
                    block = 35; continue;
                case 17:
                    o0 = "triggerCollisionView";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    iA1 = 5;
                    block = 35; continue;
                case 20:
                    o0 = "negativeCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 1; continue;
                case 22:
                    iA1 = 4;
                    block = 35; continue;
                case 23:
                    o0 = "triggerID";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 1; continue;
                case 25:
                    iA1 = 3;
                    block = 35; continue;
                case 26:
                    o0 = "triggerCollisionId";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    block = 1; continue;
                case 28:
                    iA1 = 2;
                    block = 35; continue;
                case 29:
                    o0 = "viewTransitionOnPositiveCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    block = 1; continue;
                case 31:
                    iA1 = 1;
                    block = 35; continue;
                case 32:
                    o0 = "positiveCross";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 34; continue; }
                case 33:
                    block = 1; continue;
                case 34:
                    iA1 = 0;
                    arg1 = null;
                case 35:
                    switch (iA1) {
                        case 0: block = 47; continue;
                        case 1: block = 46; continue;
                        case 2: block = 45; continue;
                        case 3: block = 44; continue;
                        case 4: block = 43; continue;
                        case 5: block = 42; continue;
                        case 6: block = 41; continue;
                        case 7: block = 40; continue;
                        case 8: block = 39; continue;
                        case 9: block = 38; continue;
                        case 10: block = 37; continue;
                    }
                case 36:
                    return i1;
                case 37:
                    iA1 = 311;
                    return iA1;
                case 38:
                    iA1 = 304;
                    return iA1;
                case 39:
                    iA1 = 301;
                    return iA1;
                case 40:
                    iA1 = 305;
                    return iA1;
                case 41:
                    iA1 = 303;
                    return iA1;
                case 42:
                    iA1 = 306;
                    return iA1;
                case 43:
                    iA1 = 310;
                    return iA1;
                case 44:
                    iA1 = 308;
                    return iA1;
                case 45:
                    iA1 = 307;
                    return iA1;
                case 46:
                    iA1 = 302;
                    return iA1;
                case 47:
                    iA1 = 309;
                    return iA1;
            }
        }
    }

    /** setValue(IF)Z */
    public static int setValue(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 305;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, Float.intBitsToFloat(bits2));
                    return arg1;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerSlack = Float.intBitsToFloat(bits2);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(II)Z */
    public static int setValue$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 307;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 308;
                    if (arg1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 311;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    switch (arg1) {
                        case 301: block = 7; continue;
                        case 302: block = 6; continue;
                        case 303: block = 5; continue;
                    }
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mViewTransitionOnNegativeCross = arg2;
                    block = 11; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mViewTransitionOnPositiveCross = arg2;
                    block = 11; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mViewTransitionOnCross = arg2;
                    block = 11; continue;
                case 8:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerReceiver = arg2;
                    block = 11; continue;
                case 9:
                    oA1 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toInt(oA1);
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerID = arg1;
                    block = 11; continue;
                case 10:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mTriggerCollisionId = arg2;
                case 11:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(ILjava/lang/String;)Z */
    public static int setValue$3(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 309;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 310;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 312;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mCross = arg2;
                    block = 7; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mNegativeCross = arg2;
                    block = 7; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mPositiveCross = arg2;
                case 7:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(IZ)Z */
    public static int setValue$4(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 304;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue$2(arg1, arg2);
                    return arg1;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) self).mPostLayout = arg2;
                    arg1 = 1;
                    return arg1;
            }
        }
    }
}
