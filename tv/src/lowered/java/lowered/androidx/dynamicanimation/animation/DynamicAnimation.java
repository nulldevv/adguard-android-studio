package lowered.androidx.dynamicanimation.animation;

/** DynamicAnimation.java (androidx.dynamicanimation.animation.DynamicAnimation) */
public abstract class DynamicAnimation {
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object ALPHA;
    public static final float MIN_VISIBLE_CHANGE_ALPHA = 0x1.0000000000000p-8f;
    public static final float MIN_VISIBLE_CHANGE_PIXELS = 0x1.0000000000000p+0f;
    public static final float MIN_VISIBLE_CHANGE_ROTATION_DEGREES = 0x1.99999a0000000p-4f;
    public static final float MIN_VISIBLE_CHANGE_SCALE = 0x1.0624de0000000p-9f;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object ROTATION;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object ROTATION_X;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object ROTATION_Y;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object SCALE_X;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object SCALE_Y;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object SCROLL_X;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object SCROLL_Y;
    public static final float THRESHOLD_MULTIPLIER = 0x1.8000000000000p-1f;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object TRANSLATION_X;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object TRANSLATION_Y;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object TRANSLATION_Z;
    public static final float UNSET = 0x1.fffffe0000000p+127f;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object X;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object Y;
    /** Landroidx/dynamicanimation/animation/DynamicAnimation$ViewProperty; */
    public static Object Z;
    /** Ljava/util/ArrayList; */
    public Object mEndListeners;
    public long mLastFrameTime;
    public float mMaxValue;
    public float mMinValue;
    public float mMinVisibleChange;
    /** Landroidx/dynamicanimation/animation/FloatPropertyCompat; */
    public Object mProperty;
    public boolean mRunning;
    public boolean mStartValueIsSet;
    /** Ljava/lang/Object; */
    public Object mTarget;
    /** Ljava/util/ArrayList; */
    public Object mUpdateListeners;
    public float mValue;
    public float mVelocity;

    /** getAcceleration(FF)F */
    public abstract float getAcceleration(float arg1, float arg2);

    /** isAtEquilibrium(FF)Z */
    public abstract boolean isAtEquilibrium(float arg1, float arg2);

    /** setValueThreshold(F)V */
    public abstract void setValueThreshold(float arg1);

