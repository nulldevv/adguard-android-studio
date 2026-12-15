package lowered.androidx.constraintlayout.core.motion.key;

/** MotionKeyAttributes.java (androidx.constraintlayout.core.motion.key.MotionKeyAttributes) */
public final class MotionKeyAttributes {
    public static final boolean DEBUG = false;
    public static final int KEY_TYPE = 1;
    public static final String NAME = "KeyAttribute";
    public static final String TAG = "KeyAttributes";
    public float mAlpha;
    public int mCurveFit;
    public float mElevation;
    public float mPivotX;
    public float mPivotY;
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
    public int mVisibility;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mVisibility = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mAlpha = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mElevation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationZ = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mProgress = Float.intBitsToFloat(i0);
        i0 = 1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mType = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom = o0;
        return;
    }

    /** getFloatValue(I)F */
    public static float getFloatValue(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 100;
                    if (arg1 == i0) { block = 17; continue; }
                case 1:
                    switch (arg1) {
                        case 303: block = 16; continue;
                        case 304: block = 15; continue;
                        case 305: block = 14; continue;
                        case 306: block = 13; continue;
                        case 307: block = 12; continue;
                        case 308: block = 11; continue;
                        case 309: block = 10; continue;
                        case 310: block = 9; continue;
                        case 311: block = 8; continue;
                        case 312: block = 7; continue;
                        case 313: block = 6; continue;
                        case 314: block = 5; continue;
                        case 315: block = 4; continue;
                        case 316: block = 3; continue;
                    }
                case 2:
                    arg1 = 0x7fc00000;
                    return Float.intBitsToFloat(arg1);
                case 3:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionPathRotate);
                    return Float.intBitsToFloat(arg1);
                case 4:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mProgress);
                    return Float.intBitsToFloat(arg1);
                case 5:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotY);
                    return Float.intBitsToFloat(arg1);
                case 6:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotX);
                    return Float.intBitsToFloat(arg1);
                case 7:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleY);
                    return Float.intBitsToFloat(arg1);
                case 8:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleX);
                    return Float.intBitsToFloat(arg1);
                case 9:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotation);
                    return Float.intBitsToFloat(arg1);
                case 10:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationY);
                    return Float.intBitsToFloat(arg1);
                case 11:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationX);
                    return Float.intBitsToFloat(arg1);
                case 12:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mElevation);
                    return Float.intBitsToFloat(arg1);
                case 13:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationZ);
                    return Float.intBitsToFloat(arg1);
                case 14:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationY);
                    return Float.intBitsToFloat(arg1);
                case 15:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationX);
                    return Float.intBitsToFloat(arg1);
                case 16:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mAlpha);
                    return Float.intBitsToFloat(arg1);
                case 17:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** addValues(Ljava/util/HashMap;)V */
    public static void addValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.HashMap) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 80; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.java.util.HashMap) arg1).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = "CUSTOM";
                    i3 = ((api.java.lang.String) o1).startsWith(o3);
                    i4 = 7;
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.lang.String) o1).substring(i4);
                    o3 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
                    o1 = ((api.java.util.HashMap) o3).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    if (o1 == null) { block = 1; continue; }
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline.class);
                    i3 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) o2).setPoint(i3, o1);
                    block = 1; continue;
                case 7:
                    i3 = ((api.java.lang.String) o1).$hashCode();
                    i5 = -1;
                    switch (i3) {
                        case -1249320806: block = 47; continue;
                        case -1249320805: block = 44; continue;
                        case -1249320804: block = 41; continue;
                        case -1225497657: block = 38; continue;
                        case -1225497656: block = 35; continue;
                        case -1225497655: block = 32; continue;
                        case -1001078227: block = 29; continue;
                        case -987906986: block = 27; continue;
                        case -987906985: block = 24; continue;
                        case -908189618: block = 21; continue;
                        case -908189617: block = 18; continue;
                        case -4379043: block = 15; continue;
                        case 92909918: block = 12; continue;
                        case 803192288: block = 9; continue;
                    }
                case 8:
                    i4 = i5;
                    block = 50; continue;
                case 9:
                    o3 = "pathRotate";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 11; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    i4 = 13;
                    block = 50; continue;
                case 12:
                    o3 = "alpha";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    block = 8; continue;
                case 14:
                    i4 = 12;
                    block = 50; continue;
                case 15:
                    o3 = "elevation";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 17; continue; }
                case 16:
                    block = 8; continue;
                case 17:
                    i4 = 11;
                    block = 50; continue;
                case 18:
                    o3 = "scaleY";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 20; continue; }
                case 19:
                    block = 8; continue;
                case 20:
                    i4 = 10;
                    block = 50; continue;
                case 21:
                    o3 = "scaleX";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 23; continue; }
                case 22:
                    block = 8; continue;
                case 23:
                    i4 = 9;
                    block = 50; continue;
                case 24:
                    o3 = "pivotY";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 26; continue; }
                case 25:
                    block = 8; continue;
                case 26:
                    i4 = 8;
                    block = 50; continue;
                case 27:
                    o3 = "pivotX";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 50; continue; }
                case 28:
                    block = 8; continue;
                case 29:
                    o3 = "progress";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 31; continue; }
                case 30:
                    block = 8; continue;
                case 31:
                    i4 = 6;
                    block = 50; continue;
                case 32:
                    o3 = "translationZ";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 34; continue; }
                case 33:
                    block = 8; continue;
                case 34:
                    i4 = 5;
                    block = 50; continue;
                case 35:
                    o3 = "translationY";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 37; continue; }
                case 36:
                    block = 8; continue;
                case 37:
                    i4 = 4;
                    block = 50; continue;
                case 38:
                    o3 = "translationX";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 40; continue; }
                case 39:
                    block = 8; continue;
                case 40:
                    i4 = 3;
                    block = 50; continue;
                case 41:
                    o3 = "rotationZ";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 43; continue; }
                case 42:
                    block = 8; continue;
                case 43:
                    i4 = 2;
                    block = 50; continue;
                case 44:
                    o3 = "rotationY";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 46; continue; }
                case 45:
                    block = 8; continue;
                case 46:
                    i4 = 1;
                    block = 50; continue;
                case 47:
                    o3 = "rotationX";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 49; continue; }
                case 48:
                    block = 8; continue;
                case 49:
                    i4 = 0;
                    o4 = null;
                case 50:
                    switch (i4) {
                        case 0: block = 78; continue;
                        case 1: block = 76; continue;
                        case 2: block = 74; continue;
                        case 3: block = 72; continue;
                        case 4: block = 70; continue;
                        case 5: block = 68; continue;
                        case 6: block = 66; continue;
                        case 7: block = 64; continue;
                        case 8: block = 62; continue;
                        case 9: block = 60; continue;
                        case 10: block = 58; continue;
                        case 11: block = 56; continue;
                        case 12: block = 54; continue;
                        case 13: block = 52; continue;
                    }
                case 51:
                    o2 = api.java.lang.System.err;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "not supported by KeyAttributes ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.PrintStream) o2).println(o1);
                    block = 1; continue;
                case 52:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionPathRotate);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 53:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionPathRotate);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 54:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mAlpha);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 55:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mAlpha);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 56:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mElevation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 57:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mElevation);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 58:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 59:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 60:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 61:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 62:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 63:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 64:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 65:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 66:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mProgress);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 67:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mProgress);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 68:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationZ);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 69:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationZ);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 70:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 71:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 72:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 73:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 74:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 75:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotation);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 76:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 77:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 78:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 79:
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 80:
                    return;
            }
        }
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
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).$clone();
        return o0;
    }

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public static void getAttributeNames(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "alpha";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "elevation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = "rotationZ";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "rotationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = "rotationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = "pivotX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    o0 = "pivotY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = "translationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = "translationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    o0 = "translationZ";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    o0 = "pathRotate";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 22:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    o0 = "scaleX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 24:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    o0 = "scaleY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 26:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    o0 = "progress";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 28:
                    o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 32; continue; }
                case 29:
                    o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 30:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "CUSTOM,";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.util.HashSet) arg1).add(o1);
                    block = 30; continue;
                case 32:
                    return;
            }
        }
    }

    /** getCurveFit()I */
    public static int getCurveFit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
        return i0;
    }

    /** getId(Ljava/lang/String;)I */
    public static int getId(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.constraintlayout.core.motion.utils.TypedValues$Attributes.getId(arg1);
        return iA1;
    }

    /** printAttributes()V */
    public static void printAttributes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).getAttributeNames(o0);
                    o1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = " ------------- ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
                    ((api.java.lang.StringBuilder) o2).append(i3);
                    o3 = " -------------";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(o2);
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
                    i2 = api.androidx.constraintlayout.core.motion.utils.TypedValues$Attributes.getId(o2);
                    o3 = api.java.lang.System.out;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ((Object[]) o0)[i1];
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ":";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).getFloatValue(i2));
                    ((api.java.lang.StringBuilder) o4).append(Float.intBitsToFloat(i2));
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.io.PrintStream) o3).println(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setInterpolation(Ljava/util/HashMap;)V */
    public static void setInterpolation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "alpha";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "elevation";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotationZ";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotationX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotationY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "pivotX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "pivotY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationZ";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "pathRotate";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 22:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "scaleX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 24:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "scaleY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 26:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "progress";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 28:
                    o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 32; continue; }
                case 29:
                    o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 30:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "CUSTOM,";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    i2 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.HashMap) arg1).put(o1, o2);
                    block = 30; continue;
                case 32:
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
                    i0 = 100;
                    if (arg1 == i0) { block = 17; continue; }
                case 1:
                    switch (arg1) {
                        case 303: block = 16; continue;
                        case 304: block = 15; continue;
                        case 305: block = 14; continue;
                        case 306: block = 13; continue;
                        case 307: block = 12; continue;
                        case 308: block = 11; continue;
                        case 309: block = 10; continue;
                        case 310: block = 9; continue;
                        case 311: block = 8; continue;
                        case 312: block = 7; continue;
                        case 313: block = 6; continue;
                        case 314: block = 5; continue;
                        case 315: block = 4; continue;
                        case 316: block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, Float.intBitsToFloat(bits2));
                    return arg1;
                case 3:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionPathRotate = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mProgress = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotY = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mPivotX = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleY = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 8:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mScaleX = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 9:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotation = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 10:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationY = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 11:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mRotationX = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 12:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mElevation = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 13:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationZ = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 14:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationY = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 15:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTranslationX = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 16:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mAlpha = Float.intBitsToFloat(bits2);
                    block = 18; continue;
                case 17:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionPathRotate = Float.intBitsToFloat(bits2);
                case 18:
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
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 301;
                    if (arg1 == i0) { block = 6; continue; }
                case 2:
                    i0 = 302;
                    if (arg1 == i0) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).setValue(arg1, arg2);
                    if (i0 != 0) { block = 8; continue; }
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mVisibility = arg2;
                    block = 8; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mCurveFit = arg2;
                    block = 8; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition = arg2;
                case 8:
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
                    i0 = 101;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 317;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 3:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes) self).mTransitionEasing = arg2;
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mTargetString = arg2;
                case 5:
                    arg1 = 1;
                    return arg1;
            }
        }
    }
}
