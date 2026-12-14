package lowered.androidx.core.graphics;

/** androidx.core.graphics.ColorUtils */
public final class ColorUtils {
    public static final int MIN_ALPHA_SEARCH_MAX_ITERATIONS = 10;
    public static final int MIN_ALPHA_SEARCH_PRECISION = 1;
    /** Ljava/lang/ThreadLocal; */
    public static Object TEMP_ARRAY;
    public static final double XYZ_EPSILON = 0x1.2231832fcac8ep-7d;
    public static final double XYZ_KAPPA = 0x1.c3a6666666666p+9d;
    public static final double XYZ_WHITE_REFERENCE_X = 0x1.7c3020c49ba5ep+6d;
    public static final double XYZ_WHITE_REFERENCE_Y = 0x1.9000000000000p+6d;
    public static final double XYZ_WHITE_REFERENCE_Z = 0x1.b3883126e978dp+6d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.core.graphics.ColorUtils.TEMP_ARRAY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** HSLToColor([F)I */
    public static int HSLToColor(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = Float.floatToRawIntBits(((float[]) arg1)[i0]);
                    i2 = 1;
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    i3 = 2;
                    iA0 = Float.floatToRawIntBits(((float[]) arg1)[i3]);
                    i3 = 0x40000000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(i3));
                    i5 = 0x3f800000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    i2 = 0x3f000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) - Float.intBitsToFloat(i2));
                    i2 = 0x42700000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) % Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = i1 / 60;
                    i2 = 0x437f0000;
                    switch (i1) {
                        case 0: block = 7; continue;
                        case 1: block = 6; continue;
                        case 2: block = 5; continue;
                        case 3: block = 4; continue;
                        case 4: block = 3; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    iA0 = i0;
                    i1 = iA0;
                    i3 = i1;
                    block = 8; continue;
                case 2:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(iA0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(i2));
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(iA0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i2));
                    iA0 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    block = 8; continue;
                case 3:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(iA0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(i2));
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(iA0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    iA0 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    block = 8; continue;
                case 4:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(iA0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i2));
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(iA0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    iA0 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    block = 8; continue;
                case 5:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(iA0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(iA0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i2));
                    iA0 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    block = 8; continue;
                case 6:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(iA0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(iA0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(i2));
                    iA0 = api.java.lang.Math.round(Float.intBitsToFloat(iA0));
                    block = 8; continue;
                case 7:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(iA0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(iA0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i2));
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i5));
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(i2));
                    iA0 = api.java.lang.Math.round(Float.intBitsToFloat(iA0));
                case 8:
                    i2 = 255;
                    i1 = api.androidx.core.graphics.ColorUtils.constrain(i1, i0, i2);
                    i3 = api.androidx.core.graphics.ColorUtils.constrain(i3, i0, i2);
                    iA0 = api.androidx.core.graphics.ColorUtils.constrain(iA0, i0, i2);
                    iA0 = api.android.graphics.Color.rgb(i1, i3, iA0);
                    return iA0;
            }
        }
    }

    /** LABToColor(DDD)I */
    public static int LABToColor(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o6 = null, o7 = null, oA0 = null;
        int iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        o7 = api.androidx.core.graphics.ColorUtils.getTempDouble3Array();
        l0 = bits0;
        l2 = bits1;
        l4 = bits2;
        o6 = o7;
        api.androidx.core.graphics.ColorUtils.LABToXYZ(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), Double.longBitsToDouble(l4), o6);
        iA0 = 0;
        oA0 = null;
        l0 = Double.doubleToRawLongBits(((double[]) o7)[iA0]);
        iA0 = 1;
        l2 = Double.doubleToRawLongBits(((double[]) o7)[iA0]);
        iA0 = 2;
        l4 = Double.doubleToRawLongBits(((double[]) o7)[iA0]);
        iA0 = api.androidx.core.graphics.ColorUtils.XYZToColor(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
        return iA0;
    }

    /** LABToXYZ(DDD[D)V */
    public static void LABToXYZ(double arg1, double arg2, double arg3, Object arg4) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o0 = null;
        int i0 = 0, i6 = 0, i10 = 0, i16 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4625196817309499392L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(l0));
                    l4 = 4637863191261478912L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l4));
                    l6 = 4647503709213818880L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l6));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l2));
                    l8 = 4641240890982006784L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) / Double.longBitsToDouble(l8));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l8));
                    l10 = 4613937818241073152L;
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l10)));
                    l14 = 4576258758203452558L;
                    i16 = bridge.Runtime.cmpl(Double.longBitsToDouble(l12), Double.longBitsToDouble(l14));
                    l17 = 4651156726645941862L;
                    if (i16 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l4));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l0));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l17));
                case 3:
                    l6 = 4620692795244483847L;
                    i6 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l6));
                    if (i6 <= 0) { block = 5; continue; }
                case 4:
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l2), Double.longBitsToDouble(l10)));
                    block = 6; continue;
                case 5:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l17));
                case 6:
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l10)));
                    i10 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l14));
                    if (i10 <= 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l4));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l0));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l17));
                case 9:
                    l0 = 4636388754964724318L;
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l0));
                    i0 = 0;
                    o0 = null;
                    ((double[]) arg4)[i0] = Double.longBitsToDouble(l12);
                    l0 = 4636737291354636288L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
                    i0 = 1;
                    ((double[]) arg4)[i0] = Double.longBitsToDouble(l2);
                    l0 = 4637362376909166477L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l0));
                    i0 = 2;
                    ((double[]) arg4)[i0] = Double.longBitsToDouble(l6);
                    return;
            }
        }
    }

    /** M3HCTToColor(FFF)I */
    public static int M3HCTToColor(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits0 = api.androidx.core.content.res.CamColor.toColor(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return bits0;
    }

    /** RGBToHSL(III[F)V */
    public static void RGBToHSL(int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = 0x437f0000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(i0));
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3)));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0)));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3)));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1)));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i4 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i5 = 0x3f800000;
                    i6 = 0;
                    o6 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg2 = i6;
                    i2 = arg2;
                    block = 8; continue;
                case 2:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg1));
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(arg3));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(i2));
                    arg1 = 0x40c00000;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) % Float.intBitsToFloat(arg1));
                    block = 7; continue;
                case 4:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg2));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) - Float.intBitsToFloat(arg1));
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(i2));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) + Float.intBitsToFloat(i4));
                    block = 7; continue;
                case 6:
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i2));
                    arg2 = 0x40800000;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(arg1));
                case 7:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(arg1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(arg1));
                case 8:
                    arg1 = 0x42700000;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(arg1));
                    arg1 = 0x43b40000;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) % Float.intBitsToFloat(arg1));
                    arg3 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i6));
                    if (arg3 >= 0) { block = 10; continue; }
                case 9:
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(arg1));
                case 10:
                    arg3 = 0;
                    oA2 = null;
                    arg1 = Float.floatToRawIntBits(api.androidx.core.graphics.ColorUtils.constrain(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i6), Float.intBitsToFloat(arg1)));
                    ((float[]) arg4)[arg3] = Float.intBitsToFloat(arg1);
                    arg1 = 1;
                    arg2 = Float.floatToRawIntBits(api.androidx.core.graphics.ColorUtils.constrain(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6), Float.intBitsToFloat(i5)));
                    ((float[]) arg4)[arg1] = Float.intBitsToFloat(arg2);
                    arg1 = 2;
                    arg2 = Float.floatToRawIntBits(api.androidx.core.graphics.ColorUtils.constrain(Float.intBitsToFloat(i3), Float.intBitsToFloat(i6), Float.intBitsToFloat(i5)));
                    ((float[]) arg4)[arg1] = Float.intBitsToFloat(arg2);
                    return;
            }
        }
    }

    /** RGBToLAB(III[D)V */
    public static void RGBToLAB(int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o6 = null, oA0 = null;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        api.androidx.core.graphics.ColorUtils.RGBToXYZ(arg1, arg2, arg3, arg4);
        arg1 = 0;
        oA0 = null;
        l0 = Double.doubleToRawLongBits(((double[]) arg4)[arg1]);
        arg1 = 1;
        l2 = Double.doubleToRawLongBits(((double[]) arg4)[arg1]);
        arg1 = 2;
        l4 = Double.doubleToRawLongBits(((double[]) arg4)[arg1]);
        o6 = arg4;
        api.androidx.core.graphics.ColorUtils.XYZToLAB(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), Double.longBitsToDouble(l4), o6);
        return;
    }

    /** RGBToXYZ(III[D)V */
    public static void RGBToXYZ(int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg4;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 3;
                    if (i1 != i2) { block = 13; continue; }
                case 1:
                    i1 = arg1;
                    l1 = Double.doubleToRawLongBits((double) i1);
                    l3 = 4643176031446892544L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                    l5 = 4585990280393462802L;
                    i7 = bridge.Runtime.cmpg(Double.longBitsToDouble(l1), Double.longBitsToDouble(l5));
                    l8 = 4612586738352862003L;
                    l10 = 4607430116779522785L;
                    l12 = 4588087156379966505L;
                    l14 = 4623462931452961751L;
                    if (i7 >= 0) { block = 4; continue; }
                case 2:
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l14));
                case 3:
                    i7 = arg2;
                    block = 5; continue;
                case 4:
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l12));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l10));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l1), Double.longBitsToDouble(l8)));
                    block = 3; continue;
                case 5:
                    l8 = Double.doubleToRawLongBits((double) i7);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l3));
                    i7 = bridge.Runtime.cmpg(Double.longBitsToDouble(l8), Double.longBitsToDouble(l5));
                    if (i7 >= 0) { block = 8; continue; }
                case 6:
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l14));
                case 7:
                    i7 = arg3;
                    block = 9; continue;
                case 8:
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l12));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l10));
                    l10 = 4612586738352862003L;
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l10)));
                    block = 7; continue;
                case 9:
                    l10 = Double.doubleToRawLongBits((double) i7);
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) / Double.longBitsToDouble(l3));
                    i3 = bridge.Runtime.cmpg(Double.longBitsToDouble(l10), Double.longBitsToDouble(l5));
                    if (i3 >= 0) { block = 11; continue; }
                case 10:
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) / Double.longBitsToDouble(l14));
                    block = 12; continue;
                case 11:
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) + Double.longBitsToDouble(l12));
                    l3 = 4607430116779522785L;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) / Double.longBitsToDouble(l3));
                    l3 = 4612586738352862003L;
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l10), Double.longBitsToDouble(l3)));
                case 12:
                    l3 = 4601100757863216290L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l1));
                    l5 = 4600113568824896677L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l8));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    l5 = 4595671218152458420L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l10));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    l5 = 4636737291354636288L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l5));
                    i7 = 0;
                    o7 = null;
                    ((double[]) o0)[i7] = Double.longBitsToDouble(l3);
                    l3 = 4596827742536767164L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l1));
                    l12 = 4604617168452267173L;
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l8));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l12));
                    l12 = 4589866978952703325L;
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l10));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l12));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l5));
                    i7 = 1;
                    ((double[]) o0)[i7] = Double.longBitsToDouble(l3);
                    l3 = 4581220067668151973L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
                    l3 = 4593253685872485938L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l3));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l8));
                    l3 = 4606736562436907729L;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l3));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l10));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l5));
                    i3 = 2;
                    ((double[]) o0)[i3] = Double.longBitsToDouble(l1);
                    return;
                case 13:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "outXyz must have a length of 3.";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** XYZToColor(DDD)I */
    public static int XYZToColor(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i8 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4614479601276245823L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits0));
                    l2 = -4613770284334934970L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits1));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    l2 = -4620718437840042171L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits2));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    l2 = 4636737291354636288L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
                    l4 = -4616469741951580845L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits0));
                    l6 = 4611126671353668488L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits1));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l6));
                    l6 = 4586141601340942451L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits2));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l6));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l2));
                    l6 = 4588188037011619604L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits0));
                    l8 = -4626854141972371735L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(bits1));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    l8 = 4607439123978777526L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(bits2));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l2));
                    l2 = 4569365555819558681L;
                    i8 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    l9 = 4623462931452961751L;
                    l11 = 4588087156379966505L;
                    l13 = 4601177619296856747L;
                    l15 = 4607430116779522785L;
                    if (i8 <= 0) { block = 2; continue; }
                case 1:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l13)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l15));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l11));
                    block = 3; continue;
                case 2:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l9));
                case 3:
                    i8 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l2));
                    if (i8 <= 0) { block = 5; continue; }
                case 4:
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l4), Double.longBitsToDouble(l13)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l15));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l11));
                    block = 6; continue;
                case 5:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l9));
                case 6:
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l2));
                    if (i2 <= 0) { block = 8; continue; }
                case 7:
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l13)));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l15));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l11));
                    block = 9; continue;
                case 8:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l9));
                case 9:
                    l6 = 4643176031446892544L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l6));
                    l0 = api.java.lang.Math.round(Double.longBitsToDouble(l0));
                    i0 = (int) l0;
                    i1 = 0;
                    o1 = null;
                    i8 = 255;
                    i0 = api.androidx.core.graphics.ColorUtils.constrain(i0, i1, i8);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l6));
                    l4 = api.java.lang.Math.round(Double.longBitsToDouble(l4));
                    i4 = (int) l4;
                    i4 = api.androidx.core.graphics.ColorUtils.constrain(i4, i1, i8);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l6));
                    l2 = api.java.lang.Math.round(Double.longBitsToDouble(l2));
                    i2 = (int) l2;
                    i1 = api.androidx.core.graphics.ColorUtils.constrain(i2, i1, i8);
                    i0 = api.android.graphics.Color.rgb(i0, i4, i1);
                    return i0;
            }
        }
    }

    /** XYZToLAB(DDD[D)V */
    public static void XYZToLAB(double arg1, double arg2, double arg3, Object arg4) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o2 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    i1 = 3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    l0 = 4636388754964724318L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
                    bits0 = Double.doubleToRawLongBits(api.androidx.core.graphics.ColorUtils.pivotXyzComponent(Double.longBitsToDouble(bits0)));
                    l0 = 4636737291354636288L;
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(api.androidx.core.graphics.ColorUtils.pivotXyzComponent(Double.longBitsToDouble(bits1)));
                    l0 = 4637362376909166477L;
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) / Double.longBitsToDouble(l0));
                    bits2 = Double.doubleToRawLongBits(api.androidx.core.graphics.ColorUtils.pivotXyzComponent(Double.longBitsToDouble(bits2)));
                    l0 = 4637863191261478912L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
                    l2 = 4625196817309499392L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
                    l2 = 0L;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l2), Double.longBitsToDouble(l0)));
                    i2 = 0;
                    o2 = null;
                    ((double[]) arg4)[i2] = Double.longBitsToDouble(l0);
                    l0 = 4647503709213818880L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(bits1));
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    i0 = 1;
                    ((double[]) arg4)[i0] = Double.longBitsToDouble(bits0);
                    bits0 = 4641240890982006784L;
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(bits2));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits0));
                    iA0 = 2;
                    ((double[]) arg4)[iA0] = Double.longBitsToDouble(bits1);
                    return;
                case 2:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "outLab must have a length of 3.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** blendARGB(IIF)I */
    public static int blendARGB(int arg1, int arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = 0x3f800000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits2));
        i1 = api.android.graphics.Color.alpha(arg1);
        i1 = Float.floatToRawIntBits((float) i1);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
        i2 = api.android.graphics.Color.alpha(arg2);
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits2));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        i2 = api.android.graphics.Color.red(arg1);
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
        i3 = api.android.graphics.Color.red(arg2);
        i3 = Float.floatToRawIntBits((float) i3);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits2));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        i3 = api.android.graphics.Color.green(arg1);
        i3 = Float.floatToRawIntBits((float) i3);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i0));
        i4 = api.android.graphics.Color.green(arg2);
        i4 = Float.floatToRawIntBits((float) i4);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits2));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
        arg1 = api.android.graphics.Color.blue(arg1);
        arg1 = Float.floatToRawIntBits((float) arg1);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
        arg2 = api.android.graphics.Color.blue(arg2);
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(bits2));
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(arg2));
        arg2 = (int) Float.intBitsToFloat(i1);
        bits2 = (int) Float.intBitsToFloat(i2);
        i0 = (int) Float.intBitsToFloat(i3);
        arg1 = (int) Float.intBitsToFloat(arg1);
        arg1 = api.android.graphics.Color.argb(arg2, bits2, i0, arg1);
        return arg1;
    }

    /** blendHSL([F[FF[F)V */
    public static void blendHSL(Object arg1, Object arg2, float arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    i1 = 3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits2));
                    i1 = 0;
                    o1 = null;
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    i3 = Float.floatToRawIntBits(((float[]) arg2)[i1]);
                    i2 = Float.floatToRawIntBits(api.androidx.core.graphics.ColorUtils.circularInterpolate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits2)));
                    ((float[]) arg4)[i1] = Float.intBitsToFloat(i2);
                    i1 = 1;
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(((float[]) arg2)[i1]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    ((float[]) arg4)[i1] = Float.intBitsToFloat(i2);
                    i1 = 2;
                    iA0 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) * Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(((float[]) arg2)[i1]);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(bits2));
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) + Float.intBitsToFloat(iA1));
                    ((float[]) arg4)[i1] = Float.intBitsToFloat(iA0);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "result must have a length of 3.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** blendLAB([D[DD[D)V */
    public static void blendLAB(Object arg1, Object arg2, double arg3, Object arg4) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    i1 = 3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    l0 = 4607182418800017408L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(bits2));
                    i2 = 0;
                    o2 = null;
                    l3 = Double.doubleToRawLongBits(((double[]) arg1)[i2]);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l0));
                    l5 = Double.doubleToRawLongBits(((double[]) arg2)[i2]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(bits2));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    ((double[]) arg4)[i2] = Double.longBitsToDouble(l3);
                    i2 = 1;
                    l3 = Double.doubleToRawLongBits(((double[]) arg1)[i2]);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l0));
                    l5 = Double.doubleToRawLongBits(((double[]) arg2)[i2]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(bits2));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    ((double[]) arg4)[i2] = Double.longBitsToDouble(l3);
                    i2 = 2;
                    l3 = Double.doubleToRawLongBits(((double[]) arg1)[i2]);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l0));
                    lA0 = Double.doubleToRawLongBits(((double[]) arg2)[i2]);
                    lA0 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA0) * Double.longBitsToDouble(bits2));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(lA0));
                    ((double[]) arg4)[i2] = Double.longBitsToDouble(l3);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "outResult must have a length of 3.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** calculateContrast(II)D */
    public static double calculateContrast(int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.graphics.Color.alpha(arg2);
                    i1 = 255;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = api.android.graphics.Color.alpha(arg1);
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.core.graphics.ColorUtils.compositeColors(arg1, arg2);
                case 3:
                    l0 = Double.doubleToRawLongBits(api.androidx.core.graphics.ColorUtils.calculateLuminance(arg1));
                    l2 = 4587366580439587226L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    lA0 = Double.doubleToRawLongBits(api.androidx.core.graphics.ColorUtils.calculateLuminance(arg2));
                    lA0 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA0) + Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l0), Double.longBitsToDouble(lA0)));
                    lA0 = Double.doubleToRawLongBits(api.java.lang.Math.min(Double.longBitsToDouble(l0), Double.longBitsToDouble(lA0)));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(lA0));
                    return Double.longBitsToDouble(l2);
                case 4:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "background can not be translucent: #";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA1 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** calculateLuminance(I)D */
    public static double calculateLuminance(int arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l2 = 0L;
        o0 = api.androidx.core.graphics.ColorUtils.getTempDouble3Array();
        api.androidx.core.graphics.ColorUtils.colorToXYZ(arg1, o0);
        arg1 = 1;
        l0 = Double.doubleToRawLongBits(((double[]) o0)[arg1]);
        l2 = 4636737291354636288L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** calculateMinimumAlpha(IIF)I */
    public static int calculateMinimumAlpha(int arg1, int arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.graphics.Color.alpha(arg2);
                    i1 = 255;
                    if (i0 != i1) { block = 11; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(arg1, i1);
                    l2 = Double.doubleToRawLongBits(api.androidx.core.graphics.ColorUtils.calculateContrast(i0, arg2));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits2));
                    bits2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                    if (bits2 >= 0) { block = 3; continue; }
                case 2:
                    arg1 = -1;
                    return arg1;
                case 3:
                    bits2 = 0;
                    oA2 = null;
                    i0 = bits2;
                case 4:
                    i2 = 10;
                    if (bits2 > i2) { block = 10; continue; }
                case 5:
                    i2 = i1 - i0;
                    i3 = 1;
                    if (i2 <= i3) { block = 10; continue; }
                case 6:
                    i2 = i0 + i1;
                    i2 = i2 / 2;
                    i3 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(arg1, i2);
                    l6 = Double.doubleToRawLongBits(api.androidx.core.graphics.ColorUtils.calculateContrast(i3, arg2));
                    i3 = bridge.Runtime.cmpg(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4));
                    if (i3 >= 0) { block = 8; continue; }
                case 7:
                    i0 = i2;
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    bits2 = bits2 + 1;
                    block = 4; continue;
                case 10:
                    return i1;
                case 11:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "background can not be translucent: #";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA1 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** circularInterpolate(FFF)F */
    public static float circularInterpolate(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits0));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i1 = 0x43340000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i1 = 0x43b40000;
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits0));
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(i1));
                    block = 4; continue;
                case 3:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i1));
                case 4:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits0));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits2));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(bits1));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) % Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** colorToHSL(I[F)V */
    public static void colorToHSL(int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.android.graphics.Color.red(arg1);
        i1 = api.android.graphics.Color.green(arg1);
        arg1 = api.android.graphics.Color.blue(arg1);
        api.androidx.core.graphics.ColorUtils.RGBToHSL(i0, i1, arg1, arg2);
        return;
    }

    /** colorToLAB(I[D)V */
    public static void colorToLAB(int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.android.graphics.Color.red(arg1);
        i1 = api.android.graphics.Color.green(arg1);
        arg1 = api.android.graphics.Color.blue(arg1);
        api.androidx.core.graphics.ColorUtils.RGBToLAB(i0, i1, arg1, arg2);
        return;
    }

    /** colorToM3HCT(I[F)V */
    public static void colorToM3HCT(int arg1, Object arg2) throws Throwable {
        api.androidx.core.content.res.CamColor.getM3HCTfromColor(arg1, arg2);
        return;
    }

    /** colorToXYZ(I[D)V */
    public static void colorToXYZ(int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.android.graphics.Color.red(arg1);
        i1 = api.android.graphics.Color.green(arg1);
        arg1 = api.android.graphics.Color.blue(arg1);
        api.androidx.core.graphics.ColorUtils.RGBToXYZ(i0, i1, arg1, arg2);
        return;
    }

    /** compositeAlpha(II)I */
    public static int compositeAlpha(int arg1, int arg2) throws Throwable {
        arg2 = 255 - arg2;
        arg1 = 255 - arg1;
        arg2 = arg2 * arg1;
        arg2 = arg2 / 255;
        arg1 = 255 - arg2;
        return arg1;
    }

    /** compositeColors(II)I */
    public static int compositeColors(int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = api.android.graphics.Color.alpha(arg2);
        i1 = api.android.graphics.Color.alpha(arg1);
        i2 = api.androidx.core.graphics.ColorUtils.compositeAlpha(i1, i0);
        i3 = api.android.graphics.Color.red(arg1);
        i4 = api.android.graphics.Color.red(arg2);
        i3 = api.androidx.core.graphics.ColorUtils.compositeComponent(i3, i1, i4, i0, i2);
        i4 = api.android.graphics.Color.green(arg1);
        i5 = api.android.graphics.Color.green(arg2);
        i4 = api.androidx.core.graphics.ColorUtils.compositeComponent(i4, i1, i5, i0, i2);
        arg1 = api.android.graphics.Color.blue(arg1);
        arg2 = api.android.graphics.Color.blue(arg2);
        arg1 = api.androidx.core.graphics.ColorUtils.compositeComponent(arg1, i1, arg2, i0, i2);
        arg1 = api.android.graphics.Color.argb(i2, i3, i4, arg1);
        return arg1;
    }

    /** compositeColors(Landroid/graphics/Color;Landroid/graphics/Color;)Landroid/graphics/Color; */
    public static Object compositeColors$2(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.graphics.ColorUtils$Api26Impl.compositeColors(arg1, arg2);
        return arg1;
    }

    /** compositeComponent(IIIII)I */
    public static int compositeComponent(int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    arg1 = arg1 * 255;
                    arg1 = arg1 * arg2;
                    arg3 = arg3 * arg4;
                    arg2 = 255 - arg2;
                    arg3 = arg3 * arg2;
                    arg1 = arg1 + arg3;
                    arg5 = arg5 * 255;
                    arg1 = arg1 / arg5;
                    return arg1;
            }
        }
    }

    /** constrain(FFF)F */
    public static float constrain(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits2)));
                case 3:
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** constrain(III)I */
    public static int constrain$2(int arg1, int arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = api.java.lang.Math.min(arg1, arg3);
                case 3:
                    return arg2;
            }
        }
    }

    /** distanceEuclidean([D[D)D */
    public static double distanceEuclidean(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, lA0 = 0L;
        i0 = 0;
        o0 = null;
        l1 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        l3 = Double.doubleToRawLongBits(((double[]) arg2)[i0]);
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) - Double.longBitsToDouble(l3));
        l3 = 4611686018427387904L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3)));
        i2 = 1;
        l5 = Double.doubleToRawLongBits(((double[]) arg1)[i2]);
        l7 = Double.doubleToRawLongBits(((double[]) arg2)[i2]);
        l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l7));
        l5 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l5), Double.longBitsToDouble(l3)));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l5));
        i2 = 2;
        l5 = Double.doubleToRawLongBits(((double[]) arg1)[i2]);
        lA0 = Double.doubleToRawLongBits(((double[]) arg2)[i2]);
        l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(lA0));
        lA0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l5), Double.longBitsToDouble(l3)));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(lA0));
        lA0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l0)));
        return Double.longBitsToDouble(lA0);
    }

    /** getTempDouble3Array()[D */
    public static Object getTempDouble3Array() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.ColorUtils.TEMP_ARRAY;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, double[].class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 3;
                    o1 = new double[i1];
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                case 2:
                    return o1;
            }
        }
    }

    /** pivotXyzComponent(D)D */
    public static double pivotXyzComponent(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4576258758203452558L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0));
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    l0 = 4599676419421066581L;
                    bits0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0)));
                    block = 3; continue;
                case 2:
                    l0 = 4651156726645941862L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    l0 = 4625196817309499392L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(l0));
                    l0 = 4637863191261478912L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
                case 3:
                    return Double.longBitsToDouble(bits0);
            }
        }
    }

    /** setAlphaComponent(II)I */
    public static int setAlphaComponent(int arg1, int arg2) throws Throwable {
        Object oA0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = 255;
                    if (arg2 > i0) { block = 3; continue; }
                case 2:
                    i0 = 0xffffff;
                    arg1 = arg1 & i0;
                    arg2 = arg2 << 24;
                    arg1 = arg1 | arg2;
                    return arg1;
                case 3:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "alpha must be between 0 and 255.";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }
}
