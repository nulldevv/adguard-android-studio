package lowered.androidx.constraintlayout.motion.widget;

/** MotionConstrainedPoint.java (androidx.constraintlayout.motion.widget.MotionConstrainedPoint) */
public final class MotionConstrainedPoint {
    public static final int CARTESIAN = 2;
    public static final boolean DEBUG = false;
    public static final int PERPENDICULAR = 1;
    public static final String TAG = "MotionPaths";
    /** [Ljava/lang/String; */
    public static String[] names;
    public float alpha;
    public boolean applyElevation;
    /** Ljava/util/LinkedHashMap; */
    public Object attributes;
    public float elevation;
    public float height;
    public int mAnimateRelativeTo;
    public int mDrawPath;
    /** Landroidx/constraintlayout/core/motion/utils/Easing; */
    public Object mKeyFrameEasing;
    public int mMode;
    public float mPathRotate;
    public float mPivotX;
    public float mPivotY;
    public float mProgress;
    /** [D */
    public double[] mTempDelta;
    /** [D */
    public double[] mTempValue;
    public int mVisibilityMode;
    public float position;
    public float rotation;
    public float rotationX;
    public float rotationY;
    public float scaleX;
    public float scaleY;
    public float translationX;
    public float translationY;
    public float translationZ;
    public int visibility;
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
        api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint.names = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).alpha = Float.intBitsToFloat(i0);
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mVisibilityMode = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).applyElevation = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).elevation = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleY = Float.intBitsToFloat(i0);
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mDrawPath = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPathRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mProgress = Float.intBitsToFloat(i0);
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mAnimateRelativeTo = i0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).attributes = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mMode = i1;
        i0 = 18;
        o1 = new double[i0];
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mTempValue = o1;
        o0 = new double[i0];
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mTempDelta = o0;
        return;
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

    /** addValues(Ljava/util/HashMap;I)V */
    public static void addValues(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.HashMap) arg1).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 109; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.java.util.HashMap) arg1).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.utils.ViewSpline.class);
                    ((api.java.lang.String) o1).$hashCode();
                    i3 = ((api.java.lang.String) o1).$hashCode();
                    i4 = 1;
                    i5 = -1;
                    switch (i3) {
                        case -1249320806: block = 43; continue;
                        case -1249320805: block = 40; continue;
                        case -1225497657: block = 37; continue;
                        case -1225497656: block = 34; continue;
                        case -1225497655: block = 31; continue;
                        case -1001078227: block = 28; continue;
                        case -908189618: block = 25; continue;
                        case -908189617: block = 22; continue;
                        case -760884510: block = 19; continue;
                        case -760884509: block = 16; continue;
                        case -40300674: block = 13; continue;
                        case -4379043: block = 10; continue;
                        case 37232917: block = 7; continue;
                        case 92909918: block = 4; continue;
                    }
                case 3:
                    block = 46; continue;
                case 4:
                    o3 = "alpha";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 46; continue;
                case 6:
                    i5 = 13;
                    block = 46; continue;
                case 7:
                    o3 = "transitionPathRotate";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 46; continue;
                case 9:
                    i5 = 12;
                    block = 46; continue;
                case 10:
                    o3 = "elevation";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 46; continue;
                case 12:
                    i5 = 11;
                    block = 46; continue;
                case 13:
                    o3 = "rotation";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    block = 46; continue;
                case 15:
                    i5 = 10;
                    block = 46; continue;
                case 16:
                    o3 = "transformPivotY";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 46; continue;
                case 18:
                    i5 = 9;
                    block = 46; continue;
                case 19:
                    o3 = "transformPivotX";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 21; continue; }
                case 20:
                    block = 46; continue;
                case 21:
                    i5 = 8;
                    block = 46; continue;
                case 22:
                    o3 = "scaleY";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    block = 46; continue;
                case 24:
                    i5 = 7;
                    block = 46; continue;
                case 25:
                    o3 = "scaleX";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 27; continue; }
                case 26:
                    block = 46; continue;
                case 27:
                    i5 = 6;
                    block = 46; continue;
                case 28:
                    o3 = "progress";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    block = 46; continue;
                case 30:
                    i5 = 5;
                    block = 46; continue;
                case 31:
                    o3 = "translationZ";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 33; continue; }
                case 32:
                    block = 46; continue;
                case 33:
                    i5 = 4;
                    block = 46; continue;
                case 34:
                    o3 = "translationY";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 36; continue; }
                case 35:
                    block = 46; continue;
                case 36:
                    i5 = 3;
                    block = 46; continue;
                case 37:
                    o3 = "translationX";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 39; continue; }
                case 38:
                    block = 46; continue;
                case 39:
                    i5 = 2;
                    block = 46; continue;
                case 40:
                    o3 = "rotationY";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 42; continue; }
                case 41:
                    block = 46; continue;
                case 42:
                    i5 = i4;
                    block = 46; continue;
                case 43:
                    o3 = "rotationX";
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 != 0) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    i5 = 0;
                    o5 = null;
                case 46:
                    i3 = 0x3f800000;
                    i6 = 0;
                    o6 = null;
                    switch (i5) {
                        case 0: block = 105; continue;
                        case 1: block = 101; continue;
                        case 2: block = 97; continue;
                        case 3: block = 93; continue;
                        case 4: block = 89; continue;
                        case 5: block = 85; continue;
                        case 6: block = 81; continue;
                        case 7: block = 77; continue;
                        case 8: block = 73; continue;
                        case 9: block = 69; continue;
                        case 10: block = 65; continue;
                        case 11: block = 61; continue;
                        case 12: block = 57; continue;
                        case 13: block = 53; continue;
                    }
                case 47:
                    o3 = "CUSTOM";
                    i3 = ((api.java.lang.String) o1).startsWith(o3);
                    o5 = "MotionPaths";
                    if (i3 == 0) { block = 52; continue; }
                case 48:
                    o3 = ",";
                    o3 = ((api.java.lang.String) o1).split(o3);
                    o3 = ((Object[]) o3)[i4];
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).attributes;
                    i4 = ((api.java.util.AbstractMap) o4).containsKey(o3);
                    if (i4 == 0) { block = 1; continue; }
                case 49:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).attributes;
                    o3 = ((api.java.util.LinkedHashMap) o4).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    i4 = (o2 instanceof api.androidx.constraintlayout.motion.utils.ViewSpline$CustomSet ? 1 : 0);
                    if (i4 == 0) { block = 51; continue; }
                case 50:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.utils.ViewSpline$CustomSet.class);
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$CustomSet) o2).setPoint(arg2, o3);
                    block = 1; continue;
                case 51:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = " ViewSpline not a CustomSet frame = ";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(arg2);
                    o1 = ", value";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) o3).getValueToInterpolate());
                    ((api.java.lang.StringBuilder) o4).append(Float.intBitsToFloat(i1));
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o5, o1);
                    block = 1; continue;
                case 52:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "UNKNOWN spline ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o5, o1);
                    block = 1; continue;
                case 53:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).alpha);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 55; continue; }
                case 54:
                    block = 56; continue;
                case 55:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).alpha);
                case 56:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 57:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPathRotate);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 59; continue; }
                case 58:
                    block = 60; continue;
                case 59:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPathRotate);
                case 60:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 61:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).elevation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 63; continue; }
                case 62:
                    block = 64; continue;
                case 63:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).elevation);
                case 64:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 65:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 67; continue; }
                case 66:
                    block = 68; continue;
                case 67:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation);
                case 68:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 69:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 71; continue; }
                case 70:
                    block = 72; continue;
                case 71:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotY);
                case 72:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 73:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 75; continue; }
                case 74:
                    block = 76; continue;
                case 75:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotX);
                case 76:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 77:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 79; continue; }
                case 78:
                    block = 80; continue;
                case 79:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleY);
                case 80:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 81:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 83; continue; }
                case 82:
                    block = 84; continue;
                case 83:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleX);
                case 84:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 85:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mProgress);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 87; continue; }
                case 86:
                    block = 88; continue;
                case 87:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mProgress);
                case 88:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 89:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationZ);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 91; continue; }
                case 90:
                    block = 92; continue;
                case 91:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationZ);
                case 92:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 93:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 95; continue; }
                case 94:
                    block = 96; continue;
                case 95:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationY);
                case 96:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 97:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 99; continue; }
                case 98:
                    block = 100; continue;
                case 99:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationX);
                case 100:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 101:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationY);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 103; continue; }
                case 102:
                    block = 104; continue;
                case 103:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationY);
                case 104:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 105:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationX);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 107; continue; }
                case 106:
                    block = 108; continue;
                case 107:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationX);
                case 108:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setPoint(arg2, Float.intBitsToFloat(i6));
                    block = 1; continue;
                case 109:
                    return;
            }
        }
    }

    /** applyParameters(Landroid/view/View;)V */
    public static void applyParameters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).visibility = i0;
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).alpha = Float.intBitsToFloat(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).applyElevation = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getElevation());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).elevation = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotation());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotationX());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotationY());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getScaleX());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getScaleY());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getPivotX());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getPivotY());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationX());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationY = Float.intBitsToFloat(i0);
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationZ());
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationZ = Float.intBitsToFloat(iA1);
                    return;
            }
        }
    }

    /** applyParameters(Landroidx/constraintlayout/widget/ConstraintSet$Constraint;)V */
    public static void applyParameters$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).propertySet;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) o0).mVisibilityMode;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mVisibilityMode = i1;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) o0).visibility;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).visibility = i2;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    block = 4; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) o0).alpha);
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).alpha = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).transform;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).applyElevation;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).applyElevation = i1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).elevation);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).elevation = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).rotation);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).rotationX);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).rotationY);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationY = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).scaleX);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).scaleY);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleY = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).transformPivotX);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).transformPivotY);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotY = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).translationX);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).translationY);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationY = Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Transform) o0).translationZ);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationZ = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).motion;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mTransitionEasing;
                    o0 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mKeyFrameEasing = o0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).motion;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mPathRotate);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPathRotate = Float.intBitsToFloat(i1);
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mDrawPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mDrawPath = i1;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) o0).mAnimateRelativeTo;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mAnimateRelativeTo = i0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).propertySet;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$PropertySet) o0).mProgress);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mProgress = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).mCustomConstraints;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).mCustomConstraints;
                    o2 = ((api.java.util.HashMap) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o2).isContinuous();
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).attributes;
                    ((api.java.util.AbstractMap) o3).put(o1, o2);
                    block = 5; continue;
                case 8:
                    return;
            }
        }
    }

    /** compareTo(Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).position);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).position);
        iA1 = api.java.lang.Float.compare(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
        return iA1;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint.class);
        iA1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).compareTo(arg1);
        return iA1;
    }

    /** different(Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint;Ljava/util/HashSet;)V */
    public static void different(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).alpha);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).alpha);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    o1 = "alpha";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.util.HashSet) arg2).add(o1);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).elevation);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).elevation);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "elevation";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).visibility;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).visibility;
                    if (i0 == i2) { block = 9; continue; }
                case 5:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mVisibilityMode;
                    if (i3 != 0) { block = 9; continue; }
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    ((api.java.util.HashSet) arg2).add(o1);
                case 9:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).rotation);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = "rotation";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 11:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).mPathRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    o0 = "transitionPathRotate";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).mProgress);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o0 = "progress";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 17:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationX);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).rotationX);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = "rotationX";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 19:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotationY);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).rotationY);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = "rotationY";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 21:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotX);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).mPivotX);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = "transformPivotX";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 23:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotY);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).mPivotY);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    o0 = "transformPivotY";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 25:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleX);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).scaleX);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = "scaleX";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 27:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).scaleY);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).scaleY);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    o0 = "scaleY";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 29:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationX);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).translationX);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    o0 = "translationX";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 31:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationY);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).translationY);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    o0 = "translationY";
                    ((api.java.util.HashSet) arg2).add(o0);
                case 33:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).translationZ);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).translationZ);
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                    if (iA1 == 0) { block = 35; continue; }
                case 34:
                    arg1 = "translationZ";
                    ((api.java.util.HashSet) arg2).add(arg1);
                case 35:
                    return;
            }
        }
    }

    /** different(Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint;[Z[Ljava/lang/String;)V */
    public static void different$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0;
        iA3 = 0;
        arg3 = null;
        i0 = ((byte[]) arg2)[iA3];
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).position);
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).position);
        i1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        i0 = i0 | i1;
        ((byte[]) arg2)[iA3] = (byte) i0;
        iA3 = 1;
        i0 = ((byte[]) arg2)[iA3];
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).x);
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).x);
        i1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        i0 = i0 | i1;
        ((byte[]) arg2)[iA3] = (byte) i0;
        iA3 = 2;
        i0 = ((byte[]) arg2)[iA3];
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).y);
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).y);
        i1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        i0 = i0 | i1;
        ((byte[]) arg2)[iA3] = (byte) i0;
        iA3 = 3;
        i0 = ((byte[]) arg2)[iA3];
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).width);
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).width);
        i1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        i0 = i0 | i1;
        ((byte[]) arg2)[iA3] = (byte) i0;
        iA3 = 4;
        i0 = ((byte[]) arg2)[iA3];
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).height);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) arg1).height);
        iA1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).diff(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
        iA1 = iA1 | i0;
        ((byte[]) arg2)[iA3] = (byte) iA1;
        return;
    }

    /** fillStandard([D[I)V */
    public static void fillStandard(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o20 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        long l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).position);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).x);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).y);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).width);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).height);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).alpha);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).elevation);
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).rotation);
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).rotationX);
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).rotationY);
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).scaleX);
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).scaleY);
                    i14 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).mPivotX);
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).mPivotY);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).translationX);
                    i16 = i1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).translationY);
                    i17 = i1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).translationZ);
                    i18 = i1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).mPathRotate);
                    i0 = 18;
                    i19 = i1;
                    o1 = new float[i0];
                    i20 = 0;
                    o20 = null;
                    ((float[]) o1)[i20] = Float.intBitsToFloat(i2);
                    i2 = 1;
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i3);
                    i3 = 2;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i4);
                    i3 = 3;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i5);
                    i3 = 4;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i6);
                    i3 = 5;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i7);
                    i3 = 6;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i8);
                    i3 = 7;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i9);
                    i3 = 8;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i10);
                    i3 = 9;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i11);
                    i3 = 10;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i12);
                    i3 = 11;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i13);
                    i3 = 12;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i14);
                    i3 = 13;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i15);
                    i3 = 14;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i16);
                    i3 = 15;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i17);
                    i3 = 16;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i18);
                    i3 = 17;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i19);
                    o4 = arg2;
                    i3 = i20;
                case 1:
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i3 >= i5) { block = 5; continue; }
                case 2:
                    i5 = ((int[]) o4)[i3];
                    if (i5 >= i0) { block = 4; continue; }
                case 3:
                    i6 = i20 + 1;
                    i5 = Float.floatToRawIntBits(((float[]) o1)[i5]);
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    ((double[]) arg1)[i20] = Double.longBitsToDouble(l7);
                    i20 = i6;
                case 4:
                    i3 = i3 + i2;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** getCustomData(Ljava/lang/String;[DI)I */
    public static int getCustomData(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).attributes;
                    arg1 = ((api.java.util.LinkedHashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).numberOfInterpolatedValues();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).getValueToInterpolate());
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    ((double[]) arg2)[arg3] = Double.longBitsToDouble(l2);
                    return i1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).numberOfInterpolatedValues();
                    o1 = new float[i0];
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).getValuesToInterpolate(o1);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (iA1 >= i0) { block = 5; continue; }
                case 4:
                    i2 = arg3 + 1;
                    i3 = Float.floatToRawIntBits(((float[]) o1)[iA1]);
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    ((double[]) arg2)[arg3] = Double.longBitsToDouble(l3);
                    iA1 = iA1 + 1;
                    arg3 = i2;
                    block = 3; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** getCustomDataCount(Ljava/lang/String;)I */
    public static int getCustomDataCount(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).attributes;
        arg1 = ((api.java.util.LinkedHashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
        iA1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).numberOfInterpolatedValues();
        return iA1;
    }

    /** hasCustomData(Ljava/lang/String;)Z */
    public static int hasCustomData(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).attributes;
        iA1 = ((api.java.util.AbstractMap) o0).containsKey(arg1);
        return iA1;
    }

    /** setBounds(FFFF)V */
    public static void setBounds(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).x = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).y = Float.intBitsToFloat(bits2);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).width = Float.intBitsToFloat(bits3);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).height = Float.intBitsToFloat(bits4);
        return;
    }

    /** setState(Landroid/graphics/Rect;Landroid/view/View;IF)V */
    public static void setState(Object self, Object arg1, Object arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Rect) arg1).left;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.graphics.Rect) arg1).top;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.graphics.Rect) arg1).width();
                    i2 = Float.floatToRawIntBits((float) i2);
                    iA1 = ((api.android.graphics.Rect) arg1).height();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).setBounds(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).applyParameters(arg2);
                    iA1 = 0x7fc00000;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotX = Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).mPivotY = Float.intBitsToFloat(iA1);
                    iA1 = 1;
                    iA2 = 0x42b40000;
                    if (arg3 == iA1) { block = 4; continue; }
                case 1:
                    iA1 = 2;
                    if (arg3 == iA1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) + Float.intBitsToFloat(iA2));
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation = Float.intBitsToFloat(bits4);
                    block = 5; continue;
                case 4:
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA2));
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation = Float.intBitsToFloat(bits4);
                case 5:
                    return;
            }
        }
    }

    /** setState(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/ConstraintSet;II)V */
    public static void setState$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Rect) arg1).left;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.graphics.Rect) arg1).top;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.graphics.Rect) arg1).width();
                    i2 = Float.floatToRawIntBits((float) i2);
                    iA1 = ((api.android.graphics.Rect) arg1).height();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).setBounds(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getParameters(arg4);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).applyParameters$2(arg1);
                    iA1 = 1;
                    iA2 = 0x42b40000;
                    if (arg3 == iA1) { block = 7; continue; }
                case 1:
                    iA1 = 2;
                    if (arg3 == iA1) { block = 5; continue; }
                case 2:
                    iA1 = 3;
                    if (arg3 == iA1) { block = 7; continue; }
                case 3:
                    iA1 = 4;
                    if (arg3 == iA1) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation = Float.intBitsToFloat(iA1);
                    iA2 = 0x43340000;
                    iA2 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
                    if (iA2 <= 0) { block = 8; continue; }
                case 6:
                    iA2 = 0x43b40000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation = Float.intBitsToFloat(iA1);
                    block = 8; continue;
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).rotation = Float.intBitsToFloat(iA1);
                case 8:
                    return;
            }
        }
    }

    /** setState(Landroid/view/View;)V */
    public static void setState$3(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getX());
        i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getY());
        i2 = ((api.android.view.View) arg1).getWidth();
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = ((api.android.view.View) arg1).getHeight();
        i3 = Float.floatToRawIntBits((float) i3);
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).setBounds(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) self).applyParameters(arg1);
        return;
    }
}
