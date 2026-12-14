package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.CurveFit$Constant */
public final class CurveFit$Constant {
    public double mTime;
    /** [D */
    public double[] mValue;

    /** <init>(D[D)V */
    public static void initialize(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit) self).$init();
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant) self).mTime = Double.longBitsToDouble(bits1);
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant) self).mValue = arg2;
        return;
    }

    /** getPos(DI)D */
    public static double getPos(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object oA1 = null;
        oA1 = ((api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant) self).mValue;
        bits1 = Double.doubleToRawLongBits(((double[]) oA1)[arg2]);
        return Double.longBitsToDouble(bits1);
    }

    /** getPos(D[D)V */
    public static void getPos$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object oA1 = null, oA2 = null;
        int i0 = 0, iA2 = 0;
        oA1 = ((api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant) self).mValue;
        iA2 = 0;
        oA2 = null;
        i0 = java.lang.reflect.Array.getLength(oA1);
        api.java.lang.System.arraycopy(oA1, iA2, arg2, iA2, i0);
        return;
    }

    /** getPos(D[F)V */
    public static void getPos$3(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object oA1 = null, oA2 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    oA1 = null;
                case 1:
                    oA2 = ((api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant) self).mValue;
                    i0 = java.lang.reflect.Array.getLength(oA2);
                    if (iA1 >= i0) { block = 3; continue; }
                case 2:
                    l0 = Double.doubleToRawLongBits(((double[]) oA2)[iA1]);
                    iA2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    ((float[]) arg2)[iA1] = Float.intBitsToFloat(iA2);
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getSlope(DI)D */
    public static double getSlope(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        bits1 = 0L;
        return Double.longBitsToDouble(bits1);
    }

    /** getSlope(D[D)V */
    public static void getSlope$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object oA1 = null, oA2 = null;
        int iA1 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    oA1 = null;
                case 1:
                    oA2 = ((api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant) self).mValue;
                    iA2 = java.lang.reflect.Array.getLength(oA2);
                    if (iA1 >= iA2) { block = 3; continue; }
                case 2:
                    l0 = 0L;
                    ((double[]) arg2)[iA1] = Double.longBitsToDouble(l0);
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getTimePoints()[D */
    public static Object getTimePoints(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.CurveFit$Constant) self).mTime);
        i2 = 1;
        o2 = new double[i2];
        i3 = 0;
        o3 = null;
        ((double[]) o2)[i3] = Double.longBitsToDouble(l0);
        return o2;
    }
}
