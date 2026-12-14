package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.StepCurve */
public final class StepCurve {
    public static boolean DEBUG;
    /** Landroidx/constraintlayout/core/motion/utils/MonotonicCurveFit; */
    public Object mCurveFit;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l2 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.motion.utils.Easing) self).$init();
                    ((api.androidx.constraintlayout.core.motion.utils.Easing) self).str = arg1;
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 / 2;
                    o0 = new double[i0];
                    i1 = 40;
                    i1 = ((api.java.lang.String) arg1).indexOf(i1);
                    i1 = i1 + 1;
                    i2 = 44;
                    i3 = ((api.java.lang.String) arg1).indexOf(i2, i1);
                    i4 = 0;
                    o4 = null;
                case 1:
                    i5 = -1;
                    if (i3 == i5) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.lang.String) arg1).substring(i1, i3);
                    o1 = ((api.java.lang.String) o1).trim();
                    i5 = i4 + 1;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o1));
                    ((double[]) o0)[i4] = Double.longBitsToDouble(l6);
                    i1 = i3 + 1;
                    i3 = ((api.java.lang.String) arg1).indexOf(i2, i1);
                    i4 = i5;
                    block = 1; continue;
                case 3:
                    i2 = 41;
                    i2 = ((api.java.lang.String) arg1).indexOf(i2, i1);
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i2);
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i1 = i4 + 1;
                    l2 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(arg1));
                    ((double[]) o0)[i4] = Double.longBitsToDouble(l2);
                    arg1 = api.java.util.Arrays.copyOf$6(o0, i1);
                    arg1 = api.androidx.constraintlayout.core.motion.utils.StepCurve.genSpline(arg1);
                    ((api.androidx.constraintlayout.core.motion.utils.StepCurve) self).mCurveFit = arg1;
                    return;
            }
        }
    }

    /** genSpline(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/MonotonicCurveFit; */
    public static Object genSpline(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\\s+";
                    arg1 = ((api.java.lang.String) arg1).split(o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = new double[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    l3 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o3));
                    ((double[]) o1)[i2] = Double.longBitsToDouble(l3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.androidx.constraintlayout.core.motion.utils.StepCurve.genSpline(o1);
                    return arg1;
            }
        }
    }

    /** genSpline([D)Landroidx/constraintlayout/core/motion/utils/MonotonicCurveFit; */
    public static Object genSpline$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i10 = 0, i12 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, l10 = 0L, l13 = 0L, l15 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 3;
                    i2 = 2;
                    i1 = i1 - i2;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = 1;
                    i3 = i3 - i4;
                    l5 = Double.doubleToRawLongBits((double) i3);
                    l7 = 4607182418800017408L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) / Double.longBitsToDouble(l5));
                    o2 = new int[i2];
                    ((int[]) o2)[i4] = i4;
                    i4 = 0;
                    o4 = null;
                    ((int[]) o2)[i4] = i1;
                    o9 = api.java.lang.Double.TYPE;
                    o2 = api.java.lang.reflect.Array.newInstance(o9, o2);
                    o2 = bridge.Runtime.cast(o2, double[][].class);
                    o1 = new double[i1];
                    i9 = i4;
                case 1:
                    i10 = java.lang.reflect.Array.getLength(o0);
                    if (i9 >= i10) { block = 5; continue; }
                case 2:
                    l10 = Double.doubleToRawLongBits(((double[]) o0)[i9]);
                    i12 = i9 + i3;
                    o13 = ((Object[]) o2)[i12];
                    ((double[]) o13)[i4] = Double.longBitsToDouble(l10);
                    l13 = Double.doubleToRawLongBits((double) i9);
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l5));
                    ((double[]) o1)[i12] = Double.longBitsToDouble(l13);
                    if (i9 <= 0) { block = 4; continue; }
                case 3:
                    i12 = i3 * 2;
                    i12 = i12 + i9;
                    o15 = ((Object[]) o2)[i12];
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) + Double.longBitsToDouble(l7));
                    ((double[]) o15)[i4] = Double.longBitsToDouble(l16);
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l7));
                    ((double[]) o1)[i12] = Double.longBitsToDouble(l15);
                    i12 = i9 + -1;
                    o15 = ((Object[]) o2)[i12];
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l7));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l5));
                    ((double[]) o15)[i4] = Double.longBitsToDouble(l10);
                    l10 = -4616189618054758400L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l10));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l5));
                    ((double[]) o1)[i12] = Double.longBitsToDouble(l13);
                case 4:
                    i9 = i9 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).$init(o1, o2);
                    o1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = " 0 ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    l5 = 0L;
                    l5 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getPos(Double.longBitsToDouble(l5), i4));
                    ((api.java.lang.StringBuilder) o2).append(Double.longBitsToDouble(l5));
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = " 1 ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getPos(Double.longBitsToDouble(l7), i4));
                    ((api.java.lang.StringBuilder) o2).append(Double.longBitsToDouble(l3));
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(o2);
                    return o0;
            }
        }
    }

    /** get(D)D */
    public static double get(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.StepCurve) self).mCurveFit;
        i1 = 0;
        o1 = null;
        bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getPos(Double.longBitsToDouble(bits1), i1));
        return Double.longBitsToDouble(bits1);
    }

    /** getDiff(D)D */
    public static double getDiff(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.StepCurve) self).mCurveFit;
        i1 = 0;
        o1 = null;
        bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getSlope(Double.longBitsToDouble(bits1), i1));
        return Double.longBitsToDouble(bits1);
    }
}
