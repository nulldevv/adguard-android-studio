package lowered.androidx.constraintlayout.motion.widget;

/** KeyCycle.java (androidx.constraintlayout.motion.widget.KeyCycle) */
public final class KeyCycle {
    public static final int KEY_TYPE = 4;
    public static final String NAME = "KeyCycle";
    public static final int SHAPE_BOUNCE = 6;
    public static final int SHAPE_COS_WAVE = 5;
    public static final int SHAPE_REVERSE_SAW_WAVE = 4;
    public static final int SHAPE_SAW_WAVE = 3;
    public static final int SHAPE_SIN_WAVE = 0;
    public static final int SHAPE_SQUARE_WAVE = 1;
    public static final int SHAPE_TRIANGLE_WAVE = 2;
    public static final String TAG = "KeyCycle";
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_PHASE = "wavePhase";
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
    public float mWavePhase;
    public int mWaveShape;
    public int mWaveVariesBy;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionEasing = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mCurveFit = i1;
        i1 = -1;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveShape = i1;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mCustomWaveShape = o0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWavePeriod = Float.intBitsToFloat(i0);
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveOffset = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWavePhase = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mProgress = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveVariesBy = i1;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mAlpha = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mElevation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationZ = Float.intBitsToFloat(i0);
        i0 = 4;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mType = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints = o0;
        return;
    }

    /** access$1000(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotation);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1002(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1002(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotation = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$102(Landroidx/constraintlayout/motion/widget/KeyCycle;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$102(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTransitionEasing = arg2;
        return arg2;
    }

    /** access$1100(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotationX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1102(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1102(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotationX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1200(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotationY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1202(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1202(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotationY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1300(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTransitionPathRotate);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1302(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1302(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTransitionPathRotate = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1400(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mScaleX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1402(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1402(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mScaleX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1500(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mScaleY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1502(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1502(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mScaleY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1600(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1602(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1602(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1700(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1702(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1702(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1800(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationZ);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1802(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1802(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationZ = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1900(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$1900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mProgress);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1902(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$1902(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mProgress = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$200(Landroidx/constraintlayout/motion/widget/KeyCycle;)I */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mCurveFit;
        return iA0;
    }

    /** access$2000(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$2000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWavePhase);
        return Float.intBitsToFloat(iA0);
    }

    /** access$2002(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$2002(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWavePhase = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$202(Landroidx/constraintlayout/motion/widget/KeyCycle;I)I */
    public static int access$202(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mCurveFit = arg2;
        return arg2;
    }

    /** access$302(Landroidx/constraintlayout/motion/widget/KeyCycle;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$302(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mCustomWaveShape = arg2;
        return arg2;
    }

    /** access$400(Landroidx/constraintlayout/motion/widget/KeyCycle;)I */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveShape;
        return iA0;
    }

    /** access$402(Landroidx/constraintlayout/motion/widget/KeyCycle;I)I */
    public static int access$402(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveShape = arg2;
        return arg2;
    }

    /** access$500(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWavePeriod);
        return Float.intBitsToFloat(iA0);
    }

    /** access$502(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$502(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWavePeriod = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$600(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveOffset);
        return Float.intBitsToFloat(iA0);
    }

    /** access$602(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$602(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveOffset = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$700(Landroidx/constraintlayout/motion/widget/KeyCycle;)I */
    public static int access$700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveVariesBy;
        return iA0;
    }

    /** access$702(Landroidx/constraintlayout/motion/widget/KeyCycle;I)I */
    public static int access$702(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveVariesBy = arg2;
        return arg2;
    }

    /** access$800(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mAlpha);
        return Float.intBitsToFloat(iA0);
    }

    /** access$802(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$802(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mAlpha = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$900(Landroidx/constraintlayout/motion/widget/KeyCycle;)F */
    public static float access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mElevation);
        return Float.intBitsToFloat(iA0);
    }

    /** access$902(Landroidx/constraintlayout/motion/widget/KeyCycle;F)F */
    public static float access$902(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mElevation = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** addCycleValues(Ljava/util/HashMap;)V */
    public static void addCycleValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o14 = null, o15 = null, o18 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i16 = 0, i17 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.java.util.HashMap) arg1).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = "CUSTOM";
                    i4 = ((api.java.lang.String) o3).startsWith(o4);
                    if (i4 == 0) { block = 9; continue; }
                case 3:
                    i4 = 7;
                    o4 = ((api.java.lang.String) o3).substring(i4);
                    o5 = ((api.androidx.constraintlayout.motion.widget.Key) o0).mCustomConstraints;
                    o4 = ((api.java.util.HashMap) o5).get(o4);
                    o14 = o4;
                    o14 = bridge.Runtime.cast(o14, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (o14 == null) { block = 1; continue; }
                case 4:
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o14).getType();
                    o5 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.FLOAT_TYPE;
                    if (o4 == o5) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o3 = ((api.java.util.HashMap) o1).get(o3);
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                    if (o5 != null) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    i6 = ((api.androidx.constraintlayout.motion.widget.Key) o0).mFramePosition;
                    i7 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWaveShape;
                    o8 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mCustomWaveShape;
                    i9 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWaveVariesBy;
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWavePeriod);
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWaveOffset);
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWavePhase);
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) o14).getValueToInterpolate());
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o5).setPoint(i6, i7, o8, i9, Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), o14);
                    block = 1; continue;
                case 9:
                    i23 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).getValue(o3));
                    i4 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i23));
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    o3 = ((api.java.util.HashMap) o1).get(o3);
                    o15 = o3;
                    o15 = bridge.Runtime.cast(o15, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                    if (o15 != null) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    i3 = ((api.androidx.constraintlayout.motion.widget.Key) o0).mFramePosition;
                    i4 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWaveShape;
                    o5 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mCustomWaveShape;
                    i6 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWaveVariesBy;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWavePeriod);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWaveOffset);
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).mWavePhase);
                    i16 = i3;
                    i17 = i4;
                    o18 = o5;
                    i19 = i6;
                    i20 = i7;
                    i21 = i8;
                    i22 = i9;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o15).setPoint(i16, i17, o18, i19, Float.intBitsToFloat(i20), Float.intBitsToFloat(i21), Float.intBitsToFloat(i22), Float.intBitsToFloat(i23));
                    block = 1; continue;
                case 14:
                    return;
            }
        }
    }

    /** addValues(Ljava/util/HashMap;)V */
    public static void addValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "add ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.java.util.HashMap) arg1).size();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " values";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "KeyCycle";
                    i2 = 2;
                    api.androidx.constraintlayout.motion.widget.Debug.logStack(o1, o0, i2);
                    o0 = ((api.java.util.HashMap) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 65; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = ((api.java.util.HashMap) arg1).get(o1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    ((api.java.lang.String) o1).$hashCode();
                    i4 = ((api.java.lang.String) o1).$hashCode();
                    i5 = -1;
                    switch (i4) {
                        case -1249320806: block = 45; continue;
                        case -1249320805: block = 42; continue;
                        case -1225497657: block = 39; continue;
                        case -1225497656: block = 36; continue;
                        case -1225497655: block = 33; continue;
                        case -1001078227: block = 30; continue;
                        case -908189618: block = 27; continue;
                        case -908189617: block = 24; continue;
                        case -40300674: block = 21; continue;
                        case -4379043: block = 18; continue;
                        case 37232917: block = 15; continue;
                        case 92909918: block = 12; continue;
                        case 156108012: block = 9; continue;
                        case 1530034690: block = 6; continue;
                    }
                case 5:
                    block = 48; continue;
                case 6:
                    o4 = "wavePhase";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    block = 48; continue;
                case 8:
                    i5 = 13;
                    block = 48; continue;
                case 9:
                    o4 = "waveOffset";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    block = 48; continue;
                case 11:
                    i5 = 12;
                    block = 48; continue;
                case 12:
                    o4 = "alpha";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 14; continue; }
                case 13:
                    block = 48; continue;
                case 14:
                    i5 = 11;
                    block = 48; continue;
                case 15:
                    o4 = "transitionPathRotate";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 17; continue; }
                case 16:
                    block = 48; continue;
                case 17:
                    i5 = 10;
                    block = 48; continue;
                case 18:
                    o4 = "elevation";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 20; continue; }
                case 19:
                    block = 48; continue;
                case 20:
                    i5 = 9;
                    block = 48; continue;
                case 21:
                    o4 = "rotation";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 23; continue; }
                case 22:
                    block = 48; continue;
                case 23:
                    i5 = 8;
                    block = 48; continue;
                case 24:
                    o4 = "scaleY";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 26; continue; }
                case 25:
                    block = 48; continue;
                case 26:
                    i5 = 7;
                    block = 48; continue;
                case 27:
                    o4 = "scaleX";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 29; continue; }
                case 28:
                    block = 48; continue;
                case 29:
                    i5 = 6;
                    block = 48; continue;
                case 30:
                    o4 = "progress";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 32; continue; }
                case 31:
                    block = 48; continue;
                case 32:
                    i5 = 5;
                    block = 48; continue;
                case 33:
                    o4 = "translationZ";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 35; continue; }
                case 34:
                    block = 48; continue;
                case 35:
                    i5 = 4;
                    block = 48; continue;
                case 36:
                    o4 = "translationY";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 38; continue; }
                case 37:
                    block = 48; continue;
                case 38:
                    i5 = 3;
                    block = 48; continue;
                case 39:
                    o4 = "translationX";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 41; continue; }
                case 40:
                    block = 48; continue;
                case 41:
                    i5 = i2;
                    block = 48; continue;
                case 42:
                    o4 = "rotationY";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 44; continue; }
                case 43:
                    block = 48; continue;
                case 44:
                    i5 = 1;
                    block = 48; continue;
                case 45:
                    o4 = "rotationX";
                    i4 = ((api.java.lang.String) o1).$equals(o4);
                    if (i4 != 0) { block = 47; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    i5 = 0;
                    o5 = null;
                case 48:
                    switch (i5) {
                        case 0: block = 64; continue;
                        case 1: block = 63; continue;
                        case 2: block = 62; continue;
                        case 3: block = 61; continue;
                        case 4: block = 60; continue;
                        case 5: block = 59; continue;
                        case 6: block = 58; continue;
                        case 7: block = 57; continue;
                        case 8: block = 56; continue;
                        case 9: block = 55; continue;
                        case 10: block = 54; continue;
                        case 11: block = 53; continue;
                        case 12: block = 52; continue;
                        case 13: block = 51; continue;
                    }
                case 49:
                    o3 = "CUSTOM";
                    i3 = ((api.java.lang.String) o1).startsWith(o3);
                    if (i3 != 0) { block = 1; continue; }
                case 50:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "  UNKNOWN  ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = "WARNING KeyCycle";
                    api.android.util.Log.v(o3, o1);
                    block = 1; continue;
                case 51:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWavePhase);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 52:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 53:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mAlpha);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 54:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionPathRotate);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 55:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mElevation);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 56:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotation);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 57:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 58:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 59:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mProgress);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 60:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationZ);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 61:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 62:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 63:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 64:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o3).setPoint(i1, Float.intBitsToFloat(i4));
                    block = 1; continue;
                case 65:
                    return;
            }
        }
    }

    /** clone()Landroidx/constraintlayout/motion/widget/Key; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.widget.KeyCycle.$allocate();
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).$init();
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) o0).copy(self);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).$clone();
        return o0;
    }

    /** copy(Landroidx/constraintlayout/motion/widget/Key;)Landroidx/constraintlayout/motion/widget/Key; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$parent$copy(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.KeyCycle.class);
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTransitionEasing;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionEasing = o0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mCurveFit;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mCurveFit = i0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveShape;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveShape = i0;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mCustomWaveShape;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mCustomWaveShape = o0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWavePeriod);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWavePeriod = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveOffset);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveOffset = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWavePhase);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWavePhase = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mProgress);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mProgress = Float.intBitsToFloat(i0);
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mWaveVariesBy;
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveVariesBy = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mAlpha);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mAlpha = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mElevation);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mElevation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotation);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTransitionPathRotate);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotationX);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mRotationY);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mScaleX);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mScaleY);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationX);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationY);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationY = Float.intBitsToFloat(i0);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) arg1).mTranslationZ);
        ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationZ = Float.intBitsToFloat(iA1);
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
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "alpha";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "elevation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = "rotation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "rotationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = "rotationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = "scaleX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    o0 = "scaleY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = "transitionPathRotate";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = "translationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    o0 = "translationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    o0 = "translationZ";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 22:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 26; continue; }
                case 23:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 24:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "CUSTOM,";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.util.HashSet) arg1).add(o1);
                    block = 24; continue;
                case 26:
                    return;
            }
        }
    }

    /** getValue(Ljava/lang/String;)F */
    public static float getValue(Object self, Object arg1) throws Throwable {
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
                        case -1249320806: block = 41; continue;
                        case -1249320805: block = 38; continue;
                        case -1225497657: block = 35; continue;
                        case -1225497656: block = 32; continue;
                        case -1225497655: block = 29; continue;
                        case -1001078227: block = 26; continue;
                        case -908189618: block = 23; continue;
                        case -908189617: block = 20; continue;
                        case -40300674: block = 17; continue;
                        case -4379043: block = 14; continue;
                        case 37232917: block = 11; continue;
                        case 92909918: block = 8; continue;
                        case 156108012: block = 5; continue;
                        case 1530034690: block = 2; continue;
                    }
                case 1:
                    block = 44; continue;
                case 2:
                    o0 = "wavePhase";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 44; continue;
                case 4:
                    i1 = 13;
                    block = 44; continue;
                case 5:
                    o0 = "waveOffset";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 44; continue;
                case 7:
                    i1 = 12;
                    block = 44; continue;
                case 8:
                    o0 = "alpha";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 44; continue;
                case 10:
                    i1 = 11;
                    block = 44; continue;
                case 11:
                    o0 = "transitionPathRotate";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 44; continue;
                case 13:
                    i1 = 10;
                    block = 44; continue;
                case 14:
                    o0 = "elevation";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 44; continue;
                case 16:
                    i1 = 9;
                    block = 44; continue;
                case 17:
                    o0 = "rotation";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    block = 44; continue;
                case 19:
                    i1 = 8;
                    block = 44; continue;
                case 20:
                    o0 = "scaleY";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    block = 44; continue;
                case 22:
                    i1 = 7;
                    block = 44; continue;
                case 23:
                    o0 = "scaleX";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    block = 44; continue;
                case 25:
                    i1 = 6;
                    block = 44; continue;
                case 26:
                    o0 = "progress";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 44; continue;
                case 28:
                    i1 = 5;
                    block = 44; continue;
                case 29:
                    o0 = "translationZ";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    block = 44; continue;
                case 31:
                    i1 = 4;
                    block = 44; continue;
                case 32:
                    o0 = "translationY";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 34; continue; }
                case 33:
                    block = 44; continue;
                case 34:
                    i1 = 3;
                    block = 44; continue;
                case 35:
                    o0 = "translationX";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 37; continue; }
                case 36:
                    block = 44; continue;
                case 37:
                    i1 = 2;
                    block = 44; continue;
                case 38:
                    o0 = "rotationY";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 40; continue; }
                case 39:
                    block = 44; continue;
                case 40:
                    i1 = 1;
                    block = 44; continue;
                case 41:
                    o0 = "rotationX";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 != 0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    i1 = 0;
                    o1 = null;
                case 44:
                    switch (i1) {
                        case 0: block = 61; continue;
                        case 1: block = 60; continue;
                        case 2: block = 59; continue;
                        case 3: block = 58; continue;
                        case 4: block = 57; continue;
                        case 5: block = 56; continue;
                        case 6: block = 55; continue;
                        case 7: block = 54; continue;
                        case 8: block = 53; continue;
                        case 9: block = 52; continue;
                        case 10: block = 51; continue;
                        case 11: block = 50; continue;
                        case 12: block = 49; continue;
                        case 13: block = 48; continue;
                    }
                case 45:
                    o0 = "CUSTOM";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 47; continue; }
                case 46:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "  UNKNOWN  ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "WARNING! KeyCycle";
                    api.android.util.Log.v(o0, arg1);
                case 47:
                    iA1 = 0x7fc00000;
                    return Float.intBitsToFloat(iA1);
                case 48:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWavePhase);
                    return Float.intBitsToFloat(iA1);
                case 49:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveOffset);
                    return Float.intBitsToFloat(iA1);
                case 50:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mAlpha);
                    return Float.intBitsToFloat(iA1);
                case 51:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionPathRotate);
                    return Float.intBitsToFloat(iA1);
                case 52:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mElevation);
                    return Float.intBitsToFloat(iA1);
                case 53:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotation);
                    return Float.intBitsToFloat(iA1);
                case 54:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleY);
                    return Float.intBitsToFloat(iA1);
                case 55:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleX);
                    return Float.intBitsToFloat(iA1);
                case 56:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mProgress);
                    return Float.intBitsToFloat(iA1);
                case 57:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationZ);
                    return Float.intBitsToFloat(iA1);
                case 58:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationY);
                    return Float.intBitsToFloat(iA1);
                case 59:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationX);
                    return Float.intBitsToFloat(iA1);
                case 60:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationY);
                    return Float.intBitsToFloat(iA1);
                case 61:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationX);
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** load(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void load(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.R$styleable.KeyCycle;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        api.androidx.constraintlayout.motion.widget.KeyCycle$Loader.access$000(self, arg1);
        return;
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
                        case -1913008125: block = 53; continue;
                        case -1812823328: block = 50; continue;
                        case -1249320806: block = 47; continue;
                        case -1249320805: block = 44; continue;
                        case -1225497657: block = 41; continue;
                        case -1225497656: block = 38; continue;
                        case -1225497655: block = 35; continue;
                        case -908189618: block = 32; continue;
                        case -908189617: block = 29; continue;
                        case -40300674: block = 26; continue;
                        case -4379043: block = 23; continue;
                        case 37232917: block = 20; continue;
                        case 92909918: block = 17; continue;
                        case 156108012: block = 14; continue;
                        case 184161818: block = 11; continue;
                        case 579057826: block = 8; continue;
                        case 1530034690: block = 5; continue;
                        case 1532805160: block = 2; continue;
                    }
                case 1:
                    block = 56; continue;
                case 2:
                    o0 = "waveShape";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 56; continue;
                case 4:
                    i2 = 17;
                    block = 56; continue;
                case 5:
                    o0 = "wavePhase";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 56; continue;
                case 7:
                    i2 = 16;
                    block = 56; continue;
                case 8:
                    o0 = "curveFit";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 56; continue;
                case 10:
                    i2 = 15;
                    block = 56; continue;
                case 11:
                    o0 = "wavePeriod";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 56; continue;
                case 13:
                    i2 = 14;
                    block = 56; continue;
                case 14:
                    o0 = "waveOffset";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 56; continue;
                case 16:
                    i2 = 13;
                    block = 56; continue;
                case 17:
                    o0 = "alpha";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 56; continue;
                case 19:
                    i2 = 12;
                    block = 56; continue;
                case 20:
                    o0 = "transitionPathRotate";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 56; continue;
                case 22:
                    i2 = 11;
                    block = 56; continue;
                case 23:
                    o0 = "elevation";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 56; continue;
                case 25:
                    i2 = 10;
                    block = 56; continue;
                case 26:
                    o0 = "rotation";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    block = 56; continue;
                case 28:
                    i2 = 9;
                    block = 56; continue;
                case 29:
                    o0 = "scaleY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    block = 56; continue;
                case 31:
                    i2 = 8;
                    block = 56; continue;
                case 32:
                    o0 = "scaleX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 34; continue; }
                case 33:
                    block = 56; continue;
                case 34:
                    i2 = i1;
                    block = 56; continue;
                case 35:
                    o0 = "translationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    block = 56; continue;
                case 37:
                    i2 = 6;
                    block = 56; continue;
                case 38:
                    o0 = "translationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 40; continue; }
                case 39:
                    block = 56; continue;
                case 40:
                    i2 = 5;
                    block = 56; continue;
                case 41:
                    o0 = "translationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 43; continue; }
                case 42:
                    block = 56; continue;
                case 43:
                    i2 = 4;
                    block = 56; continue;
                case 44:
                    o0 = "rotationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 46; continue; }
                case 45:
                    block = 56; continue;
                case 46:
                    i2 = 3;
                    block = 56; continue;
                case 47:
                    o0 = "rotationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 49; continue; }
                case 48:
                    block = 56; continue;
                case 49:
                    i2 = 2;
                    block = 56; continue;
                case 50:
                    o0 = "transitionEasing";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 52; continue; }
                case 51:
                    block = 56; continue;
                case 52:
                    i2 = 1;
                    block = 56; continue;
                case 53:
                    o0 = "motionProgress";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 55; continue; }
                case 54:
                    block = 56; continue;
                case 55:
                    i2 = 0;
                    o2 = null;
                case 56:
                    switch (i2) {
                        case 0: block = 77; continue;
                        case 1: block = 76; continue;
                        case 2: block = 75; continue;
                        case 3: block = 74; continue;
                        case 4: block = 73; continue;
                        case 5: block = 72; continue;
                        case 6: block = 71; continue;
                        case 7: block = 70; continue;
                        case 8: block = 69; continue;
                        case 9: block = 68; continue;
                        case 10: block = 67; continue;
                        case 11: block = 66; continue;
                        case 12: block = 65; continue;
                        case 13: block = 64; continue;
                        case 14: block = 63; continue;
                        case 15: block = 62; continue;
                        case 16: block = 61; continue;
                        case 17: block = 58; continue;
                    }
                case 57:
                    block = 78; continue;
                case 58:
                    iA1 = (arg2 instanceof api.java.lang.Integer ? 1 : 0);
                    if (iA1 == 0) { block = 60; continue; }
                case 59:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveShape = iA1;
                    block = 78; continue;
                case 60:
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveShape = i1;
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mCustomWaveShape = arg1;
                    block = 78; continue;
                case 61:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWavePhase = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 62:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mCurveFit = iA1;
                    block = 78; continue;
                case 63:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWavePeriod = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 64:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mWaveOffset = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 65:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mAlpha = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 66:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionPathRotate = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 67:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mElevation = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 68:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotation = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 69:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleY = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 70:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mScaleX = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 71:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationZ = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 72:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationY = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 73:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTranslationX = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 74:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationY = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 75:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mRotationX = Float.intBitsToFloat(iA1);
                    block = 78; continue;
                case 76:
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mTransitionEasing = arg1;
                    block = 78; continue;
                case 77:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) self).mProgress = Float.intBitsToFloat(iA1);
                case 78:
                    return;
            }
        }
    }
}