    /** updateValueAndVelocity(J)Z */
    public abstract boolean updateValueAndVelocity(long arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$1.$allocate();
        o1 = "translationX";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$1) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.TRANSLATION_X = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$2.$allocate();
        o1 = "translationY";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$2) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.TRANSLATION_Y = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$3.$allocate();
        o1 = "translationZ";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$3) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.TRANSLATION_Z = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$4.$allocate();
        o1 = "scaleX";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$4) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.SCALE_X = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$5.$allocate();
        o1 = "scaleY";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$5) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.SCALE_Y = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$6.$allocate();
        o1 = "rotation";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$6) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.ROTATION = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$7.$allocate();
        o1 = "rotationX";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$7) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.ROTATION_X = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$8.$allocate();
        o1 = "rotationY";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$8) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.ROTATION_Y = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$9.$allocate();
        o1 = "x";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$9) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.X = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$10.$allocate();
        o1 = "y";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$10) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.Y = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$11.$allocate();
        o1 = "z";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$11) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.Z = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$12.$allocate();
        o1 = "alpha";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$12) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.ALPHA = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$13.$allocate();
        o1 = "scrollX";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$13) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.SCROLL_X = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$14.$allocate();
        o1 = "scrollY";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$14) o0).$init(o1);
        api.androidx.dynamicanimation.animation.DynamicAnimation.SCROLL_Y = o0;
        return;
    }

    /** <init>(Landroidx/dynamicanimation/animation/FloatValueHolder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mVelocity = Float.intBitsToFloat(i0);
        i0 = 0x7f7fffff;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue = Float.intBitsToFloat(i0);
        i1 = 0;
        o1 = null;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mStartValueIsSet = i1;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mRunning = i1;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMaxValue = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinValue = Float.intBitsToFloat(i0);
        l0 = 0L;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mLastFrameTime = l0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mTarget = o0;
        o0 = api.androidx.dynamicanimation.animation.DynamicAnimation$15.$allocate();
        o1 = "FloatValueHolder";
        ((api.androidx.dynamicanimation.animation.DynamicAnimation$15) o0).$init(self, o1, arg1);
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mProperty = o0;
        iA1 = 0x3f800000;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinVisibleChange = Float.intBitsToFloat(iA1);
        return;
    }

    /** <init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/FloatPropertyCompat;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mVelocity = Float.intBitsToFloat(i0);
                    i0 = 0x7f7fffff;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue = Float.intBitsToFloat(i0);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mStartValueIsSet = i1;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mRunning = i1;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMaxValue = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinValue = Float.intBitsToFloat(i0);
                    l0 = 0L;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mLastFrameTime = l0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners = o0;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mTarget = arg1;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mProperty = arg2;
                    arg1 = api.androidx.dynamicanimation.animation.DynamicAnimation.ROTATION;
                    if (arg2 == arg1) { block = 11; continue; }
                case 1:
                    arg1 = api.androidx.dynamicanimation.animation.DynamicAnimation.ROTATION_X;
                    if (arg2 == arg1) { block = 11; continue; }
                case 2:
                    arg1 = api.androidx.dynamicanimation.animation.DynamicAnimation.ROTATION_Y;
                    if (arg2 != arg1) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    arg1 = api.androidx.dynamicanimation.animation.DynamicAnimation.ALPHA;
                    i0 = 0x3b800000;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinVisibleChange = Float.intBitsToFloat(i0);
                    block = 12; continue;
                case 6:
                    arg1 = api.androidx.dynamicanimation.animation.DynamicAnimation.SCALE_X;
                    if (arg2 == arg1) { block = 10; continue; }
                case 7:
                    arg1 = api.androidx.dynamicanimation.animation.DynamicAnimation.SCALE_Y;
                    if (arg2 != arg1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    iA1 = 0x3f800000;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinVisibleChange = Float.intBitsToFloat(iA1);
                    block = 12; continue;
                case 10:
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinVisibleChange = Float.intBitsToFloat(i0);
                    block = 12; continue;
                case 11:
                    iA1 = 0x3dcccccd;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinVisibleChange = Float.intBitsToFloat(iA1);
                case 12:
                    return;
            }
        }
    }

    /** endAnimationInternal(Z)V */
    public static void endAnimationInternal(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mRunning = i0;
                    o1 = api.androidx.dynamicanimation.animation.AnimationHandler.getInstance();
                    ((api.androidx.dynamicanimation.animation.AnimationHandler) o1).removeCallback(self);
                    l1 = 0L;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mLastFrameTime = l1;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mStartValueIsSet = i0;
                case 1:
                    o1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener.class);
                    i2 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue);
                    i3 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mVelocity);
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationEndListener) o1).onAnimationEnd(self, arg1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    oA1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners;
                    api.androidx.dynamicanimation.animation.DynamicAnimation.removeNullEntries(oA1);
                    return;
            }
        }
    }

    /** getPropertyValue()F */
    public static float getPropertyValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mProperty;
        o1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mTarget;
        i0 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.FloatPropertyCompat) o0).getValue(o1));
        return Float.intBitsToFloat(i0);
    }

    /** removeEntry(Ljava/util/ArrayList;Ljava/lang/Object;)V */
    public static void removeEntry(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.ArrayList) arg1).indexOf(arg2);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.ArrayList) arg1).set(iA1, o0);
                case 2:
                    return;
            }
        }
    }

    /** removeNullEntries(Ljava/util/ArrayList;)V */
    public static void removeNullEntries(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.ArrayList) arg1).get(i0);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) arg1).remove(i0);
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** startAnimationInternal()V */
    public static void startAnimationInternal(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mRunning;
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mRunning = i0;
                    i0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mStartValueIsSet;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).getPropertyValue());
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue = Float.intBitsToFloat(i0);
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue);
                    i1 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMaxValue);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 > 0) { block = 6; continue; }
                case 4:
                    i1 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinValue);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 < 0) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.dynamicanimation.animation.AnimationHandler.getInstance();
                    l1 = 0L;
                    ((api.androidx.dynamicanimation.animation.AnimationHandler) o0).addAnimationFrameCallback(self, l1);
                    block = 7; continue;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Starting value need to be in between min value and max value";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    return;
            }
        }
    }

    /** addEndListener(Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;)Landroidx/dynamicanimation/animation/DynamicAnimation; */
    public static Object addEndListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** addUpdateListener(Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationUpdateListener;)Landroidx/dynamicanimation/animation/DynamicAnimation; */
    public static Object addUpdateListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).isRunning();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 3:
                    return self;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Error: Update listeners must be added beforethe animation.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Looper.myLooper();
                    o1 = api.android.os.Looper.getMainLooper();
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mRunning;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).endAnimationInternal(i0);
                case 3:
                    return;
                case 4:
                    o0 = api.android.util.AndroidRuntimeException.$allocate();
                    o1 = "Animations may only be canceled on the main thread";
                    ((api.android.util.AndroidRuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** doAnimationFrame(J)Z */
    public static int doAnimationFrame(Object self, long arg1) throws Throwable {
        Object o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mLastFrameTime;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mLastFrameTime = arg1;
                    iA1 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue);
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).setPropertyValue(Float.intBitsToFloat(iA1));
                    return i3;
                case 2:
                    l0 = arg1 - l0;
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mLastFrameTime = arg1;
                    iA1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).updateValueAndVelocity(l0);
                    iA2 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue);
                    i0 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMaxValue);
                    iA2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0)));
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue = Float.intBitsToFloat(iA2);
                    i0 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinValue);
                    iA2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0)));
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue = Float.intBitsToFloat(iA2);
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).setPropertyValue(Float.intBitsToFloat(iA2));
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).endAnimationInternal(i3);
                case 4:
                    return iA1;
            }
        }
    }

    /** getMinimumVisibleChange()F */
    public static float getMinimumVisibleChange(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinVisibleChange);
        return Float.intBitsToFloat(i0);
    }

    /** getValueThreshold()F */
    public static float getValueThreshold(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinVisibleChange);
        i1 = 0x3f400000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mRunning;
        return i0;
    }

    /** removeEndListener(Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;)V */
    public static void removeEndListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mEndListeners;
        api.androidx.dynamicanimation.animation.DynamicAnimation.removeEntry(o0, arg1);
        return;
    }

    /** removeUpdateListener(Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationUpdateListener;)V */
    public static void removeUpdateListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners;
        api.androidx.dynamicanimation.animation.DynamicAnimation.removeEntry(o0, arg1);
        return;
    }

    /** setMaxValue(F)Landroidx/dynamicanimation/animation/DynamicAnimation; */
    public static Object setMaxValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMaxValue = Float.intBitsToFloat(bits1);
        return self;
    }

    /** setMinValue(F)Landroidx/dynamicanimation/animation/DynamicAnimation; */
    public static Object setMinValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinValue = Float.intBitsToFloat(bits1);
        return self;
    }

    /** setMinimumVisibleChange(F)Landroidx/dynamicanimation/animation/DynamicAnimation; */
    public static Object setMinimumVisibleChange(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mMinVisibleChange = Float.intBitsToFloat(bits1);
                    i0 = 0x3f400000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).setValueThreshold(Float.intBitsToFloat(bits1));
                    return self;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Minimum visible change must be positive.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setPropertyValue(F)V */
    public static void setPropertyValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mProperty;
                    o1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mTarget;
                    ((api.androidx.dynamicanimation.animation.FloatPropertyCompat) o0).setValue(o1, Float.intBitsToFloat(bits1));
                    bits1 = 0;
                    oA1 = null;
                case 1:
                    o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (bits1 >= i0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners;
                    o0 = ((api.java.util.ArrayList) o0).get(bits1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners;
                    o0 = ((api.java.util.ArrayList) o0).get(bits1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener.class);
                    i1 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue);
                    i2 = Float.floatToRawIntBits(((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mVelocity);
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener) o0).onAnimationUpdate(self, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                case 4:
                    bits1 = bits1 + 1;
                    block = 1; continue;
                case 5:
                    oA1 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mUpdateListeners;
                    api.androidx.dynamicanimation.animation.DynamicAnimation.removeNullEntries(oA1);
                    return;
            }
        }
    }

    /** setStartValue(F)Landroidx/dynamicanimation/animation/DynamicAnimation; */
    public static Object setStartValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mValue = Float.intBitsToFloat(bits1);
        bits1 = 1;
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mStartValueIsSet = bits1;
        return self;
    }

    /** setStartVelocity(F)Landroidx/dynamicanimation/animation/DynamicAnimation; */
    public static Object setStartVelocity(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mVelocity = Float.intBitsToFloat(bits1);
        return self;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Looper.myLooper();
                    o1 = api.android.os.Looper.getMainLooper();
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).mRunning;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.dynamicanimation.animation.DynamicAnimation) self).startAnimationInternal();
                case 3:
                    return;
                case 4:
                    o0 = api.android.util.AndroidRuntimeException.$allocate();
                    o1 = "Animations may only be started on the main thread";
                    ((api.android.util.AndroidRuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
