package lowered.androidx.constraintlayout.motion.widget;

/** KeyAttributes.java (androidx.constraintlayout.motion.widget.KeyAttributes) */
public final class KeyAttributes {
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
    public boolean mVisibility;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mVisibility = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mAlpha = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mElevation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotation = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationZ = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mProgress = Float.intBitsToFloat(i0);
        i0 = 1;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mType = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints = o0;
        return;
    }

    /** access$000(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mAlpha);
        return Float.intBitsToFloat(iA0);
    }

    /** access$002(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$002(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mAlpha = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$100(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mElevation);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1000(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$1000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mScaleY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1002(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$1002(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mScaleY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$102(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$102(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mElevation = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1100(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$1100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTransitionPathRotate);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1102(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$1102(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTransitionPathRotate = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1200(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$1200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1202(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$1202(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1300(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1302(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$1302(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1400(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$1400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationZ);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1402(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$1402(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationZ = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$1500(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$1500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mProgress);
        return Float.intBitsToFloat(iA0);
    }

    /** access$1502(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$1502(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mProgress = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$200(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotation);
        return Float.intBitsToFloat(iA0);
    }

    /** access$202(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$202(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotation = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$300(Landroidx/constraintlayout/motion/widget/KeyAttributes;)I */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mCurveFit;
        return iA0;
    }

    /** access$302(Landroidx/constraintlayout/motion/widget/KeyAttributes;I)I */
    public static int access$302(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mCurveFit = arg2;
        return arg2;
    }

    /** access$400(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mScaleX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$402(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$402(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mScaleX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$500(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotationX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$502(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$502(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotationX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$600(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotationY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$602(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$602(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotationY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$700(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mPivotX);
        return Float.intBitsToFloat(iA0);
    }

    /** access$702(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$702(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mPivotX = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$800(Landroidx/constraintlayout/motion/widget/KeyAttributes;)F */
    public static float access$800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mPivotY);
        return Float.intBitsToFloat(iA0);
    }

    /** access$802(Landroidx/constraintlayout/motion/widget/KeyAttributes;F)F */
    public static float access$802(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mPivotY = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$902(Landroidx/constraintlayout/motion/widget/KeyAttributes;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$902(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTransitionEasing = arg2;
        return arg2;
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
                    o3 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    o1 = ((api.java.util.HashMap) o3).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (o1 == null) { block = 1; continue; }
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.utils.ViewSpline$CustomSet.class);
                    i3 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$CustomSet) o2).setPoint(i3, o1);
                    block = 1; continue;
                case 7:
                    i3 = ((api.java.lang.String) o1).$hashCode();
                    i5 = -1;
                    switch (i3) {
                        case -1249320806: block = 47; continue;
                        case -1249320805: block = 44; continue;
                        case -1225497657: block = 41; continue;
                        case -1225497656: block = 38; continue;
                        case -1225497655: block = 35; continue;
                        case -1001078227: block = 32; continue;
                        case -908189618: block = 29; continue;
                        case -908189617: block = 27; continue;
                        case -760884510: block = 24; continue;
                        case -760884509: block = 21; continue;
                        case -40300674: block = 18; continue;
                        case -4379043: block = 15; continue;
                        case 37232917: block = 12; continue;
                        case 92909918: block = 9; continue;
                    }
                case 8:
                    i4 = i5;
                    block = 50; continue;
                case 9:
                    o3 = "alpha";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    i4 = 13;
                    block = 50; continue;
                case 12:
                    o3 = "transitionPathRotate";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    block = 8; continue;
                case 14:
                    i4 = 12;
                    block = 50; continue;
                case 15:
                    o3 = "elevation";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    block = 8; continue;
                case 17:
                    i4 = 11;
                    block = 50; continue;
                case 18:
                    o3 = "rotation";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    block = 8; continue;
                case 20:
                    i4 = 10;
                    block = 50; continue;
                case 21:
                    o3 = "transformPivotY";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    block = 8; continue;
                case 23:
                    i4 = 9;
                    block = 50; continue;
                case 24:
                    o3 = "transformPivotX";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    block = 8; continue;
                case 26:
                    i4 = 8;
                    block = 50; continue;
                case 27:
                    o3 = "scaleY";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 50; continue; }
                case 28:
                    block = 8; continue;
                case 29:
                    o3 = "scaleX";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 31; continue; }
                case 30:
                    block = 8; continue;
                case 31:
                    i4 = 6;
                    block = 50; continue;
                case 32:
                    o3 = "progress";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 34; continue; }
                case 33:
                    block = 8; continue;
                case 34:
                    i4 = 5;
                    block = 50; continue;
                case 35:
                    o3 = "translationZ";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 37; continue; }
                case 36:
                    block = 8; continue;
                case 37:
                    i4 = 4;
                    block = 50; continue;
                case 38:
                    o3 = "translationY";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    block = 8; continue;
                case 40:
                    i4 = 3;
                    block = 50; continue;
                case 41:
                    o3 = "translationX";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 43; continue; }
                case 42:
                    block = 8; continue;
                case 43:
                    i4 = 2;
                    block = 50; continue;
                case 44:
                    o3 = "rotationY";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 46; continue; }
                case 45:
                    block = 8; continue;
                case 46:
                    i4 = 1;
                    block = 50; continue;
                case 47:
                    o3 = "rotationX";
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 49; continue; }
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
                    block = 1; continue;
                case 52:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mAlpha);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 53:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mAlpha);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 54:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTransitionPathRotate);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 55:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTransitionPathRotate);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 56:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mElevation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 57:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mElevation);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 58:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 59:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotation);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 60:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 61:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 62:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 63:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 64:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 65:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 66:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 67:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 68:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mProgress);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 69:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mProgress);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 70:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationZ);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 71:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationZ);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 72:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 73:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 74:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 75:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 76:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 77:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationY);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 78:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 1; continue; }
                case 79:
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationX);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(i1, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 80:
                    return;
            }
        }
    }

    /** clone()Landroidx/constraintlayout/motion/widget/Key; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.widget.KeyAttributes.$allocate();
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o0).$init();
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) o0).copy(self);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).$clone();
        return o0;
    }

    /** copy(Landroidx/constraintlayout/motion/widget/Key;)Landroidx/constraintlayout/motion/widget/Key; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$parent$copy(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.KeyAttributes.class);
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mCurveFit;
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit = i0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mVisibility;
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mVisibility = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mAlpha);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mAlpha = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mElevation);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mElevation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotation);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotation = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotationX);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mRotationY);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mPivotX);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mPivotY);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTransitionPathRotate);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTransitionPathRotate = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mScaleX);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mScaleY);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationX);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationY);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mTranslationZ);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationZ = Float.intBitsToFloat(i0);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) arg1).mProgress);
        ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mProgress = Float.intBitsToFloat(iA1);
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
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "alpha";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "elevation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = "rotation";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = "rotationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = "rotationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = "transformPivotX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    o0 = "transformPivotY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = "translationX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = "translationY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    o0 = "translationZ";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    o0 = "transitionPathRotate";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 22:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    o0 = "scaleX";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 24:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    o0 = "scaleY";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 26:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    o0 = "progress";
                    ((api.java.util.HashSet) arg1).add(o0);
                case 28:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 32; continue; }
                case 29:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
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
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
        return i0;
    }

    /** load(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void load(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.R$styleable.KeyAttribute;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        api.androidx.constraintlayout.motion.widget.KeyAttributes$Loader.read(self, arg1);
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
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mAlpha);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "alpha";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mElevation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "elevation";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotation);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotation";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotationX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "rotationY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "transformPivotX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "transformPivotY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 20:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationZ);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "translationZ";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 22:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTransitionPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "transitionPathRotate";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 24:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "scaleX";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 26:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "scaleY";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 28:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "progress";
                    ((api.java.util.HashMap) arg1).put(o1, o0);
                case 30:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 34; continue; }
                case 31:
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 32:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "CUSTOM,";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    i2 = ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.HashMap) arg1).put(o1, o2);
                    block = 32; continue;
                case 34:
                    return;
            }
        }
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
                        case -1913008125: block = 50; continue;
                        case -1812823328: block = 47; continue;
                        case -1249320806: block = 44; continue;
                        case -1249320805: block = 41; continue;
                        case -1225497657: block = 38; continue;
                        case -1225497656: block = 35; continue;
                        case -1225497655: block = 32; continue;
                        case -908189618: block = 29; continue;
                        case -908189617: block = 26; continue;
                        case -760884510: block = 23; continue;
                        case -760884509: block = 20; continue;
                        case -40300674: block = 17; continue;
                        case -4379043: block = 14; continue;
                        case 37232917: block = 11; continue;
                        case 92909918: block = 8; continue;
                        case 579057826: block = 5; continue;
                        case 1941332754: block = 2; continue;
                    }
                case 1:
                    block = 53; continue;
                case 2:
                    o0 = "visibility";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 53; continue;
                case 4:
                    i1 = 16;
                    block = 53; continue;
                case 5:
                    o0 = "curveFit";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 53; continue;
                case 7:
                    i1 = 15;
                    block = 53; continue;
                case 8:
                    o0 = "alpha";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 53; continue;
                case 10:
                    i1 = 14;
                    block = 53; continue;
                case 11:
                    o0 = "transitionPathRotate";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 53; continue;
                case 13:
                    i1 = 13;
                    block = 53; continue;
                case 14:
                    o0 = "elevation";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 53; continue;
                case 16:
                    i1 = 12;
                    block = 53; continue;
                case 17:
                    o0 = "rotation";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 53; continue;
                case 19:
                    i1 = 11;
                    block = 53; continue;
                case 20:
                    o0 = "transformPivotY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 53; continue;
                case 22:
                    i1 = 10;
                    block = 53; continue;
                case 23:
                    o0 = "transformPivotX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 53; continue;
                case 25:
                    i1 = 9;
                    block = 53; continue;
                case 26:
                    o0 = "scaleY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    block = 53; continue;
                case 28:
                    i1 = 8;
                    block = 53; continue;
                case 29:
                    o0 = "scaleX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    block = 53; continue;
                case 31:
                    i1 = 7;
                    block = 53; continue;
                case 32:
                    o0 = "translationZ";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 34; continue; }
                case 33:
                    block = 53; continue;
                case 34:
                    i1 = 6;
                    block = 53; continue;
                case 35:
                    o0 = "translationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    block = 53; continue;
                case 37:
                    i1 = 5;
                    block = 53; continue;
                case 38:
                    o0 = "translationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 40; continue; }
                case 39:
                    block = 53; continue;
                case 40:
                    i1 = 4;
                    block = 53; continue;
                case 41:
                    o0 = "rotationY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 43; continue; }
                case 42:
                    block = 53; continue;
                case 43:
                    i1 = 3;
                    block = 53; continue;
                case 44:
                    o0 = "rotationX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 46; continue; }
                case 45:
                    block = 53; continue;
                case 46:
                    i1 = 2;
                    block = 53; continue;
                case 47:
                    o0 = "transitionEasing";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 49; continue; }
                case 48:
                    block = 53; continue;
                case 49:
                    i1 = 1;
                    block = 53; continue;
                case 50:
                    o0 = "motionProgress";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 52; continue; }
                case 51:
                    block = 53; continue;
                case 52:
                    i1 = 0;
                    o1 = null;
                case 53:
                    switch (i1) {
                        case 0: block = 71; continue;
                        case 1: block = 70; continue;
                        case 2: block = 69; continue;
                        case 3: block = 68; continue;
                        case 4: block = 67; continue;
                        case 5: block = 66; continue;
                        case 6: block = 65; continue;
                        case 7: block = 64; continue;
                        case 8: block = 63; continue;
                        case 9: block = 62; continue;
                        case 10: block = 61; continue;
                        case 11: block = 60; continue;
                        case 12: block = 59; continue;
                        case 13: block = 58; continue;
                        case 14: block = 57; continue;
                        case 15: block = 56; continue;
                        case 16: block = 55; continue;
                    }
                case 54:
                    block = 72; continue;
                case 55:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toBoolean(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mVisibility = iA1;
                    block = 72; continue;
                case 56:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mCurveFit = iA1;
                    block = 72; continue;
                case 57:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mAlpha = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 58:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTransitionPathRotate = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 59:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mElevation = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 60:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotation = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 61:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotY = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 62:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mPivotX = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 63:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleY = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 64:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mScaleX = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 65:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationZ = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 66:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationY = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 67:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTranslationX = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 68:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationY = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 69:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mRotationX = Float.intBitsToFloat(iA1);
                    block = 72; continue;
                case 70:
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mTransitionEasing = arg1;
                    block = 72; continue;
                case 71:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyAttributes) self).mProgress = Float.intBitsToFloat(iA1);
                case 72:
                    return;
            }
        }
    }
}
