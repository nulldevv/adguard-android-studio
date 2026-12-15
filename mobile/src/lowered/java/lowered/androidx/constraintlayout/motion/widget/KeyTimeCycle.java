package lowered.androidx.constraintlayout.motion.widget;

/** KeyTimeCycle.java (androidx.constraintlayout.motion.widget.KeyTimeCycle) */
public final class KeyTimeCycle {
    public static final int KEY_TYPE = 3;
    public static final String NAME = "KeyTimeCycle";
    public static final int SHAPE_BOUNCE = 6;
    public static final int SHAPE_COS_WAVE = 5;
    public static final int SHAPE_REVERSE_SAW_WAVE = 4;
    public static final int SHAPE_SAW_WAVE = 3;
    public static final int SHAPE_SIN_WAVE = 0;
    public static final int SHAPE_SQUARE_WAVE = 1;
    public static final int SHAPE_TRIANGLE_WAVE = 2;
    public static final String TAG = "KeyTimeCycle";
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_SHAPE = "waveShape";
    public float mAlpha;
    public int mCurveFit;
    public String mCustomWaveShape;
    public float mElevation;
    public float mProgress;
    public float mRotation;
    public float mRotationX;
    public float mRotationY;
    public float mScaleX;
    public float mScaleY;
    public String mTransitionEasing;
    public float mTransitionPathRotate;
    public float mTranslationX;
    public float mTranslationY;
    public float mTranslationZ;
    public float mWaveOffset;
    public float mWavePeriod;
    public int mWaveShape;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mAlpha = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mElevation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationZ = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mProgress = Float.intBitsToFloat(i0);
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape = i1;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCustomWaveShape = o1;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset = Float.intBitsToFloat(i0);
        i0 = 3;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mType = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints = o0;
        return;
    }

    /** access$000(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mAlpha);
        return Float.intBitsToFloat(iA0);
    }

    /** access$002(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$002(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mAlpha = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$100(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mElevation);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1000(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$1000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotationY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1002(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$1002(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotationY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$102(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$102(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mElevation = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1102(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$1102(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTransitionEasing = arg2;
        return arg2;
    }

    /** access$1200(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$1200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mScaleY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1202(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$1202(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mScaleY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1300(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTransitionPathRotate);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1302(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$1302(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTransitionPathRotate = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1400(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$1400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1402(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$1402(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1500(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$1500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1502(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$1502(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1600(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$1600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationZ);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1602(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$1602(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationZ = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1700(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$1700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mProgress);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1702(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$1702(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mProgress = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$200(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotation);
        return Float.intBitsToFloat(iA0);
    }

    /** access$202(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$202(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotation = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$300(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)I */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mCurveFit;
        return iA0;
    }

    /** access$302(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;I)I */
    public static int access$302(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mCurveFit = arg2;
        return arg2;
    }

    /** access$402(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$402(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mCustomWaveShape = arg2;
        return arg2;
    }

    /** access$500(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)I */
    public static int access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWaveShape;
        return iA0;
    }

    /** access$502(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;I)I */
    public static int access$502(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWaveShape = arg2;
        return arg2;
    }

    /** access$600(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWavePeriod);
        return Float.intBitsToFloat(iA0);
    }

    /** access$602(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$602(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWavePeriod = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$700(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWaveOffset);
        return Float.intBitsToFloat(iA0);
    }

    /** access$702(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$702(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWaveOffset = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$800(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mScaleX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$802(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$802(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mScaleX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$900(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;)F */
    public static float access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotationX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$902(Landroidx/constraintlayout/motion/widget/KeyTimeCycle;F)F */
    public static float access$902(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotationX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** addTimeValues(Ljava/util/HashMap;)V */
    public static void addTimeValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.HashMap) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 70; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.java.util.HashMap) arg1).get(o1);
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.utils.ViewTimeCycle.class);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o2 = "CUSTOM";
                    i2 = ((api.java.lang.String) o1).startsWith(o2);
                    i4 = 7;
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.lang.String) o1).substring(i4);
                    o2 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    o1 = ((api.java.util.HashMap) o2).get(o1);
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (o6 == null) { block = 1; continue; }
                case 6:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.utils.ViewTimeCycle$CustomSet.class);
                    i5 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i8 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$CustomSet) o4).setPoint(i5, o6, Float.intBitsToFloat(i7), i8, Float.intBitsToFloat(i9));
                    block = 1; continue;
                case 7:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i5 = -1;
                    switch (i2) {
                        case -1249320806: block = 41; continue;
                        case -1249320805: block = 38; continue;
                        case -1225497657: block = 35; continue;
                        case -1225497656: block = 32; continue;
                        case -1225497655: block = 29; continue;
                        case -1001078227: block = 26; continue;
                        case -908189618: block = 23; continue;
                        case -908189617: block = 21; continue;
                        case -40300674: block = 18; continue;
                        case -4379043: block = 15; continue;
                        case 37232917: block = 12; continue;
                        case 92909918: block = 9; continue;
                    }
                case 8:
                    i4 = i5;
                    block = 44; continue;
                case 9:
                    o2 = "alpha";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    i4 = 11;
                    block = 44; continue;
                case 12:
                    o2 = "transitionPathRotate";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    block = 8; continue;
                case 14:
                    i4 = 10;
                    block = 44; continue;
                case 15:
                    o2 = "elevation";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    block = 8; continue;
                case 17:
                    i4 = 9;
                    block = 44; continue;
                case 18:
                    o2 = "rotation";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    block = 8; continue;
                case 20:
                    i4 = 8;
                    block = 44; continue;
                case 21:
                    o2 = "scaleY";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 44; continue; }
                case 22:
                    block = 8; continue;
                case 23:
                    o2 = "scaleX";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 25; continue; }
                case 24:
                    block = 8; continue;
                case 25:
                    i4 = 6;
                    block = 44; continue;
                case 26:
                    o2 = "progress";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 28; continue; }
                case 27:
                    block = 8; continue;
                case 28:
                    i4 = 5;
                    block = 44; continue;
                case 29:
                    o2 = "translationZ";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 31; continue; }
                case 30:
                    block = 8; continue;
                case 31:
                    i4 = 4;
                    block = 44; continue;
                case 32:
                    o2 = "translationY";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 34; continue; }
                case 33:
                    block = 8; continue;
                case 34:
                    i4 = 3;
                    block = 44; continue;
                case 35:
                    o2 = "translationX";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 37; continue; }
                case 36:
                    block = 8; continue;
                case 37:
                    i4 = 2;
                    block = 44; continue;
                case 38:
                    o2 = "rotationY";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 40; continue; }
                case 39:
                    block = 8; continue;
                case 40:
                    i4 = 1;
                    block = 44; continue;
                case 41:
                    o2 = "rotationX";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 43; continue; }
                case 42:
                    block = 8; continue;
                case 43:
                    i4 = 0;
                    o4 = null;
                case 44:
                    switch (i4) {
                        case 0: block = 68; continue;
                        case 1: block = 66; continue;
                        case 2: block = 64; continue;
                        case 3: block = 62; continue;
                        case 4: block = 60; continue;
                        case 5: block = 58; continue;
                        case 6: block = 56; continue;
                        case 7: block = 54; continue;
                        case 8: block = 52; continue;
                        case 9: block = 50; continue;
                        case 10: block = 48; continue;
                        case 11: block = 46; continue;
                    }
                case 45:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "UNKNOWN addValues \"";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "\"";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "KeyTimeCycles";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o1);
                    block = 1; continue;
                case 46:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mAlpha);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 47:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mAlpha);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 48:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionPathRotate);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 49:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionPathRotate);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 50:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mElevation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 51:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mElevation);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 52:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 53:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotation);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 54:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 55:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleY);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 56:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 57:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleX);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 58:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mProgress);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 59:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mProgress);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 60:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationZ);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 61:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationZ);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 62:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 63:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationY);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 64:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 65:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationX);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 66:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 67:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationY);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 68:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 69:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationX);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 70:
                    return;
            }
        }
    }

    /** addValues(Ljava/util/HashMap;)V */
    public static void addValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.IllegalArgumentException.$allocate();
        o0 = " KeyTimeCycles do not support SplineSet";
        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** clone()Landroidx/constraintlayout/motion/widget/Key; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.widget.KeyTimeCycle.$allocate();
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) o0).$init();
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) o0).copy(self);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).$clone();
        return o0;
    }

    /** copy(Landroidx/constraintlayout/motion/widget/Key;)Landroidx/constraintlayout/motion/widget/Key; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$parent$copy(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.KeyTimeCycle.class);
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTransitionEasing;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionEasing = o0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mCurveFit;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit = i0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWaveShape;
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWavePeriod);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mWaveOffset);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mProgress);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mProgress = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mAlpha);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mAlpha = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mElevation);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mElevation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotation);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTransitionPathRotate);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotationX);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mRotationY);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mScaleX);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mScaleY);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationX);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationY);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationY = Float.intBitsToFloat(i0);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) arg1).mTranslationZ);
        ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationZ = Float.intBitsToFloat(iA1);
        return self;
    }

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public static void getAttributeNames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "alpha";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "elevation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = "rotation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "rotationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = "rotationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = "translationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    o0 = "translationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = "translationZ";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = "transitionPathRotate";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    o0 = "scaleX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    o0 = "scaleY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 22:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    o0 = "progress";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 24:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 28; continue; }
                case 25:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 26:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "CUSTOM,";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.util.HashSet) arg1).add(o1);
                    block = 26; continue;
                case 28:
                    return;
            }
        }
    }

    /** load(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void load(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.R$styleable.KeyTimeCycle;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        api.androidx.constraintlayout.motion.widget.KeyTimeCycle$Loader.read(self, arg1);
        return;
    }

    /** setInterpolation(Ljava/util/HashMap;)V */
    public static void setInterpolation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "alpha";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "elevation";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotation";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotationX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotationY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationZ";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "transitionPathRotate";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "scaleX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 22:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "scaleY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 24:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "progress";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 26:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 30; continue; }
                case 27:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 28:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "CUSTOM,";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    i2 = ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.HashMap) arg1).put(o1, o2);
                    block = 28; continue;
                case 30:
                    return;
            }
        }
    }

    /** setValue(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = 7;
                    i2 = -1;
                    switch (i0) {
                        case -1913008125: block = 50; continue;
                        case -1812823328: block = 47; continue;
                        case -1249320806: block = 44; continue;
                        case -1249320805: block = 41; continue;
                        case -1225497657: block = 38; continue;
                        case -1225497656: block = 35; continue;
                        case -1225497655: block = 32; continue;
                        case -908189618: block = 29; continue;
                        case -908189617: block = 26; continue;
                        case -40300674: block = 23; continue;
                        case -4379043: block = 20; continue;
                        case 37232917: block = 17; continue;
                        case 92909918: block = 14; continue;
                        case 156108012: block = 11; continue;
                        case 184161818: block = 8; continue;
                        case 579057826: block = 5; continue;
                        case 1532805160: block = 2; continue;
                    }
                case 1:
                    block = 53; continue;
                case 2:
                    o0 = "waveShape";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 53; continue;
                case 4:
                    i2 = 16;
                    block = 53; continue;
                case 5:
                    o0 = "curveFit";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 53; continue;
                case 7:
                    i2 = 15;
                    block = 53; continue;
                case 8:
                    o0 = "wavePeriod";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 53; continue;
                case 10:
                    i2 = 14;
                    block = 53; continue;
                case 11:
                    o0 = "waveOffset";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 53; continue;
                case 13:
                    i2 = 13;
                    block = 53; continue;
                case 14:
                    o0 = "alpha";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 53; continue;
                case 16:
                    i2 = 12;
                    block = 53; continue;
                case 17:
                    o0 = "transitionPathRotate";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 53; continue;
                case 19:
                    i2 = 11;
                    block = 53; continue;
                case 20:
                    o0 = "elevation";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 53; continue;
                case 22:
                    i2 = 10;
                    block = 53; continue;
                case 23:
                    o0 = "rotation";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 53; continue;
                case 25:
                    i2 = 9;
                    block = 53; continue;
                case 26:
                    o0 = "scaleY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    block = 53; continue;
                case 28:
                    i2 = 8;
                    block = 53; continue;
                case 29:
                    o0 = "scaleX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    block = 53; continue;
                case 31:
                    i2 = i1;
                    block = 53; continue;
                case 32:
                    o0 = "translationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 34; continue; }
                case 33:
                    block = 53; continue;
                case 34:
                    i2 = 6;
                    block = 53; continue;
                case 35:
                    o0 = "translationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    block = 53; continue;
                case 37:
                    i2 = 5;
                    block = 53; continue;
                case 38:
                    o0 = "translationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 40; continue; }
                case 39:
                    block = 53; continue;
                case 40:
                    i2 = 4;
                    block = 53; continue;
                case 41:
                    o0 = "rotationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 43; continue; }
                case 42:
                    block = 53; continue;
                case 43:
                    i2 = 3;
                    block = 53; continue;
                case 44:
                    o0 = "rotationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 46; continue; }
                case 45:
                    block = 53; continue;
                case 46:
                    i2 = 2;
                    block = 53; continue;
                case 47:
                    o0 = "transitionEasing";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 49; continue; }
                case 48:
                    block = 53; continue;
                case 49:
                    i2 = 1;
                    block = 53; continue;
                case 50:
                    o0 = "motionProgress";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 52; continue; }
                case 51:
                    block = 53; continue;
                case 52:
                    i2 = 0;
                    o2 = null;
                case 53:
                    switch (i2) {
                        case 0: block = 73; continue;
                        case 1: block = 72; continue;
                        case 2: block = 71; continue;
                        case 3: block = 70; continue;
                        case 4: block = 69; continue;
                        case 5: block = 68; continue;
                        case 6: block = 67; continue;
                        case 7: block = 66; continue;
                        case 8: block = 65; continue;
                        case 9: block = 64; continue;
                        case 10: block = 63; continue;
                        case 11: block = 62; continue;
                        case 12: block = 61; continue;
                        case 13: block = 60; continue;
                        case 14: block = 59; continue;
                        case 15: block = 58; continue;
                        case 16: block = 55; continue;
                    }
                case 54:
                    block = 74; continue;
                case 55:
                    iA1 = (arg2 instanceof api.java.lang.Integer ? 1 : 0);
                    if (iA1 == 0) { block = 57; continue; }
                case 56:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape = iA1;
                    block = 74; continue;
                case 57:
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveShape = i1;
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCustomWaveShape = arg1;
                    block = 74; continue;
                case 58:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mCurveFit = iA1;
                    block = 74; continue;
                case 59:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWavePeriod = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 60:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mWaveOffset = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 61:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mAlpha = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 62:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionPathRotate = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 63:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mElevation = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 64:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotation = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 65:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleY = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 66:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mScaleX = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 67:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationZ = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 68:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationY = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 69:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTranslationX = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 70:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationY = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 71:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mRotationX = Float.intBitsToFloat(iA1);
                    block = 74; continue;
                case 72:
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mTransitionEasing = arg1;
                    block = 74; continue;
                case 73:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) self).mProgress = Float.intBitsToFloat(iA1);
                case 74:
                    return;
            }
        }
    }
}
