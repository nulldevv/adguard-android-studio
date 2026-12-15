package lowered.androidx.constraintlayout.motion.widget;

/** MotionPaths.java (androidx.constraintlayout.motion.widget.MotionPaths) */
public final class MotionPaths {
    public static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    public static final int OFF_HEIGHT = 4;
    public static final int OFF_PATH_ROTATE = 5;
    public static final int OFF_POSITION = 0;
    public static final int OFF_WIDTH = 3;
    public static final int OFF_X = 1;
    public static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    public static final int PERPENDICULAR = 1;
    public static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";
    /** [Ljava/lang/String; */
    public static String[] names;
    /** Ljava/util/LinkedHashMap; */
    public Object attributes;
    public float height;
    public int mAnimateCircleAngleTo;
    public int mAnimateRelativeTo;
    public int mDrawPath;
    /** Landroidx/constraintlayout/core/motion/utils/Easing; */
    public Object mKeyFrameEasing;
    public int mMode;
    public int mPathMotionArc;
    public float mPathRotate;
    public float mProgress;
    public float mRelativeAngle;
    /** Landroidx/constraintlayout/motion/widget/MotionController; */
    public Object mRelativeToController;
    /** [D */
    public double[] mTempDelta;
    /** [D */
    public double[] mTempValue;
    public float position;
    public float time;
    public float width;
    public float x;
    public float y;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o4 = "height";
        o5 = "pathRotate";
        o0 = "position";
        o1 = "x";
        o2 = "y";
        o3 = "width";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
        api.androidx.constraintlayout.motion.widget.MotionPaths.names = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mDrawPath = i0;
        i1 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mPathRotate = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mProgress = Float.intBitsToFloat(i1);
        i2 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mPathMotionArc = i2;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mAnimateRelativeTo = i2;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeAngle = Float.intBitsToFloat(i1);
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeToController = o1;
        o1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o1).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).attributes = o1;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mMode = i0;
        i0 = 18;
        o1 = new double[i0];
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mTempValue = o1;
        o0 = new double[i0];
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mTempDelta = o0;
        return;
    }

    /** <init>(IILandroidx/constraintlayout/motion/widget/KeyPosition;Landroidx/constraintlayout/motion/widget/MotionPaths;Landroidx/constraintlayout/motion/widget/MotionPaths;)V */
    public static void initialize$2(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mDrawPath = i0;
                    i1 = 0x7fc00000;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mPathRotate = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mProgress = Float.intBitsToFloat(i1);
                    i2 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mPathMotionArc = i2;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mAnimateRelativeTo = i2;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeAngle = Float.intBitsToFloat(i1);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeToController = o1;
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).attributes = o1;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mMode = i0;
                    i0 = 18;
                    o1 = new double[i0];
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mTempValue = o1;
                    o0 = new double[i0];
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mTempDelta = o0;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).mAnimateRelativeTo;
                    i1 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).initPolar(arg1, arg2, arg3, arg4, arg5);
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPositionType;
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).initCartesian(arg3, arg4, arg5);
                    return;
                case 5:
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).initScreen(arg1, arg2, arg3, arg4, arg5);
                    return;
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).initPath(arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** diff(FF)Z */
    public static int diff(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits2));
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits2));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
                    bits2 = 0x358637bd;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 <= 0) { block = 5; continue; }
                case 4:
                    i1 = i2;
                case 5:
                    return i1;
                case 6:
                    bits1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    bits2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits2));
                    if (bits1 == bits2) { block = 8; continue; }
                case 7:
                    i1 = i2;
                case 8:
                    return i1;
            }
        }
    }

    /** xRotate(FFFFFF)F */
    public static float xRotate(float arg1, float arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
        bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(bits3));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(bits1));
        bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) * Float.intBitsToFloat(bits0));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits5));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) + Float.intBitsToFloat(bits2));
        return Float.intBitsToFloat(bits4);
    }

    /** yRotate(FFFFFF)F */
    public static float yRotate(float arg1, float arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
        bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(bits3));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(bits0));
        bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) * Float.intBitsToFloat(bits1));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) + Float.intBitsToFloat(bits5));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) + Float.intBitsToFloat(bits3));
        return Float.intBitsToFloat(bits4);
    }

    /** applyParameters(Landroidx/constraintlayout/widget/ConstraintSet$Constraint;)V */
    public static void applyParameters(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).motion;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mTransitionEasing;
                    o0 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mKeyFrameEasing = o0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).motion;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mPathMotionArc;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mPathMotionArc = i1;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mAnimateRelativeTo;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mAnimateRelativeTo = i1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mPathRotate);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mPathRotate = Float.intBitsToFloat(i1);
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mDrawPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mDrawPath = i1;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mAnimateCircleAngleTo;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mAnimateCircleAngleTo = i0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).propertySet;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) o0).mProgress);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mProgress = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).layout;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Layout) o0).circleAngle);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeAngle = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).mCustomConstraints;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).mCustomConstraints;
                    o2 = ((api.java.util.HashMap) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o2).isContinuous();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).attributes;
                    ((api.java.util.AbstractMap) o3).put(o1, o2);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** compareTo(Landroidx/constraintlayout/motion/widget/MotionPaths;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).position);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg1).position);
        iA1 = api.java.lang.Float.compare(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
        return iA1;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
        iA1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).compareTo(arg1);
        return iA1;
    }

    /** configureRelativeTo(Landroidx/constraintlayout/motion/widget/MotionController;)V */
    public static void configureRelativeTo(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mProgress);
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).getPos(Double.longBitsToDouble(l0));
        return;
    }

    /** different(Landroidx/constraintlayout/motion/widget/MotionPaths;[Z[Ljava/lang/String;Z)V */
    public static void different(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0;
        iA3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg1).x);
        iA3 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).diff(Float.intBitsToFloat(iA3), Float.intBitsToFloat(i0));
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y);
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg1).y);
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        i1 = 0;
        o1 = null;
        i2 = ((byte[]) arg2)[i1];
        i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).position);
        i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg1).position);
        i3 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).diff(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        i2 = i2 | i3;
        ((byte[]) arg2)[i1] = (byte) i2;
        i1 = 1;
        i2 = ((byte[]) arg2)[i1];
        iA3 = iA3 | i0;
        iA3 = iA3 | arg4;
        arg4 = i2 | iA3;
        ((byte[]) arg2)[i1] = (byte) arg4;
        arg4 = 2;
        i0 = ((byte[]) arg2)[arg4];
        iA3 = iA3 | i0;
        ((byte[]) arg2)[arg4] = (byte) iA3;
        iA3 = 3;
        arg4 = ((byte[]) arg2)[iA3];
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).width);
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg1).width);
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        arg4 = arg4 | i0;
        ((byte[]) arg2)[iA3] = (byte) arg4;
        iA3 = 4;
        arg4 = ((byte[]) arg2)[iA3];
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).height);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg1).height);
        iA1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
        iA1 = iA1 | arg4;
        ((byte[]) arg2)[iA3] = (byte) iA1;
        return;
    }

    /** fillStandard([D[I)V */
    public static void fillStandard(Object self, Object arg1, Object arg2) throws Throwable {
        Object o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).position);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).width);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).height);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mPathRotate);
                    i6 = 6;
                    o7 = new float[i6];
                    i8 = 0;
                    o8 = null;
                    ((float[]) o7)[i8] = Float.intBitsToFloat(i0);
                    i0 = 1;
                    ((float[]) o7)[i0] = Float.intBitsToFloat(i1);
                    i1 = 2;
                    ((float[]) o7)[i1] = Float.intBitsToFloat(i2);
                    i1 = 3;
                    ((float[]) o7)[i1] = Float.intBitsToFloat(i3);
                    i1 = 4;
                    ((float[]) o7)[i1] = Float.intBitsToFloat(i4);
                    i1 = 5;
                    ((float[]) o7)[i1] = Float.intBitsToFloat(i5);
                    i1 = i8;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i8 >= i2) { block = 5; continue; }
                case 2:
                    i2 = ((int[]) arg2)[i8];
                    if (i2 >= i6) { block = 4; continue; }
                case 3:
                    i3 = i1 + 1;
                    i2 = Float.floatToRawIntBits(((float[]) o7)[i2]);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    ((double[]) arg1)[i1] = Double.longBitsToDouble(l4);
                    i1 = i3;
                case 4:
                    i8 = i8 + i0;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** getBounds([I[D[FI)V */
    public static void getBounds(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).width);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).height);
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i3) { block = 8; continue; }
                case 2:
                    l3 = Double.doubleToRawLongBits(((double[]) arg2)[i2]);
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i4 = ((int[]) arg1)[i2];
                    i5 = 3;
                    if (i4 == i5) { block = 6; continue; }
                case 3:
                    i5 = 4;
                    if (i4 == i5) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i1 = i3;
                    block = 7; continue;
                case 6:
                    i0 = i3;
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    ((float[]) arg3)[arg4] = Float.intBitsToFloat(i0);
                    arg4 = arg4 + 1;
                    ((float[]) arg3)[arg4] = Float.intBitsToFloat(i1);
                    return;
            }
        }
    }

    /** getCenter(D[I[D[FI)V */
    public static void getCenter(Object self, double arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l1 = 0L, l8 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
                    i6 = 0;
                    o6 = null;
                    i7 = i6;
                case 1:
                    i8 = java.lang.reflect.Array.getLength(o1);
                    i9 = 2;
                    i10 = 1;
                    if (i7 >= i8) { block = 12; continue; }
                case 2:
                    l11 = Double.doubleToRawLongBits(((double[]) arg3)[i7]);
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i11 = ((int[]) o1)[i7];
                    if (i11 == i10) { block = 10; continue; }
                case 3:
                    if (i11 == i9) { block = 9; continue; }
                case 4:
                    i9 = 3;
                    if (i11 == i9) { block = 8; continue; }
                case 5:
                    i9 = 4;
                    if (i11 == i9) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    i5 = i8;
                    block = 11; continue;
                case 8:
                    i4 = i8;
                    block = 11; continue;
                case 9:
                    i3 = i8;
                    block = 11; continue;
                case 10:
                    i2 = i8;
                case 11:
                    i7 = i7 + 1;
                    block = 1; continue;
                case 12:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mRelativeToController;
                    i7 = 0x40000000;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o8 = new float[i9];
                    o9 = new float[i9];
                    l11 = bits1;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o1).getCenter(Double.longBitsToDouble(l11), o8, o9);
                    i1 = Float.floatToRawIntBits(((float[]) o8)[i6]);
                    i6 = Float.floatToRawIntBits(((float[]) o8)[i10]);
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l11)));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l1));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l13));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i7));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l13));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l11)));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l11));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i7));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    i2 = i3;
                    i3 = i1;
                case 14:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i7));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    i1 = 0;
                    o1 = null;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
                    ((float[]) arg4)[arg5] = Float.intBitsToFloat(i2);
                    i2 = arg5 + 1;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i7));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    ((float[]) arg4)[i2] = Float.intBitsToFloat(i3);
                    return;
            }
        }
    }

    /** getCenter(D[I[D[F[D[F)V */
    public static void getCenter$2(Object self, double arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l13 = 0L, l16 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                case 1:
                    i13 = java.lang.reflect.Array.getLength(o1);
                    i15 = 1;
                    if (i8 >= i13) { block = 12; continue; }
                case 2:
                    l6 = Double.doubleToRawLongBits(((double[]) arg3)[i8]);
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    l13 = Double.doubleToRawLongBits(((double[]) arg5)[i8]);
                    i13 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    i14 = ((int[]) o1)[i8];
                    if (i14 == i15) { block = 10; continue; }
                case 3:
                    i7 = 2;
                    if (i14 == i7) { block = 9; continue; }
                case 4:
                    i7 = 3;
                    if (i14 == i7) { block = 8; continue; }
                case 5:
                    i7 = 4;
                    if (i14 == i7) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    i5 = i6;
                    i12 = i13;
                    block = 11; continue;
                case 8:
                    i4 = i6;
                    i10 = i13;
                    block = 11; continue;
                case 9:
                    i3 = i6;
                    i11 = i13;
                    block = 11; continue;
                case 10:
                    i2 = i6;
                    i9 = i13;
                case 11:
                    i8 = i8 + 1;
                    block = 1; continue;
                case 12:
                    i1 = 0x40000000;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i1));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i9));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i1));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i11));
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mRelativeToController;
                    if (o6 == null) { block = 14; continue; }
                case 13:
                    i7 = 2;
                    o8 = new float[i7];
                    o7 = new float[i7];
                    l12 = bits1;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o6).getCenter(Double.longBitsToDouble(l12), o8, o7);
                    i6 = 0;
                    o6 = null;
                    i10 = Float.floatToRawIntBits(((float[]) o8)[i6]);
                    i8 = Float.floatToRawIntBits(((float[]) o8)[i15]);
                    i12 = Float.floatToRawIntBits(((float[]) o7)[i6]);
                    i6 = Float.floatToRawIntBits(((float[]) o7)[i15]);
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    iA1 = i6;
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l6)));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) * Double.longBitsToDouble(l1));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l16));
                    i3 = 0x40000000;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i3));
                    i16 = i4;
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l3));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l17 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l6)));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l17));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l1));
                    i1 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l17 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l6)));
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) * Double.longBitsToDouble(l8));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) + Double.longBitsToDouble(l17));
                    l17 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l6)));
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) * Double.longBitsToDouble(l10));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) + Double.longBitsToDouble(l17));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                    i4 = iA1;
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l17 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l6)));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l17));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l8));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l6)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l10));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) + Double.longBitsToDouble(l6));
                    i12 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                    i10 = i2;
                    i2 = i3;
                    i3 = i1;
                    i1 = 0x40000000;
                    block = 15; continue;
                case 14:
                    i16 = i4;
                case 15:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i16) / Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    i4 = 0;
                    o4 = null;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    i6 = 0;
                    o6 = null;
                    ((float[]) arg4)[i6] = Float.intBitsToFloat(i2);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    ((float[]) arg4)[i15] = Float.intBitsToFloat(i3);
                    ((float[]) arg6)[i6] = Float.intBitsToFloat(i10);
                    ((float[]) arg6)[i15] = Float.intBitsToFloat(i12);
                    return;
            }
        }
    }

    /** getCenterVelocity(D[I[D[FI)V */
    public static void getCenterVelocity(Object self, double arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l1 = 0L, l8 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
                    i6 = 0;
                    o6 = null;
                    i7 = i6;
                case 1:
                    i8 = java.lang.reflect.Array.getLength(o1);
                    i9 = 2;
                    i10 = 1;
                    if (i7 >= i8) { block = 12; continue; }
                case 2:
                    l11 = Double.doubleToRawLongBits(((double[]) arg3)[i7]);
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i11 = ((int[]) o1)[i7];
                    if (i11 == i10) { block = 10; continue; }
                case 3:
                    if (i11 == i9) { block = 9; continue; }
                case 4:
                    i9 = 3;
                    if (i11 == i9) { block = 8; continue; }
                case 5:
                    i9 = 4;
                    if (i11 == i9) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    i5 = i8;
                    block = 11; continue;
                case 8:
                    i4 = i8;
                    block = 11; continue;
                case 9:
                    i3 = i8;
                    block = 11; continue;
                case 10:
                    i2 = i8;
                case 11:
                    i7 = i7 + 1;
                    block = 1; continue;
                case 12:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mRelativeToController;
                    i7 = 0x40000000;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o8 = new float[i9];
                    o9 = new float[i9];
                    l11 = bits1;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o1).getCenter(Double.longBitsToDouble(l11), o8, o9);
                    i1 = Float.floatToRawIntBits(((float[]) o8)[i6]);
                    i6 = Float.floatToRawIntBits(((float[]) o8)[i10]);
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l11)));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l1));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l13));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i7));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l13));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l11)));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l11));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i7));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    i2 = i3;
                    i3 = i1;
                case 14:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i7));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    i1 = 0;
                    o1 = null;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
                    ((float[]) arg4)[arg5] = Float.intBitsToFloat(i2);
                    i2 = arg5 + 1;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i7));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    ((float[]) arg4)[i2] = Float.intBitsToFloat(i3);
                    return;
            }
        }
    }

    /** getCustomData(Ljava/lang/String;[DI)I */
    public static int getCustomData(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).attributes;
                    arg1 = ((api.java.util.LinkedHashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).numberOfInterpolatedValues();
                    i2 = 1;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).getValueToInterpolate());
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    ((double[]) arg2)[arg3] = Double.longBitsToDouble(l0);
                    return i2;
                case 4:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).numberOfInterpolatedValues();
                    o2 = new float[i1];
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).getValuesToInterpolate(o2);
                case 5:
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    iA1 = arg3 + 1;
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    ((double[]) arg2)[arg3] = Double.longBitsToDouble(l3);
                    i0 = i0 + 1;
                    arg3 = iA1;
                    block = 5; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** getCustomDataCount(Ljava/lang/String;)I */
    public static int getCustomDataCount(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).attributes;
                    arg1 = ((api.java.util.LinkedHashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).numberOfInterpolatedValues();
                    return iA1;
            }
        }
    }

    /** getRect([I[D[FI)V */
    public static void getRect(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l8 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).width);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).height);
                    i4 = 0;
                    o4 = null;
                case 1:
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    if (i4 >= i5) { block = 12; continue; }
                case 2:
                    l5 = Double.doubleToRawLongBits(((double[]) arg2)[i4]);
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    i6 = ((int[]) arg1)[i4];
                    i7 = 1;
                    if (i6 == i7) { block = 10; continue; }
                case 3:
                    i7 = 2;
                    if (i6 == i7) { block = 9; continue; }
                case 4:
                    i7 = 3;
                    if (i6 == i7) { block = 8; continue; }
                case 5:
                    i7 = 4;
                    if (i6 == i7) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    i3 = i5;
                    block = 11; continue;
                case 8:
                    i2 = i5;
                    block = 11; continue;
                case 9:
                    i1 = i5;
                    block = 11; continue;
                case 10:
                    i0 = i5;
                case 11:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 12:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeToController;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) arg1).getCenterX());
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeToController;
                    iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) arg2).getCenterY());
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l0)));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l6));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l8));
                    iA1 = 0x40000000;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(iA1));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l8));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA2));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l0));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l6));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(iA1));
                    lA1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(lA1));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    i0 = i4;
                case 14:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    iA1 = 0x7fc00000;
                    api.java.lang.Float.isNaN(Float.intBitsToFloat(iA1));
                    api.java.lang.Float.isNaN(Float.intBitsToFloat(iA1));
                    iA1 = 0;
                    arg1 = null;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(iA1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(iA1));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(iA1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(iA1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(iA1));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(iA1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(iA1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(iA1));
                    iA1 = arg4 + 1;
                    ((float[]) arg3)[arg4] = Float.intBitsToFloat(iA2);
                    iA2 = arg4 + 2;
                    ((float[]) arg3)[iA1] = Float.intBitsToFloat(i4);
                    iA1 = arg4 + 3;
                    ((float[]) arg3)[iA2] = Float.intBitsToFloat(i5);
                    iA2 = arg4 + 4;
                    ((float[]) arg3)[iA1] = Float.intBitsToFloat(i1);
                    iA1 = arg4 + 5;
                    ((float[]) arg3)[iA2] = Float.intBitsToFloat(i2);
                    iA2 = arg4 + 6;
                    ((float[]) arg3)[iA1] = Float.intBitsToFloat(i6);
                    arg4 = arg4 + 7;
                    ((float[]) arg3)[iA2] = Float.intBitsToFloat(i0);
                    ((float[]) arg3)[arg4] = Float.intBitsToFloat(i3);
                    return;
            }
        }
    }

    /** hasCustomData(Ljava/lang/String;)Z */
    public static int hasCustomData(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).attributes;
        iA1 = ((api.java.util.AbstractMap) o0).containsKey(arg1);
        return iA1;
    }

    /** initCartesian(Landroidx/constraintlayout/motion/widget/KeyPosition;Landroidx/constraintlayout/motion/widget/MotionPaths;Landroidx/constraintlayout/motion/widget/MotionPaths;)V */
    public static void initCartesian(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) o1).mFramePosition;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0x42c80000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time = Float.intBitsToFloat(i4);
                    i5 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mDrawPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mDrawPath = i5;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentWidth);
                    i5 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i5));
                    if (i5 == 0) { block = 2; continue; }
                case 1:
                    i5 = i4;
                    block = 3; continue;
                case 2:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentWidth);
                case 3:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentHeight);
                    i6 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    i6 = i4;
                    block = 6; continue;
                case 5:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentHeight);
                case 6:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).width);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).width);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8));
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).height);
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).height);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i11));
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).position = Float.intBitsToFloat(i13);
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).x);
                    i14 = 0x40000000;
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i14));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i13));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).y);
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i14));
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i16));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).x);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i14));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i7));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).y);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i14));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i10));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i15));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i16));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i7));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i14));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i5));
                    i7 = (int) Float.intBitsToFloat(i13);
                    i7 = Float.floatToRawIntBits((float) i7);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x = Float.intBitsToFloat(i7);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i7));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i14));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i6));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y = Float.intBitsToFloat(i1);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i9));
                    i1 = (int) Float.intBitsToFloat(i8);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width = Float.intBitsToFloat(i1);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                    i1 = (int) Float.intBitsToFloat(i11);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height = Float.intBitsToFloat(i1);
                    o1 = arg1;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentX);
                    i7 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i7));
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    i7 = i4;
                    block = 9; continue;
                case 8:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentX);
                case 9:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mAltPercentY);
                    i8 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i8));
                    i9 = 0;
                    o9 = null;
                    if (i8 == 0) { block = 11; continue; }
                case 10:
                    i8 = i9;
                    block = 12; continue;
                case 11:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mAltPercentY);
                case 12:
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentY);
                    i10 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i10));
                    if (i10 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentY);
                case 15:
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mAltPercentX);
                    i10 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i10));
                    if (i10 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mAltPercentX);
                case 18:
                    i10 = 0;
                    o10 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mMode = i10;
                    o10 = arg2;
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o10).x);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i2));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i7));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i3));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i9));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i5));
                    i5 = (int) Float.intBitsToFloat(i11);
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x = Float.intBitsToFloat(i5);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o10).y);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i8));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    i2 = (int) Float.intBitsToFloat(i5);
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y = Float.intBitsToFloat(i2);
                    o2 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mTransitionEasing;
                    o2 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(o2);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mKeyFrameEasing = o2;
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPathMotionArc;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mPathMotionArc = i1;
                    return;
            }
        }
    }

    /** initPath(Landroidx/constraintlayout/motion/widget/KeyPosition;Landroidx/constraintlayout/motion/widget/MotionPaths;Landroidx/constraintlayout/motion/widget/MotionPaths;)V */
    public static void initPath(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) o1).mFramePosition;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0x42c80000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time = Float.intBitsToFloat(i4);
                    i5 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mDrawPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mDrawPath = i5;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentWidth);
                    i5 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i5));
                    if (i5 == 0) { block = 2; continue; }
                case 1:
                    i5 = i4;
                    block = 3; continue;
                case 2:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentWidth);
                case 3:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentHeight);
                    i6 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    i6 = i4;
                    block = 6; continue;
                case 5:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentHeight);
                case 6:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).width);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).width);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8));
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).height);
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).height);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).position = Float.intBitsToFloat(i9);
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentX);
                    i9 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i9));
                    if (i9 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentX);
                case 9:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).x);
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).width);
                    i11 = 0x40000000;
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i11));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i9));
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).y);
                    i14 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).height);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) / Float.intBitsToFloat(i11));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i13));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).x);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).width);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i11));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).y);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).height);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i11));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i12));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i15));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i3));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i11));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i5));
                    i9 = (int) Float.intBitsToFloat(i9);
                    i9 = Float.floatToRawIntBits((float) i9);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x = Float.intBitsToFloat(i9);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i1));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i4));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i11));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i6));
                    i9 = (int) Float.intBitsToFloat(i13);
                    i9 = Float.floatToRawIntBits((float) i9);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y = Float.intBitsToFloat(i9);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i7));
                    i7 = (int) Float.intBitsToFloat(i10);
                    i7 = Float.floatToRawIntBits((float) i7);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width = Float.intBitsToFloat(i7);
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i8));
                    i7 = (int) Float.intBitsToFloat(i14);
                    i7 = Float.floatToRawIntBits((float) i7);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height = Float.intBitsToFloat(i7);
                    o7 = arg1;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o7).mPercentY);
                    i8 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i8));
                    if (i8 == 0) { block = 11; continue; }
                case 10:
                    i8 = 0;
                    o8 = null;
                    block = 12; continue;
                case 11:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o7).mPercentY);
                case 12:
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i8));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i8));
                    i8 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mMode = i8;
                    o8 = arg2;
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o8).x);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i3));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i5));
                    i3 = (int) Float.intBitsToFloat(i9);
                    i3 = Float.floatToRawIntBits((float) i3);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o8).y);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    i4 = (int) Float.intBitsToFloat(i5);
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x = Float.intBitsToFloat(i3);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y = Float.intBitsToFloat(i4);
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mAnimateRelativeTo;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mAnimateRelativeTo = i1;
                    o1 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o7).mTransitionEasing;
                    o1 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(o1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mKeyFrameEasing = o1;
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o7).mPathMotionArc;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mPathMotionArc = i1;
                    return;
            }
        }
    }

    /** initPolar(IILandroidx/constraintlayout/motion/widget/KeyPosition;Landroidx/constraintlayout/motion/widget/MotionPaths;Landroidx/constraintlayout/motion/widget/MotionPaths;)V */
    public static void initPolar(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.Key) arg3).mFramePosition;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = 0x42c80000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).time = Float.intBitsToFloat(arg1);
                    arg2 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mDrawPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mDrawPath = arg2;
                    arg2 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPositionType;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mMode = arg2;
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentWidth);
                    arg2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(arg2));
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = arg1;
                    block = 3; continue;
                case 2:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentWidth);
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentHeight);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = arg1;
                    block = 6; continue;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentHeight);
                case 6:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg5).width);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).width);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg5).height);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).height);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).time);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).position = Float.intBitsToFloat(i5);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(arg2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i2);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).width = Float.intBitsToFloat(i1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3));
                    i1 = (int) Float.intBitsToFloat(i4);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).height = Float.intBitsToFloat(i1);
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPositionType;
                    i2 = 1;
                    if (i1 == i2) { block = 22; continue; }
                case 7:
                    i2 = 2;
                    if (i1 == i2) { block = 15; continue; }
                case 8:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentX);
                    arg2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(arg2));
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    arg2 = arg1;
                    block = 11; continue;
                case 10:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentX);
                case 11:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg5).x);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).x);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i0));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x = Float.intBitsToFloat(arg2);
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentY);
                    arg2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(arg2));
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentY);
                case 14:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg5).y);
                    iA5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).y);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(iA5));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(iA5));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y = Float.intBitsToFloat(arg1);
                    block = 29; continue;
                case 15:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg5).x);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).x);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(i0));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(arg1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i0));
                    block = 18; continue;
                case 17:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentX);
                    arg2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg2)));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i1));
                case 18:
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x = Float.intBitsToFloat(arg2);
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentY);
                    arg2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(arg2));
                    if (arg2 == 0) { block = 20; continue; }
                case 19:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg5).y);
                    iA5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).y);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(iA5));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(iA5));
                    block = 21; continue;
                case 20:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentY);
                case 21:
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y = Float.intBitsToFloat(arg1);
                    block = 29; continue;
                case 22:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentX);
                    arg2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(arg2));
                    if (arg2 == 0) { block = 24; continue; }
                case 23:
                    arg2 = arg1;
                    block = 25; continue;
                case 24:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentX);
                case 25:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg5).x);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).x);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i0));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x = Float.intBitsToFloat(arg2);
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentY);
                    arg2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(arg2));
                    if (arg2 == 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPercentY);
                case 28:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg5).y);
                    iA5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).y);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(iA5));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(iA5));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y = Float.intBitsToFloat(arg1);
                case 29:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) arg4).mAnimateRelativeTo;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mAnimateRelativeTo = arg1;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mTransitionEasing;
                    oA1 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(oA1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mKeyFrameEasing = oA1;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg3).mPathMotionArc;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mPathMotionArc = arg1;
                    return;
            }
        }
    }

    /** initScreen(IILandroidx/constraintlayout/motion/widget/KeyPosition;Landroidx/constraintlayout/motion/widget/MotionPaths;Landroidx/constraintlayout/motion/widget/MotionPaths;)V */
    public static void initScreen(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = arg5;
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) o1).mFramePosition;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0x42c80000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time = Float.intBitsToFloat(i4);
                    i5 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mDrawPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mDrawPath = i5;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentWidth);
                    i5 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i5));
                    if (i5 == 0) { block = 2; continue; }
                case 1:
                    i5 = i4;
                    block = 3; continue;
                case 2:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentWidth);
                case 3:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentHeight);
                    i6 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    i6 = i4;
                    block = 6; continue;
                case 5:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentHeight);
                case 6:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).width);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).width);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8));
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).height);
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).height);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i11));
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).position = Float.intBitsToFloat(i13);
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).x);
                    i14 = 0x40000000;
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i14));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i13));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).y);
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i14));
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i16));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).x);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i14));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i7));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).y);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i14));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i10));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i15));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i16));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i1));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i5));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i14));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i13);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x = Float.intBitsToFloat(i1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i6));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i14));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i2);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y = Float.intBitsToFloat(i1);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i9));
                    i1 = (int) Float.intBitsToFloat(i8);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width = Float.intBitsToFloat(i1);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                    i1 = (int) Float.intBitsToFloat(i11);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height = Float.intBitsToFloat(i1);
                    i1 = 2;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mMode = i1;
                    o1 = arg3;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentX);
                    i2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    i2 = arg1;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentX);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    i2 = (int) Float.intBitsToFloat(i3);
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x = Float.intBitsToFloat(i2);
                case 8:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentY);
                    i2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    i2 = arg2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPercentY);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    i2 = (int) Float.intBitsToFloat(i3);
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y = Float.intBitsToFloat(i2);
                case 10:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mAnimateRelativeTo;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mAnimateRelativeTo = i2;
                    o2 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mTransitionEasing;
                    o2 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(o2);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mKeyFrameEasing = o2;
                    i1 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o1).mPathMotionArc;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mPathMotionArc = i1;
                    return;
            }
        }
    }

    /** setBounds(FFFF)V */
    public static void setBounds(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y = Float.intBitsToFloat(bits2);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).width = Float.intBitsToFloat(bits3);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).height = Float.intBitsToFloat(bits4);
        return;
    }

    /** setDpDt(FF[F[I[D[D)V */
    public static void setDpDt(Object self, float arg1, float arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg4;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i4 = i1;
                    i5 = i4;
                    i6 = i5;
                    i7 = i6;
                    i3 = i2;
                case 1:
                    i8 = java.lang.reflect.Array.getLength(o0);
                    i9 = 1;
                    if (i3 >= i8) { block = 12; continue; }
                case 2:
                    l10 = Double.doubleToRawLongBits(((double[]) arg5)[i3]);
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l10));
                    l10 = Double.doubleToRawLongBits(((double[]) arg6)[i3]);
                    i10 = ((int[]) o0)[i3];
                    if (i10 == i9) { block = 10; continue; }
                case 3:
                    i9 = 2;
                    if (i10 == i9) { block = 9; continue; }
                case 4:
                    i9 = 3;
                    if (i10 == i9) { block = 8; continue; }
                case 5:
                    i9 = 4;
                    if (i10 == i9) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    i7 = i8;
                    block = 11; continue;
                case 8:
                    i5 = i8;
                    block = 11; continue;
                case 9:
                    i6 = i8;
                    block = 11; continue;
                case 10:
                    i4 = i8;
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i5));
                    i3 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i7));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i0));
                    i0 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i0));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i6));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i1));
                    ((float[]) arg3)[i2] = Float.intBitsToFloat(i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits2));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i0));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(bits2));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i1));
                    ((float[]) arg3)[i9] = Float.intBitsToFloat(i6);
                    return;
            }
        }
    }

    /** setView(FLandroid/view/View;[I[D[D[D)V */
    public static void setView(Object self, float arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0, i19 = 0, iA4 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l13 = 0L, l14 = 0L, l16 = 0L, l18 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg5;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
                    i8 = java.lang.reflect.Array.getLength(o2);
                    i9 = 1;
                    if (i8 == 0) { block = 3; continue; }
                case 1:
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempValue;
                    i8 = java.lang.reflect.Array.getLength(o8);
                    i10 = java.lang.reflect.Array.getLength(o2);
                    i10 = i10 - i9;
                    i10 = ((int[]) o2)[i10];
                    if (i8 > i10) { block = 3; continue; }
                case 2:
                    i8 = java.lang.reflect.Array.getLength(o2);
                    i8 = i8 - i9;
                    i8 = ((int[]) o2)[i8];
                    i8 = i8 + i9;
                    o10 = new double[i8];
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempValue = o10;
                    o8 = new double[i8];
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempDelta = o8;
                case 3:
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempValue;
                    l10 = 9221120237041090560L;
                    api.java.util.Arrays.fill(o8, Double.longBitsToDouble(l10));
                    i10 = 0;
                    o10 = null;
                case 4:
                    i11 = java.lang.reflect.Array.getLength(o2);
                    if (i10 >= i11) { block = 6; continue; }
                case 5:
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempValue;
                    i12 = ((int[]) o2)[i10];
                    l13 = Double.doubleToRawLongBits(((double[]) arg4)[i10]);
                    ((double[]) o11)[i12] = Double.longBitsToDouble(l13);
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempDelta;
                    l13 = Double.doubleToRawLongBits(((double[]) o3)[i10]);
                    ((double[]) o11)[i12] = Double.longBitsToDouble(l13);
                    i10 = i10 + 1;
                    block = 4; continue;
                case 6:
                    i10 = 0x7fc00000;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                case 7:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempValue;
                    i8 = java.lang.reflect.Array.getLength(o2);
                    if (i11 >= i8) { block = 29; continue; }
                case 8:
                    l16 = Double.doubleToRawLongBits(((double[]) o2)[i11]);
                    i2 = api.java.lang.Double.isNaN(Double.longBitsToDouble(l16));
                    l16 = 0L;
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    if (arg6 == null) { block = 11; continue; }
                case 10:
                    l18 = Double.doubleToRawLongBits(((double[]) arg6)[i11]);
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l18), Double.longBitsToDouble(l16));
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    iA4 = i10;
                    block = 22; continue;
                case 12:
                    if (arg6 == null) { block = 14; continue; }
                case 13:
                    l16 = Double.doubleToRawLongBits(((double[]) arg6)[i11]);
                case 14:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempValue;
                    l18 = Double.doubleToRawLongBits(((double[]) o2)[i11]);
                    i2 = api.java.lang.Double.isNaN(Double.longBitsToDouble(l18));
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    iA4 = i10;
                    l9 = l16;
                    block = 17; continue;
                case 16:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempValue;
                    l18 = Double.doubleToRawLongBits(((double[]) o2)[i11]);
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) + Double.longBitsToDouble(l16));
                    block = 15; continue;
                case 17:
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mTempDelta;
                    l9 = Double.doubleToRawLongBits(((double[]) o9)[i11]);
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i10 = 1;
                    if (i11 == i10) { block = 27; continue; }
                case 18:
                    i2 = 2;
                    if (i11 == i2) { block = 26; continue; }
                case 19:
                    i2 = 3;
                    if (i11 == i2) { block = 25; continue; }
                case 20:
                    i2 = 4;
                    if (i11 == i2) { block = 24; continue; }
                case 21:
                    i2 = 5;
                    if (i11 == i2) { block = 23; continue; }
                case 22:
                    i10 = iA4;
                    block = 28; continue;
                case 23:
                    i10 = i8;
                    block = 28; continue;
                case 24:
                    i10 = iA4;
                    i7 = i8;
                    i15 = i9;
                    block = 28; continue;
                case 25:
                    i10 = iA4;
                    i6 = i8;
                    i14 = i9;
                    block = 28; continue;
                case 26:
                    i10 = iA4;
                    i5 = i8;
                    i13 = i9;
                    block = 28; continue;
                case 27:
                    i10 = iA4;
                    i4 = i8;
                    i12 = i9;
                case 28:
                    i11 = i11 + 1;
                    i9 = 1;
                    block = 7; continue;
                case 29:
                    iA4 = i10;
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mRelativeToController;
                    if (o8 == null) { block = 35; continue; }
                case 30:
                    i2 = 2;
                    o10 = new float[i2];
                    o11 = new float[i2];
                    i14 = bits1;
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i14));
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o8).getCenter(Double.longBitsToDouble(l14), o10, o11);
                    i8 = 0;
                    o8 = null;
                    i14 = Float.floatToRawIntBits(((float[]) o10)[i8]);
                    i15 = 1;
                    i10 = Float.floatToRawIntBits(((float[]) o10)[i15]);
                    i2 = Float.floatToRawIntBits(((float[]) o11)[i8]);
                    i8 = Float.floatToRawIntBits(((float[]) o11)[i15]);
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i14));
                    bits1 = i10;
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l4)));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) * Double.longBitsToDouble(l9));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l16));
                    i11 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i11));
                    i16 = i12;
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l11));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    i11 = bits1;
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l14 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l4)));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l9));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l14));
                    i14 = 0x40000000;
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i14));
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i14));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l14));
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    i2 = i11;
                    i12 = i16;
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l4)));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) * Double.longBitsToDouble(l11));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l16));
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l4)));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) * Double.longBitsToDouble(l9));
                    i18 = i6;
                    i19 = i7;
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) * Double.longBitsToDouble(l6));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l16));
                    i13 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l4)));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l16));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l11));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l4)));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l4));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l6));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l9));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                    i5 = java.lang.reflect.Array.getLength(o3);
                    i6 = 2;
                    if (i5 < i6) { block = 32; continue; }
                case 31:
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    i7 = 0;
                    o7 = null;
                    ((double[]) o3)[i7] = Double.longBitsToDouble(l5);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    i7 = 1;
                    ((double[]) o3)[i7] = Double.longBitsToDouble(l5);
                case 32:
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(iA4));
                    if (i3 != 0) { block = 34; continue; }
                case 33:
                    i10 = iA4;
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l3), Double.longBitsToDouble(l7)));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l3)));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l3));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    ((api.android.view.View) o1).setRotation(Float.intBitsToFloat(i3));
                case 34:
                    i4 = i0;
                    i5 = i2;
                    block = 37; continue;
                case 35:
                    i10 = iA4;
                    i18 = i6;
                    i19 = i7;
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i10));
                    if (i0 != 0) { block = 37; continue; }
                case 36:
                    i0 = 0x40000000;
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) / Float.intBitsToFloat(i0));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i14));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) / Float.intBitsToFloat(i0));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i15));
                    i0 = 0;
                    o0 = null;
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l8), Double.longBitsToDouble(l10)));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l8)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l6));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    ((api.android.view.View) o1).setRotation(Float.intBitsToFloat(i0));
                case 37:
                    i0 = (o1 instanceof api.androidx.constraintlayout.motion.widget.FloatLayout ? 1 : 0);
                    if (i0 == 0) { block = 39; continue; }
                case 38:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i18));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i19));
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.FloatLayout.class);
                    ((api.androidx.constraintlayout.motion.widget.FloatLayout) o0).layout(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    return;
                case 39:
                    i0 = 0x3f000000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    i2 = (int) Float.intBitsToFloat(i4);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i0));
                    i0 = (int) Float.intBitsToFloat(i5);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i18));
                    i3 = (int) Float.intBitsToFloat(i4);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i19));
                    i4 = (int) Float.intBitsToFloat(i5);
                    i5 = i3 - i2;
                    i6 = i4 - i0;
                    i7 = ((api.android.view.View) arg2).getMeasuredWidth();
                    if (i5 != i7) { block = 41; continue; }
                case 40:
                    i7 = ((api.android.view.View) arg2).getMeasuredHeight();
                    if (i6 == i7) { block = 42; continue; }
                case 41:
                    i7 = 0x40000000;
                    i5 = api.android.view.View$MeasureSpec.makeMeasureSpec(i5, i7);
                    i6 = api.android.view.View$MeasureSpec.makeMeasureSpec(i6, i7);
                    ((api.android.view.View) o1).measure(i5, i6);
                case 42:
                    ((api.android.view.View) o1).layout(i2, i0, i3, i4);
                    return;
            }
        }
    }

    /** setupRelative(Landroidx/constraintlayout/motion/widget/MotionController;Landroidx/constraintlayout/motion/widget/MotionPaths;)V */
    public static void setupRelative(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).width);
                    i2 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg2).x);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg2).width);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).height);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg2).y);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg2).height);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(iA2));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeToController = arg1;
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l2), Double.longBitsToDouble(l0)));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA1));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).x = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeAngle);
                    iA1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(iA1));
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l2), Double.longBitsToDouble(l0)));
                    l0 = 4609753056924675352L;
                    lA1 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA1) + Double.longBitsToDouble(l0));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA1));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y = Float.intBitsToFloat(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) self).mRelativeAngle);
                    lA1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(lA1)));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA1));
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) self).y = Float.intBitsToFloat(iA1);
                case 3:
                    return;
            }
        }
    }
}
