package lowered.androidx.constraintlayout.core.motion.key;

/** MotionKeyCycle.java (androidx.constraintlayout.core.motion.key.MotionKeyCycle) */
public final class MotionKeyCycle {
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

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTransitionEasing = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mCurveFit = i1;
        i1 = -1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveShape = i1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mCustomWaveShape = o0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePeriod = Float.intBitsToFloat(i0);
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveOffset = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePhase = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mProgress = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mAlpha = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mElevation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mScaleX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mScaleY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationZ = Float.intBitsToFloat(i0);
        i0 = 4;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mType = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom = o0;
        return;
    }

    /** addCycleValues(Ljava/util/HashMap;)V */
    public static void addCycleValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o14 = null, o15 = null, o18 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i16 = 0, i17 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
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
                    o5 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o0).mCustom;
                    o4 = ((api.java.util.HashMap) o5).get(o4);
                    o14 = o4;
                    o14 = bridge.Runtime.cast(o14, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    if (o14 == null) { block = 1; continue; }
                case 4:
                    i4 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o14).getType();
                    i5 = 901;
                    if (i4 == i5) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o3 = ((api.java.util.HashMap) o1).get(o3);
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                    if (o5 != null) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    i6 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o0).mFramePosition;
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mWaveShape;
                    o8 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mCustomWaveShape;
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mWavePeriod);
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mWaveOffset);
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mWavePhase);
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) o14).getValueToInterpolate());
                    i9 = -1;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o5).setPoint(i6, i7, o8, i9, Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), o14);
                    block = 1; continue;
                case 9:
                    i23 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).getValue(o3));
                    i4 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i23));
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    o3 = ((api.java.util.HashMap) o1).get(o3);
                    o15 = o3;
                    o15 = bridge.Runtime.cast(o15, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                    if (o15 != null) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    i3 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o0).mFramePosition;
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mWaveShape;
                    o5 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mCustomWaveShape;
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mWavePeriod);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mWaveOffset);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o0).mWavePhase);
                    i19 = -1;
                    i16 = i3;
                    i17 = i4;
                    o18 = o5;
                    i20 = i6;
                    i21 = i7;
                    i22 = i8;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o15).setPoint(i16, i17, o18, i19, Float.intBitsToFloat(i20), Float.intBitsToFloat(i21), Float.intBitsToFloat(i22), Float.intBitsToFloat(i23));
                    block = 1; continue;
                case 14:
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
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).$clone();
        return o0;
    }

    /** dump()V */
    public static void dump(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.java.lang.System.out;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "MotionKeyCycle{mWaveShape=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveShape;
        ((api.java.lang.StringBuilder) o1).append(i2);
        o2 = ", mWavePeriod=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePeriod);
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
        o2 = ", mWaveOffset=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveOffset);
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
        o2 = ", mWavePhase=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePhase);
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
        o2 = ", mRotation=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotation);
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
        i2 = 125;
        ((api.java.lang.StringBuilder) o1).append$3(i2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.io.PrintStream) o0).println(o1);
        return;
    }

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public static void getAttributeNames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "alpha";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "elevation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = "rotationZ";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "rotationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = "rotationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = "scaleX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mScaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    o0 = "scaleY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = "pathRotate";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = "translationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    o0 = "translationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    o0 = "translationZ";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 22:
                    o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 26; continue; }
                case 23:
                    o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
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
                        case -1581616630: block = 62; continue;
                        case -1310311125: block = 59; continue;
                        case -1249320806: block = 56; continue;
                        case -1249320805: block = 53; continue;
                        case -1249320804: block = 50; continue;
                        case -1225497657: block = 47; continue;
                        case -1225497656: block = 44; continue;
                        case -1225497655: block = 41; continue;
                        case -1019779949: block = 38; continue;
                        case -1001078227: block = 35; continue;
                        case -991726143: block = 32; continue;
                        case -987906986: block = 29; continue;
                        case -987906985: block = 26; continue;
                        case -908189618: block = 23; continue;
                        case -908189617: block = 20; continue;
                        case 92909918: block = 17; continue;
                        case 106629499: block = 14; continue;
                        case 579057826: block = 11; continue;
                        case 803192288: block = 8; continue;
                        case 1532805160: block = 5; continue;
                        case 1941332754: block = 2; continue;
                    }
                case 1:
                    iA1 = i1;
                    block = 65; continue;
                case 2:
                    o0 = "visibility";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    iA1 = 20;
                    block = 65; continue;
                case 5:
                    o0 = "waveShape";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    iA1 = 19;
                    block = 65; continue;
                case 8:
                    o0 = "pathRotate";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    iA1 = 18;
                    block = 65; continue;
                case 11:
                    o0 = "curveFit";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 1; continue;
                case 13:
                    iA1 = 17;
                    block = 65; continue;
                case 14:
                    o0 = "phase";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 1; continue;
                case 16:
                    iA1 = 16;
                    block = 65; continue;
                case 17:
                    o0 = "alpha";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 1; continue;
                case 19:
                    iA1 = 15;
                    block = 65; continue;
                case 20:
                    o0 = "scaleY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 1; continue;
                case 22:
                    iA1 = 14;
                    block = 65; continue;
                case 23:
                    o0 = "scaleX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 1; continue;
                case 25:
                    iA1 = 13;
                    block = 65; continue;
                case 26:
                    o0 = "pivotY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    block = 1; continue;
                case 28:
                    iA1 = 12;
                    block = 65; continue;
                case 29:
                    o0 = "pivotX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    block = 1; continue;
                case 31:
                    iA1 = 11;
                    block = 65; continue;
                case 32:
                    o0 = "period";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 34; continue; }
                case 33:
                    block = 1; continue;
                case 34:
                    iA1 = 10;
                    block = 65; continue;
                case 35:
                    o0 = "progress";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    block = 1; continue;
                case 37:
                    iA1 = 9;
                    block = 65; continue;
                case 38:
                    o0 = "offset";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 40; continue; }
                case 39:
                    block = 1; continue;
                case 40:
                    iA1 = 8;
                    block = 65; continue;
                case 41:
                    o0 = "translationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 43; continue; }
                case 42:
                    block = 1; continue;
                case 43:
                    iA1 = 7;
                    block = 65; continue;
                case 44:
                    o0 = "translationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 46; continue; }
                case 45:
                    block = 1; continue;
                case 46:
                    iA1 = 6;
                    block = 65; continue;
                case 47:
                    o0 = "translationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 49; continue; }
                case 48:
                    block = 1; continue;
                case 49:
                    iA1 = 5;
                    block = 65; continue;
                case 50:
                    o0 = "rotationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 52; continue; }
                case 51:
                    block = 1; continue;
                case 52:
                    iA1 = 4;
                    block = 65; continue;
                case 53:
                    o0 = "rotationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 55; continue; }
                case 54:
                    block = 1; continue;
                case 55:
                    iA1 = 3;
                    block = 65; continue;
                case 56:
                    o0 = "rotationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 58; continue; }
                case 57:
                    block = 1; continue;
                case 58:
                    iA1 = 2;
                    block = 65; continue;
                case 59:
                    o0 = "easing";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 61; continue; }
                case 60:
                    block = 1; continue;
                case 61:
                    iA1 = 1;
                    block = 65; continue;
                case 62:
                    o0 = "customWave";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 64; continue; }
                case 63:
                    block = 1; continue;
                case 64:
                    iA1 = 0;
                    arg1 = null;
                case 65:
                    switch (iA1) {
                        case 0: block = 87; continue;
                        case 1: block = 86; continue;
                        case 2: block = 85; continue;
                        case 3: block = 84; continue;
                        case 4: block = 83; continue;
                        case 5: block = 82; continue;
                        case 6: block = 81; continue;
                        case 7: block = 80; continue;
                        case 8: block = 79; continue;
                        case 9: block = 78; continue;
                        case 10: block = 77; continue;
                        case 11: block = 76; continue;
                        case 12: block = 75; continue;
                        case 13: block = 74; continue;
                        case 14: block = 73; continue;
                        case 15: block = 72; continue;
                        case 16: block = 71; continue;
                        case 17: block = 70; continue;
                        case 18: block = 69; continue;
                        case 19: block = 68; continue;
                        case 20: block = 67; continue;
                    }
                case 66:
                    return i1;
                case 67:
                    iA1 = 402;
                    return iA1;
                case 68:
                    iA1 = 421;
                    return iA1;
                case 69:
                    iA1 = 416;
                    return iA1;
                case 70:
                    iA1 = 401;
                    return iA1;
                case 71:
                    iA1 = 425;
                    return iA1;
                case 72:
                    iA1 = 403;
                    return iA1;
                case 73:
                    iA1 = 312;
                    return iA1;
                case 74:
                    iA1 = 311;
                    return iA1;
                case 75:
                    iA1 = 314;
                    return iA1;
                case 76:
                    iA1 = 313;
                    return iA1;
                case 77:
                    iA1 = 423;
                    return iA1;
                case 78:
                    iA1 = 315;
                    return iA1;
                case 79:
                    iA1 = 424;
                    return iA1;
                case 80:
                    iA1 = 306;
                    return iA1;
                case 81:
                    iA1 = 305;
                    return iA1;
                case 82:
                    iA1 = 304;
                    return iA1;
                case 83:
                    iA1 = 310;
                    return iA1;
                case 84:
                    iA1 = 309;
                    return iA1;
                case 85:
                    iA1 = 308;
                    return iA1;
                case 86:
                    iA1 = 420;
                    return iA1;
                case 87:
                    iA1 = 422;
                    return iA1;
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
                        case -1249320804: block = 35; continue;
                        case -1225497657: block = 32; continue;
                        case -1225497656: block = 29; continue;
                        case -1225497655: block = 26; continue;
                        case -1019779949: block = 23; continue;
                        case -1001078227: block = 20; continue;
                        case -908189618: block = 17; continue;
                        case -908189617: block = 14; continue;
                        case -4379043: block = 11; continue;
                        case 92909918: block = 8; continue;
                        case 106629499: block = 5; continue;
                        case 803192288: block = 2; continue;
                    }
                case 1:
                    block = 44; continue;
                case 2:
                    o0 = "pathRotate";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 44; continue;
                case 4:
                    i1 = 13;
                    block = 44; continue;
                case 5:
                    o0 = "phase";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 44; continue;
                case 7:
                    i1 = 12;
                    block = 44; continue;
                case 8:
                    o0 = "alpha";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 44; continue;
                case 10:
                    i1 = 11;
                    block = 44; continue;
                case 11:
                    o0 = "elevation";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 44; continue;
                case 13:
                    i1 = 10;
                    block = 44; continue;
                case 14:
                    o0 = "scaleY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 44; continue;
                case 16:
                    i1 = 9;
                    block = 44; continue;
                case 17:
                    o0 = "scaleX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 44; continue;
                case 19:
                    i1 = 8;
                    block = 44; continue;
                case 20:
                    o0 = "progress";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 44; continue;
                case 22:
                    i1 = 7;
                    block = 44; continue;
                case 23:
                    o0 = "offset";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 44; continue;
                case 25:
                    i1 = 6;
                    block = 44; continue;
                case 26:
                    o0 = "translationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    block = 44; continue;
                case 28:
                    i1 = 5;
                    block = 44; continue;
                case 29:
                    o0 = "translationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    block = 44; continue;
                case 31:
                    i1 = 4;
                    block = 44; continue;
                case 32:
                    o0 = "translationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 34; continue; }
                case 33:
                    block = 44; continue;
                case 34:
                    i1 = 3;
                    block = 44; continue;
                case 35:
                    o0 = "rotationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    block = 44; continue;
                case 37:
                    i1 = 2;
                    block = 44; continue;
                case 38:
                    o0 = "rotationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 40; continue; }
                case 39:
                    block = 44; continue;
                case 40:
                    i1 = 1;
                    block = 44; continue;
                case 41:
                    o0 = "rotationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    i1 = 0;
                    o1 = null;
                case 44:
                    switch (i1) {
                        case 0: block = 59; continue;
                        case 1: block = 58; continue;
                        case 2: block = 57; continue;
                        case 3: block = 56; continue;
                        case 4: block = 55; continue;
                        case 5: block = 54; continue;
                        case 6: block = 53; continue;
                        case 7: block = 52; continue;
                        case 8: block = 51; continue;
                        case 9: block = 50; continue;
                        case 10: block = 49; continue;
                        case 11: block = 48; continue;
                        case 12: block = 47; continue;
                        case 13: block = 46; continue;
                    }
                case 45:
                    iA1 = 0x7fc00000;
                    return Float.intBitsToFloat(iA1);
                case 46:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTransitionPathRotate);
                    return Float.intBitsToFloat(iA1);
                case 47:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePhase);
                    return Float.intBitsToFloat(iA1);
                case 48:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mAlpha);
                    return Float.intBitsToFloat(iA1);
                case 49:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mElevation);
                    return Float.intBitsToFloat(iA1);
                case 50:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mScaleY);
                    return Float.intBitsToFloat(iA1);
                case 51:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mScaleX);
                    return Float.intBitsToFloat(iA1);
                case 52:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mProgress);
                    return Float.intBitsToFloat(iA1);
                case 53:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveOffset);
                    return Float.intBitsToFloat(iA1);
                case 54:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationZ);
                    return Float.intBitsToFloat(iA1);
                case 55:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationY);
                    return Float.intBitsToFloat(iA1);
                case 56:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationX);
                    return Float.intBitsToFloat(iA1);
                case 57:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotation);
                    return Float.intBitsToFloat(iA1);
                case 58:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotationY);
                    return Float.intBitsToFloat(iA1);
                case 59:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotationX);
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** printAttributes()V */
    public static void printAttributes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).getAttributeNames(o0);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = " ------------- ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " -------------";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.log(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "MotionKeyCycle{Shape=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveShape;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ", Period=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePeriod);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
                    o2 = ", Offset=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveOffset);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
                    o2 = ", Phase=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePhase);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
                    i2 = 125;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.log(o1);
                    i1 = 0;
                    o1 = null;
                    o2 = new api.java.lang.String[i1];
                    o0 = ((api.java.util.HashSet) o0).toArray(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i1];
                    api.androidx.constraintlayout.core.motion.utils.TypedValues$Attributes.getId(o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = ((Object[]) o0)[i1];
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ":";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((Object[]) o0)[i1];
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).getValue(o3));
                    ((api.java.lang.StringBuilder) o2).append(Float.intBitsToFloat(i3));
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.log(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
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
                    i0 = 315;
                    if (arg1 == i0) { block = 20; continue; }
                case 1:
                    i0 = 403;
                    if (arg1 == i0) { block = 19; continue; }
                case 2:
                    i0 = 416;
                    if (arg1 == i0) { block = 18; continue; }
                case 3:
                    switch (arg1) {
                        case 304: block = 17; continue;
                        case 305: block = 16; continue;
                        case 306: block = 15; continue;
                        case 307: block = 14; continue;
                        case 308: block = 13; continue;
                        case 309: block = 12; continue;
                        case 310: block = 11; continue;
                        case 311: block = 10; continue;
                        case 312: block = 9; continue;
                    }
                case 4:
                    switch (arg1) {
                        case 423: block = 8; continue;
                        case 424: block = 7; continue;
                        case 425: block = 6; continue;
                    }
                case 5:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, Float.intBitsToFloat(bits2));
                    return arg1;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePhase = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveOffset = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 8:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWavePeriod = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 9:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mScaleY = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 10:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mScaleX = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 11:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotation = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 12:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotationY = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 13:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mRotationX = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 14:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mElevation = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 15:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationZ = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 16:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationY = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 17:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTranslationX = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 18:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTransitionPathRotate = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 19:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mAlpha = Float.intBitsToFloat(bits2);
                    block = 21; continue;
                case 20:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mProgress = Float.intBitsToFloat(bits2);
                case 21:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(II)Z */
    public static int setValue$2(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 401;
                    i1 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 421;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits((float) arg2);
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).setValue(arg1, Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mWaveShape = arg2;
                    return i1;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mCurveFit = arg2;
                    return i1;
            }
        }
    }

    /** setValue(ILjava/lang/String;)Z */
    public static int setValue$3(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 420;
                    i1 = 1;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 422;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 3:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mCustomWaveShape = arg2;
                    return i1;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) self).mTransitionEasing = arg2;
                    return i1;
            }
        }
    }
}
