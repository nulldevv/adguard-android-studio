package lowered.androidx.constraintlayout.core.motion.utils;

/** Easing.java (androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) */
public final class Easing$CubicEasing {
    public static double d_error;
    public static double error;
    public double x1;
    public double x2;
    public double y1;
    public double y2;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(DDDD)V */
    public static void initialize(Object self, double arg1, double arg2, double arg3, double arg4) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long bits2 = Double.doubleToRawLongBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        long bits4 = Double.doubleToRawLongBits(arg4);
        ((api.androidx.constraintlayout.core.motion.utils.Easing) self).$init();
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).setup(Double.longBitsToDouble(bits1), Double.longBitsToDouble(bits2), Double.longBitsToDouble(bits3), Double.longBitsToDouble(bits4));
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        ((api.androidx.constraintlayout.core.motion.utils.Easing) self).$init();
        ((api.androidx.constraintlayout.core.motion.utils.Easing) self).str = arg1;
        i0 = 40;
        i0 = ((api.java.lang.String) arg1).indexOf(i0);
        i1 = 44;
        i2 = ((api.java.lang.String) arg1).indexOf(i1, i0);
        i0 = i0 + 1;
        o0 = ((api.java.lang.String) arg1).substring(i0, i2);
        o0 = ((api.java.lang.String) o0).trim();
        l3 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).x1 = Double.longBitsToDouble(l3);
        i2 = i2 + 1;
        i0 = ((api.java.lang.String) arg1).indexOf(i1, i2);
        o2 = ((api.java.lang.String) arg1).substring(i2, i0);
        o2 = ((api.java.lang.String) o2).trim();
        l2 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o2));
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).y1 = Double.longBitsToDouble(l2);
        i0 = i0 + 1;
        i1 = ((api.java.lang.String) arg1).indexOf(i1, i0);
        o0 = ((api.java.lang.String) arg1).substring(i0, i1);
        o0 = ((api.java.lang.String) o0).trim();
        l2 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).x2 = Double.longBitsToDouble(l2);
        i1 = i1 + 1;
        i0 = 41;
        i0 = ((api.java.lang.String) arg1).indexOf(i0, i1);
        arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
        arg1 = ((api.java.lang.String) arg1).trim();
        l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(arg1));
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).y2 = Double.longBitsToDouble(l0);
        return;
    }

    /** getDiffX(D)D */
    public static double getDiffX(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        l0 = 4607182418800017408L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(bits1));
        l4 = 4613937818241073152L;
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l2));
        l8 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).x1);
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
        l10 = 4618441417868443648L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l10));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits1));
        l10 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).x2);
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l8));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l8));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l2));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits1));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits1));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l10));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l0));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l4));
        return Double.longBitsToDouble(l6);
    }

    /** getDiffY(D)D */
    public static double getDiffY(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        l0 = 4607182418800017408L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(bits1));
        l4 = 4613937818241073152L;
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l2));
        l8 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).y1);
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
        l10 = 4618441417868443648L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l10));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits1));
        l10 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).y2);
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l8));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l8));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l2));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits1));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits1));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l10));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l0));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l4));
        return Double.longBitsToDouble(l6);
    }

    /** getX(D)D */
    public static double getX(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L, l2 = 0L, l4 = 0L;
        l0 = 4607182418800017408L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(bits1));
        l2 = 4613937818241073152L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits1));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits1));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits1));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits1));
        bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).x1);
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).x2);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l0));
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l4));
        return Double.longBitsToDouble(bits1);
    }

    /** getY(D)D */
    public static double getY(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L, l2 = 0L, l4 = 0L;
        l0 = 4607182418800017408L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(bits1));
        l2 = 4613937818241073152L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits1));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits1));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits1));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits1));
        bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).y1);
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).y2);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l0));
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l4));
        return Double.longBitsToDouble(bits1);
    }

    /** get(D)D */
    public static double get(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        int i2 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    if (i2 > 0) { block = 2; continue; }
                case 1:
                    return Double.longBitsToDouble(l0);
                case 2:
                    l0 = 4607182418800017408L;
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    if (i2 < 0) { block = 4; continue; }
                case 3:
                    return Double.longBitsToDouble(l0);
                case 4:
                    l0 = 4602678819172646912L;
                    l2 = l0;
                    l4 = l2;
                case 5:
                    l6 = Double.doubleToRawLongBits(api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing.error);
                    i6 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l6));
                    if (i6 <= 0) { block = 9; continue; }
                case 6:
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getX(Double.longBitsToDouble(l4)));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(l6), Double.longBitsToDouble(bits1));
                    if (i6 >= 0) { block = 8; continue; }
                case 7:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l2));
                    block = 5; continue;
                case 8:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l2));
                    block = 5; continue;
                case 9:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l2));
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getX(Double.longBitsToDouble(l0)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getX(Double.longBitsToDouble(l4)));
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getY(Double.longBitsToDouble(l0)));
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getY(Double.longBitsToDouble(l4)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l6));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits1));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l6));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l2));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(l4);
            }
        }
    }

    /** getDiff(D)D */
    public static double getDiff(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        int i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4602678819172646912L;
                    l2 = l0;
                    l4 = l2;
                case 1:
                    l6 = Double.doubleToRawLongBits(api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing.d_error);
                    i6 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l6));
                    if (i6 <= 0) { block = 5; continue; }
                case 2:
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getX(Double.longBitsToDouble(l4)));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(l6), Double.longBitsToDouble(bits1));
                    if (i6 >= 0) { block = 4; continue; }
                case 3:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 4:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 5:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l2));
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getX(Double.longBitsToDouble(bits1)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getX(Double.longBitsToDouble(l4)));
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getY(Double.longBitsToDouble(bits1)));
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).getY(Double.longBitsToDouble(l4)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(bits1));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l2));
                    return Double.longBitsToDouble(l4);
            }
        }
    }

    /** setup(DDDD)V */
    public static void setup(Object self, double arg1, double arg2, double arg3, double arg4) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long bits2 = Double.doubleToRawLongBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        long bits4 = Double.doubleToRawLongBits(arg4);
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).x1 = Double.longBitsToDouble(bits1);
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).y1 = Double.longBitsToDouble(bits2);
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).x2 = Double.longBitsToDouble(bits3);
        ((api.androidx.constraintlayout.core.motion.utils.Easing$CubicEasing) self).y2 = Double.longBitsToDouble(bits4);
        return;
    }
}
