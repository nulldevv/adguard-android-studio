package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.CurveFit */
public abstract class CurveFit {
    public static final int CONSTANT = 2;
    public static final int LINEAR = 1;
    public static int SPLINE;

    /** getPos(DI)D */
    public abstract double getPos(double arg1, int arg2);

    /** getPos(D[D)V */
    public abstract void getPos$(double arg1, double[] arg2);

    /** getPos(D[F)V */
    public abstract void getPos$$(double arg1, float[] arg2);

    /** getSlope(DI)D */
    public abstract double getSlope(double arg1, int arg2);

    /** getSlope(D[D)V */
    public abstract void getSlope$(double arg1, double[] arg2);

    /** getTimePoints()[D */
    public abstract double[] getTimePoints();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** get(I[D[[D)Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public static Object get(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 1;
                    i2 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg1 = i2;
                case 2:
                    if (arg1 == 0) { block = 6; continue; }
                case 3:
                    if (arg1 == i2) { block = 5; continue; }
                case 4:
                    oA0 = api.androidx.constraintlayout.core.motion.utils.LinearCurveFit.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) oA0).$init(arg2, arg3);
                    return oA0;
                case 5:
                    oA0 = api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant.$allocate();
                    i0 = 0;
                    o0 = null;
                    l1 = Double.doubleToRawLongBits(((double[]) arg2)[i0]);
                    arg2 = ((Object[]) arg3)[i0];
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant) oA0).$init(Double.longBitsToDouble(l1), arg2);
                    return oA0;
                case 6:
                    oA0 = api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) oA0).$init(arg2, arg3);
                    return oA0;
            }
        }
    }

    /** getArc([I[D[[D)Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public static Object getArc(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.motion.utils.ArcCurveFit.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit) o0).$init(arg1, arg2, arg3);
        return o0;
    }
}
