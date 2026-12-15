package lowered.androidx.constraintlayout.core.motion.key;

/** MotionKeyTimeCycle.java (androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) */
public final class MotionKeyTimeCycle {
    public static final int KEY_TYPE = 3;
    public static final String NAME = "KeyTimeCycle";
    public static final String TAG = "KeyTimeCycle";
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
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mCurveFit = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mAlpha = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mElevation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationZ = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mProgress = Float.intBitsToFloat(i0);
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape = i1;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mCustomWaveShape = o1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset = Float.intBitsToFloat(i0);
        i0 = 3;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mType = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom = o0;
        return;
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
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet.class);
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
                    o2 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
                    o1 = ((api.java.util.HashMap) o2).get(o1);
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    if (o6 == null) { block = 1; continue; }
                case 6:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet.class);
                    i5 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i8 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$CustomVarSet) o4).setPoint(i5, o6, Float.intBitsToFloat(i7), i8, Float.intBitsToFloat(i9));
                    block = 1; continue;
                case 7:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i5 = -1;
                    switch (i2) {
                        case -1249320806: block = 41; continue;
                        case -1249320805: block = 38; continue;
                        case -1249320804: block = 35; continue;
                        case -1225497657: block = 32; continue;
                        case -1225497656: block = 29; continue;
                        case -1225497655: block = 26; continue;
                        case -1001078227: block = 23; continue;
                        case -908189618: block = 21; continue;
                        case -908189617: block = 18; continue;
                        case -4379043: block = 15; continue;
                        case 92909918: block = 12; continue;
                        case 803192288: block = 9; continue;
                    }
                case 8:
                    i4 = i5;
                    block = 44; continue;
                case 9:
                    o2 = "pathRotate";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    i4 = 11;
                    block = 44; continue;
                case 12:
                    o2 = "alpha";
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
                    o2 = "scaleY";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    block = 8; continue;
                case 20:
                    i4 = 8;
                    block = 44; continue;
                case 21:
                    o2 = "scaleX";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 44; continue; }
                case 22:
                    block = 8; continue;
                case 23:
                    o2 = "progress";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 25; continue; }
                case 24:
                    block = 8; continue;
                case 25:
                    i4 = 6;
                    block = 44; continue;
                case 26:
                    o2 = "translationZ";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 28; continue; }
                case 27:
                    block = 8; continue;
                case 28:
                    i4 = 5;
                    block = 44; continue;
                case 29:
                    o2 = "translationY";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 31; continue; }
                case 30:
                    block = 8; continue;
                case 31:
                    i4 = 4;
                    block = 44; continue;
                case 32:
                    o2 = "translationX";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 != 0) { block = 34; continue; }
                case 33:
                    block = 8; continue;
                case 34:
                    i4 = 3;
                    block = 44; continue;
                case 35:
                    o2 = "rotationZ";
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
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o1);
                    block = 1; continue;
                case 46:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTransitionPathRotate);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 47:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTransitionPathRotate);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 48:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mAlpha);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 49:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mAlpha);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 50:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationZ);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 51:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationZ);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 52:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 53:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleY);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 54:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 55:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleX);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 56:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mProgress);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 57:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mProgress);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 58:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationZ);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 59:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationZ);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 60:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 61:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationY);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 62:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 63:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationX);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 64:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 65:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotation);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 66:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 67:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationY);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 68:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 69:
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationX);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod);
                    i7 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o3).setPoint(i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7, Float.intBitsToFloat(i8));
                    block = 1; continue;
                case 70:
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
        o0 = api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle.$allocate();
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) o0).$init();
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) o0).copy(self);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).$clone();
        return o0;
    }

    /** copy(Landroidx/constraintlayout/core/motion/key/MotionKey;)Landroidx/constraintlayout/core/motion/key/MotionKey; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).copy(arg1);
        return arg1;
    }

    /** copy(Landroidx/constraintlayout/core/motion/key/MotionKey;)Landroidx/constraintlayout/core/motion/key/MotionKeyTimeCycle; */
    public static Object copy$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$copy(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle.class);
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mTransitionEasing;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTransitionEasing = o0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mCurveFit;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mCurveFit = i0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mWaveShape;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mWavePeriod);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mWaveOffset);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mProgress);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mProgress = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mAlpha);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mAlpha = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mElevation);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mElevation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mRotation);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mTransitionPathRotate);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mRotationX);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mRotationY);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mScaleX);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mScaleY);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mTranslationX);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mTranslationY);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationY = Float.intBitsToFloat(i0);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) arg1).mTranslationZ);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationZ = Float.intBitsToFloat(iA1);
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
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "alpha";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "elevation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = "rotationZ";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "rotationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = "rotationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = "scaleX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    o0 = "scaleY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = "pathRotate";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = "translationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    o0 = "translationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationZ);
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
        int iA1 = 0;
        iA1 = api.androidx.constraintlayout.core.motion.utils.TypedValues$Cycle.getId(arg1);
        return iA1;
    }

    /** setValue(IF)Z */
    public static int setValue(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 315;
                    if (arg1 == i0) { block = 22; continue; }
                case 1:
                    i0 = 401;
                    if (arg1 == i0) { block = 21; continue; }
                case 2:
                    i0 = 403;
                    if (arg1 == i0) { block = 20; continue; }
                case 3:
                    i0 = 416;
                    if (arg1 == i0) { block = 19; continue; }
                case 4:
                    i0 = 423;
                    if (arg1 == i0) { block = 18; continue; }
                case 5:
                    i0 = 424;
                    if (arg1 == i0) { block = 17; continue; }
                case 6:
                    switch (arg1) {
                        case 304: block = 16; continue;
                        case 305: block = 15; continue;
                        case 306: block = 14; continue;
                        case 307: block = 13; continue;
                        case 308: block = 12; continue;
                        case 309: block = 11; continue;
                        case 310: block = 10; continue;
                        case 311: block = 9; continue;
                        case 312: block = 8; continue;
                    }
                case 7:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, Float.intBitsToFloat(bits2));
                    return arg1;
                case 8:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleY = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 9:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mScaleX = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 10:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotation = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 11:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationY = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 12:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mRotationX = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 13:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mElevation = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 14:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationZ = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 15:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationY = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 16:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTranslationX = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 17:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveOffset = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 18:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWavePeriod = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 19:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTransitionPathRotate = Float.intBitsToFloat(arg1);
                    block = 23; continue;
                case 20:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mAlpha = Float.intBitsToFloat(bits2);
                    block = 23; continue;
                case 21:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toInt(oA1);
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mCurveFit = arg1;
                    block = 23; continue;
                case 22:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKey) self).toFloat(oA1));
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mProgress = Float.intBitsToFloat(arg1);
                case 23:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(II)Z */
    public static int setValue$2(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 100;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 421;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 3:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape = arg2;
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition = arg2;
                case 5:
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
                    i0 = 420;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 421;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 3:
                    arg1 = 7;
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mWaveShape = arg1;
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mCustomWaveShape = arg2;
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) self).mTransitionEasing = arg2;
                case 5:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(IZ)Z */
    public static int setValue$4(Object self, int arg1, int arg2) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue$2(arg1, arg2);
        return arg1;
    }
}
