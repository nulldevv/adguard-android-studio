package lowered.androidx.constraintlayout.core.motion.key;

/** androidx.constraintlayout.core.motion.key.MotionKeyPosition */
public final class MotionKeyPosition {
    public static final int KEY_TYPE = 2;
    public static final String NAME = "KeyPosition";
    public static final float SELECTION_SLOPE = 0x1.4000000000000p+4f;
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    public float mAltPercentX;
    public float mAltPercentY;
    public float mCalculatedPositionX;
    public float mCalculatedPositionY;
    public int mCurveFit;
    public int mDrawPath;
    public int mPathMotionArc;
    public float mPercentHeight;
    public float mPercentWidth;
    public float mPercentX;
    public float mPercentY;
    public int mPositionType;
    public String mTransitionEasing;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$init();
        i0 = api.androidx.constraintlayout.core.motion.key.MotionKey.UNSET;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCurveFit = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mTransitionEasing = o1;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPathMotionArc = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mDrawPath = i0;
        i1 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentWidth = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentHeight = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentY = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mAltPercentX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mAltPercentY = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPositionType = i0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(i1);
        i0 = 2;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mType = i0;
        return;
    }

    /** calcCartesianPosition(FFFF)V */
    public static void calcCartesianPosition(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentX);
                case 3:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mAltPercentY);
                    i2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mAltPercentY);
                case 6:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentY);
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i3));
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i3 = i1;
                    block = 9; continue;
                case 8:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentY);
                case 9:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mAltPercentX);
                    i4 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i4));
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mAltPercentX);
                case 12:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits3));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits4));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i1));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(bits1);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i2));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(i3));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits4));
                    bits1 = (int) Float.intBitsToFloat(bits2);
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(bits1);
                    return;
            }
        }
    }

    /** calcPathPosition(FFFF)V */
    public static void calcPathPosition(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int i0 = 0, i1 = 0, i2 = 0;
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits4));
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentX);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i1));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentY);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(bits1);
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(i1));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits4));
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i2));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(bits2);
        return;
    }

    /** calcScreenPosition(II)V */
    public static void calcScreenPosition(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = Float.floatToRawIntBits((float) arg1);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentX);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
        i1 = 0;
        o1 = null;
        i1 = Float.floatToRawIntBits((float) i1);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i1));
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(arg1);
        arg1 = Float.floatToRawIntBits((float) arg2);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i1));
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(arg1);
        return;
    }

    /** addValues(Ljava/util/HashMap;)V */
    public static void addValues(Object self, Object arg1) throws Throwable {
        return;
    }

    /** calcPosition(IIFFFF)V */
    public static void calcPosition(Object self, int arg1, int arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPositionType;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).calcCartesianPosition(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits6));
                    return;
                case 3:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).calcScreenPosition(arg1, arg2);
                    return;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).calcPathPosition(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits6));
                    return;
            }
        }
    }

    /** clone()Landroidx/constraintlayout/core/motion/key/MotionKey; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.motion.key.MotionKeyPosition.$allocate();
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o0).$init();
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o0).copy(self);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).$clone();
        return o0;
    }

    /** copy(Landroidx/constraintlayout/core/motion/key/MotionKey;)Landroidx/constraintlayout/core/motion/key/MotionKey; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$copy(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.key.MotionKeyPosition.class);
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mTransitionEasing;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mTransitionEasing = o0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mPathMotionArc;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPathMotionArc = i0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mDrawPath;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mDrawPath = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mPercentWidth);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentWidth = Float.intBitsToFloat(i0);
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentHeight = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mPercentX);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mPercentY);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mAltPercentX);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mAltPercentX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mAltPercentY);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mAltPercentY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mCalculatedPositionX);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(i0);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) arg1).mCalculatedPositionY);
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(iA1);
        return self;
    }

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public static void getAttributeNames(Object self, Object arg1) throws Throwable {
        return;
    }

    /** getId(Ljava/lang/String;)I */
    public static int getId(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.constraintlayout.core.motion.utils.TypedValues$Position.getId(arg1);
        return iA1;
    }

    /** getPositionX()F */
    public static float getPositionX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionX);
        return Float.intBitsToFloat(i0);
    }

    /** getPositionY()F */
    public static float getPositionY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionY);
        return Float.intBitsToFloat(i0);
    }

    /** intersects(IILandroidx/constraintlayout/core/motion/utils/FloatRect;Landroidx/constraintlayout/core/motion/utils/FloatRect;FF)Z */
    public static int intersects(Object self, int arg1, int arg2, Object arg3, Object arg4, float arg5, float arg6) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg3).centerX());
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg3).centerY());
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg4).centerX());
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg4).centerY());
                    o0 = self;
                    i1 = arg1;
                    i2 = arg2;
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o0).calcPosition(i1, i2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionX);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits5)));
                    arg2 = 0x41a00000;
                    arg1 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    if (arg1 >= 0) { block = 3; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCalculatedPositionY);
                    bits6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits6) - Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits6)));
                    arg1 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    if (arg1 >= 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    return arg1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** positionAttributes(Landroidx/constraintlayout/core/motion/MotionWidget;Landroidx/constraintlayout/core/motion/utils/FloatRect;Landroidx/constraintlayout/core/motion/utils/FloatRect;FF[Ljava/lang/String;[F)V */
    public static void positionAttributes(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, Object arg6, Object arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPositionType;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    i3 = bits4;
                    i4 = bits5;
                    o5 = arg6;
                    o6 = arg7;
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o0).positionCartAttributes(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5, o6);
                    return;
                case 3:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).positionScreenAttributes(arg1, arg2, arg3, Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), arg6, arg7);
                    return;
                case 4:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    i3 = bits4;
                    i4 = bits5;
                    o5 = arg6;
                    o6 = arg7;
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o0).positionPathAttributes(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5, o6);
                    return;
            }
        }
    }

    /** positionCartAttributes(Landroidx/constraintlayout/core/motion/utils/FloatRect;Landroidx/constraintlayout/core/motion/utils/FloatRect;FF[Ljava/lang/String;[F)V */
    public static void positionCartAttributes(Object self, Object arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA1 = 0, iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg1).centerX());
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg1).centerY());
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg2).centerX());
                    iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg2).centerY());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(iA1));
                    i2 = 0;
                    o2 = null;
                    o3 = ((Object[]) arg5)[i2];
                    o4 = "percentX";
                    i5 = 1;
                    if (o3 == null) { block = 4; continue; }
                case 1:
                    iA5 = ((api.java.lang.String) o4).$equals(o3);
                    if (iA5 == 0) { block = 3; continue; }
                case 2:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i1));
                    ((float[]) arg6)[i2] = Float.intBitsToFloat(bits3);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(bits4);
                    block = 5; continue;
                case 3:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i1));
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(bits3);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg6)[i2] = Float.intBitsToFloat(bits4);
                    block = 5; continue;
                case 4:
                    ((Object[]) arg5)[i2] = o4;
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i1));
                    ((float[]) arg6)[i2] = Float.intBitsToFloat(bits3);
                    oA3 = "percentY";
                    ((Object[]) arg5)[i5] = oA3;
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(bits4);
                case 5:
                    return;
            }
        }
    }

    /** positionPathAttributes(Landroidx/constraintlayout/core/motion/utils/FloatRect;Landroidx/constraintlayout/core/motion/utils/FloatRect;FF[Ljava/lang/String;[F)V */
    public static void positionPathAttributes(Object self, Object arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg1).centerX());
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg1).centerY());
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg2).centerX());
                    iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg2).centerY());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(iA1));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA2));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l5 = 4547007122018943789L;
                    i3 = bridge.Runtime.cmpg(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (i3 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.System.out;
                    arg2 = "distance ~ 0";
                    ((api.java.io.PrintStream) arg1).println(arg2);
                    iA1 = 0;
                    arg1 = null;
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(iA1);
                    ((float[]) arg6)[i4] = Float.intBitsToFloat(iA1);
                    return;
                case 2:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i2));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits4));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(iA2));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(bits4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(iA2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    arg2 = ((Object[]) arg5)[i5];
                    oA3 = "percentX";
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    iA2 = ((api.java.lang.String) oA3).$equals(arg2);
                    if (iA2 == 0) { block = 6; continue; }
                case 4:
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(i1);
                    ((float[]) arg6)[i4] = Float.intBitsToFloat(iA1);
                    block = 6; continue;
                case 5:
                    ((Object[]) arg5)[i5] = oA3;
                    arg2 = "percentY";
                    ((Object[]) arg5)[i4] = arg2;
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(i1);
                    ((float[]) arg6)[i4] = Float.intBitsToFloat(iA1);
                case 6:
                    return;
            }
        }
    }

    /** positionScreenAttributes(Landroidx/constraintlayout/core/motion/MotionWidget;Landroidx/constraintlayout/core/motion/utils/FloatRect;Landroidx/constraintlayout/core/motion/utils/FloatRect;FF[Ljava/lang/String;[F)V */
    public static void positionScreenAttributes(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, Object arg6, Object arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg2).centerX();
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg2).centerY();
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg3).centerX();
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) arg3).centerY();
                    arg1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getParent();
                    iA2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getWidth();
                    iA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getHeight();
                    iA3 = 0;
                    arg3 = null;
                    o0 = ((Object[]) arg6)[iA3];
                    o1 = "percentX";
                    i2 = 1;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    iA6 = ((api.java.lang.String) o1).$equals(o0);
                    if (iA6 == 0) { block = 3; continue; }
                case 2:
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg7)[iA3] = Float.intBitsToFloat(bits4);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(iA1));
                    ((float[]) arg7)[i2] = Float.intBitsToFloat(bits5);
                    block = 5; continue;
                case 3:
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg7)[i2] = Float.intBitsToFloat(bits4);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(iA1));
                    ((float[]) arg7)[iA3] = Float.intBitsToFloat(bits5);
                    block = 5; continue;
                case 4:
                    ((Object[]) arg6)[iA3] = o1;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg7)[iA3] = Float.intBitsToFloat(bits4);
                    arg2 = "percentY";
                    ((Object[]) arg6)[i2] = arg2;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(iA1));
                    ((float[]) arg7)[i2] = Float.intBitsToFloat(bits5);
                case 5:
                    return;
            }
        }
    }

    /** setValue(IF)Z */
    public static int setValue(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 503: block = 6; continue;
                        case 504: block = 5; continue;
                        case 505: block = 4; continue;
                        case 506: block = 3; continue;
                        case 507: block = 2; continue;
                    }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, Float.intBitsToFloat(bits2));
                    return arg1;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentY = Float.intBitsToFloat(bits2);
                    block = 7; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentX = Float.intBitsToFloat(bits2);
                    block = 7; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentWidth = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentHeight = Float.intBitsToFloat(bits2);
                    block = 7; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentHeight = Float.intBitsToFloat(bits2);
                    block = 7; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPercentWidth = Float.intBitsToFloat(bits2);
                case 7:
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
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 508;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 510;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 4:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mPositionType = arg2;
                    block = 7; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mCurveFit = arg2;
                    block = 7; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition = arg2;
                case 7:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(ILjava/lang/String;)Z */
    public static int setValue$3(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 501;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$parent$setValue(arg1, arg2);
                    return arg1;
                case 2:
                    oA1 = ((api.java.lang.String) arg2).$toString();
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) self).mTransitionEasing = oA1;
                    arg1 = 1;
                    return arg1;
            }
        }
    }
}
