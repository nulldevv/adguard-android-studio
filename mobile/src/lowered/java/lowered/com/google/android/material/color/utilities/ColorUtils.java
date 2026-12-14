package lowered.com.google.android.material.color.utilities;

/** com.google.android.material.color.utilities.ColorUtils */
public final class ColorUtils {
    /** [[D */
    public static double[][] SRGB_TO_XYZ;
    /** [D */
    public static double[] WHITE_POINT_D65;
    /** [[D */
    public static double[][] XYZ_TO_SRGB;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = 3;
        o1 = new double[i0];
        ((double[]) o1)[0] = Double.longBitsToDouble(4601099658084187286L);
        ((double[]) o1)[1] = Double.longBitsToDouble(4600113940642081913L);
        ((double[]) o1)[2] = Double.longBitsToDouble(4595671593572523358L);
        o2 = new double[i0];
        ((double[]) o2)[0] = Double.longBitsToDouble(4596827742536767164L);
        ((double[]) o2)[1] = Double.longBitsToDouble(4604617168452267173L);
        ((double[]) o2)[2] = Double.longBitsToDouble(4589866978952703325L);
        o3 = new double[i0];
        ((double[]) o3)[0] = Double.longBitsToDouble(4581226238680505381L);
        ((double[]) o3)[1] = Double.longBitsToDouble(4593251078828733646L);
        ((double[]) o3)[2] = Double.longBitsToDouble(4606735164339439408L);
        o1 = new double[][] {(double[]) o1, (double[]) o2, (double[]) o3};
        api.com.google.android.material.color.utilities.ColorUtils.SRGB_TO_XYZ = o1;
        o1 = new double[i0];
        ((double[]) o1)[0] = Double.longBitsToDouble(4614481352003851051L);
        ((double[]) o1)[1] = Double.longBitsToDouble(-4613768189078959972L);
        ((double[]) o1)[2] = Double.longBitsToDouble(-4620713868155266156L);
        o2 = new double[i0];
        ((double[]) o2)[0] = Double.longBitsToDouble(-4616467532924249468L);
        ((double[]) o2)[1] = Double.longBitsToDouble(4611127055713859613L);
        ((double[]) o2)[2] = Double.longBitsToDouble(4586151092215141223L);
        o3 = new double[i0];
        ((double[]) o3)[0] = Double.longBitsToDouble(4588176642817648367L);
        ((double[]) o3)[1] = Double.longBitsToDouble(-4626855754417856510L);
        ((double[]) o3)[2] = Double.longBitsToDouble(4607439934226439676L);
        o1 = new double[][] {(double[]) o1, (double[]) o2, (double[]) o3};
        api.com.google.android.material.color.utilities.ColorUtils.XYZ_TO_SRGB = o1;
        o0 = new double[i0];
        ((double[]) o0)[0] = Double.longBitsToDouble(4636388754964724318L);
        ((double[]) o0)[1] = Double.longBitsToDouble(4636737291354636288L);
        ((double[]) o0)[2] = Double.longBitsToDouble(4637362376909166477L);
        api.com.google.android.material.color.utilities.ColorUtils.WHITE_POINT_D65 = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** alphaFromArgb(I)I */
    public static int alphaFromArgb(int arg1) throws Throwable {
        arg1 = arg1 >> 24;
        arg1 = arg1 & 255;
        return arg1;
    }

    /** argbFromLab(DDD)I */
    public static int argbFromLab(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0, iA2 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        o0 = api.com.google.android.material.color.utilities.ColorUtils.WHITE_POINT_D65;
        l1 = 4625196817309499392L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(l1));
        l1 = 4637863191261478912L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l1));
        l1 = 4647503709213818880L;
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l1));
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(bits0));
        l1 = 4641240890982006784L;
        bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) / Double.longBitsToDouble(l1));
        bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(bits2));
        bits1 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labInvf(Double.longBitsToDouble(bits1)));
        bits0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labInvf(Double.longBitsToDouble(bits0)));
        bits2 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labInvf(Double.longBitsToDouble(bits2)));
        i1 = 0;
        o1 = null;
        l1 = Double.doubleToRawLongBits(((double[]) o0)[i1]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l1));
        iA2 = 1;
        bits1 = Double.doubleToRawLongBits(((double[]) o0)[iA2]);
        l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(bits1));
        iA0 = 2;
        bits0 = Double.doubleToRawLongBits(((double[]) o0)[iA0]);
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) * Double.longBitsToDouble(bits0));
        iA0 = api.com.google.android.material.color.utilities.ColorUtils.argbFromXyz(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
        return iA0;
    }

    /** argbFromLinrgb([D)I */
    public static int argbFromLinrgb(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        i0 = 0;
        o0 = null;
        l0 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        i0 = api.com.google.android.material.color.utilities.ColorUtils.delinearized(Double.longBitsToDouble(l0));
        i1 = 1;
        l1 = Double.doubleToRawLongBits(((double[]) arg1)[i1]);
        i1 = api.com.google.android.material.color.utilities.ColorUtils.delinearized(Double.longBitsToDouble(l1));
        i2 = 2;
        l2 = Double.doubleToRawLongBits(((double[]) arg1)[i2]);
        iA0 = api.com.google.android.material.color.utilities.ColorUtils.delinearized(Double.longBitsToDouble(l2));
        iA0 = api.com.google.android.material.color.utilities.ColorUtils.argbFromRgb(i0, i1, iA0);
        return iA0;
    }

    /** argbFromLstar(D)I */
    public static int argbFromLstar(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int iA0 = 0;
        bits0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.yFromLstar(Double.longBitsToDouble(bits0)));
        iA0 = api.com.google.android.material.color.utilities.ColorUtils.delinearized(Double.longBitsToDouble(bits0));
        iA0 = api.com.google.android.material.color.utilities.ColorUtils.argbFromRgb(iA0, iA0, iA0);
        return iA0;
    }

    /** argbFromRgb(III)I */
    public static int argbFromRgb(int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        arg1 = arg1 & 255;
        arg1 = arg1 << 16;
        i0 = -16777216;
        arg1 = arg1 | i0;
        arg2 = arg2 & 255;
        arg2 = arg2 << 8;
        arg1 = arg1 | arg2;
        arg2 = arg3 & 255;
        arg1 = arg1 | arg2;
        return arg1;
    }

    /** argbFromXyz(DDD)I */
    public static int argbFromXyz(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l9 = 0L;
        o0 = api.com.google.android.material.color.utilities.ColorUtils.XYZ_TO_SRGB;
        i1 = 0;
        o1 = null;
        o2 = ((Object[]) o0)[i1];
        l3 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(bits0));
        i5 = 1;
        l6 = Double.doubleToRawLongBits(((double[]) o2)[i5]);
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits1));
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l6));
        i6 = 2;
        l7 = Double.doubleToRawLongBits(((double[]) o2)[i6]);
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(bits2));
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l7));
        o2 = ((Object[]) o0)[i5];
        l7 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(bits0));
        l9 = Double.doubleToRawLongBits(((double[]) o2)[i5]);
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(bits1));
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
        l9 = Double.doubleToRawLongBits(((double[]) o2)[i6]);
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(bits2));
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
        o0 = ((Object[]) o0)[i6];
        l1 = Double.doubleToRawLongBits(((double[]) o0)[i1]);
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(bits0));
        l9 = Double.doubleToRawLongBits(((double[]) o0)[i5]);
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(bits1));
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l9));
        l5 = Double.doubleToRawLongBits(((double[]) o0)[i6]);
        l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(bits2));
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l5));
        i0 = api.com.google.android.material.color.utilities.ColorUtils.delinearized(Double.longBitsToDouble(l3));
        i3 = api.com.google.android.material.color.utilities.ColorUtils.delinearized(Double.longBitsToDouble(l7));
        i1 = api.com.google.android.material.color.utilities.ColorUtils.delinearized(Double.longBitsToDouble(l1));
        i0 = api.com.google.android.material.color.utilities.ColorUtils.argbFromRgb(i0, i3, i1);
        return i0;
    }

    /** blueFromArgb(I)I */
    public static int blueFromArgb(int arg1) throws Throwable {
        arg1 = arg1 & 255;
        return arg1;
    }

    /** delinearized(D)I */
    public static int delinearized(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA1 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4636737291354636288L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
                    l0 = 4569365555819558681L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0));
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    l0 = 4623462931452961751L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    block = 3; continue;
                case 2:
                    l0 = 4601177619296856747L;
                    bits0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0)));
                    l0 = 4607430116779522785L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    l0 = 4588087156379966505L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l0));
                case 3:
                    l0 = 4643176031446892544L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    bits0 = api.java.lang.Math.round(Double.longBitsToDouble(bits0));
                    iA0 = (int) bits0;
                    iA1 = 0;
                    oA1 = null;
                    i0 = 255;
                    iA0 = api.com.google.android.material.color.utilities.MathUtils.clampInt(iA1, i0, iA0);
                    return iA0;
            }
        }
    }

    /** greenFromArgb(I)I */
    public static int greenFromArgb(int arg1) throws Throwable {
        arg1 = arg1 >> 8;
        arg1 = arg1 & 255;
        return arg1;
    }

    /** isOpaque(I)Z */
    public static int isOpaque(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.google.android.material.color.utilities.ColorUtils.alphaFromArgb(arg1);
                    i0 = 255;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** labF(D)D */
    public static double labF(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4576259018578689238L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0));
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    l0 = 4599676419421066581L;
                    bits0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l0)));
                    return Double.longBitsToDouble(bits0);
                case 2:
                    l0 = 4651156694067819558L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    l0 = 4625196817309499392L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(l0));
                    l0 = 4637863191261478912L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(bits0);
            }
        }
    }

    /** labFromArgb(I)[D */
    public static Object labFromArgb(int arg1) throws Throwable {
        Object o0 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i4 = 0, i7 = 0, i11 = 0, i12 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L, l8 = 0L, l9 = 0L, l12 = 0L, l13 = 0L, l15 = 0L;
        i0 = api.com.google.android.material.color.utilities.ColorUtils.redFromArgb(arg1);
        l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(i0));
        i2 = api.com.google.android.material.color.utilities.ColorUtils.greenFromArgb(arg1);
        l2 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(i2));
        i4 = api.com.google.android.material.color.utilities.ColorUtils.blueFromArgb(arg1);
        l4 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(i4));
        o6 = api.com.google.android.material.color.utilities.ColorUtils.SRGB_TO_XYZ;
        i7 = 0;
        o7 = null;
        o8 = ((Object[]) o6)[i7];
        l9 = Double.doubleToRawLongBits(((double[]) o8)[i7]);
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l0));
        i11 = 1;
        l12 = Double.doubleToRawLongBits(((double[]) o8)[i11]);
        l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l2));
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l12));
        i12 = 2;
        l13 = Double.doubleToRawLongBits(((double[]) o8)[i12]);
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l4));
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l13));
        o8 = ((Object[]) o6)[i11];
        l13 = Double.doubleToRawLongBits(((double[]) o8)[i7]);
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l0));
        l15 = Double.doubleToRawLongBits(((double[]) o8)[i11]);
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l2));
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l15));
        l15 = Double.doubleToRawLongBits(((double[]) o8)[i12]);
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l4));
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l15));
        o6 = ((Object[]) o6)[i12];
        l15 = Double.doubleToRawLongBits(((double[]) o6)[i7]);
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(((double[]) o6)[i11]);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) + Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(((double[]) o6)[i12]);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) + Double.longBitsToDouble(l0));
        o0 = api.com.google.android.material.color.utilities.ColorUtils.WHITE_POINT_D65;
        l1 = Double.doubleToRawLongBits(((double[]) o0)[i7]);
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l1));
        l1 = Double.doubleToRawLongBits(((double[]) o0)[i11]);
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) / Double.longBitsToDouble(l1));
        l0 = Double.doubleToRawLongBits(((double[]) o0)[i12]);
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labF(Double.longBitsToDouble(l9)));
        l2 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labF(Double.longBitsToDouble(l13)));
        l4 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labF(Double.longBitsToDouble(l15)));
        l8 = 4637863191261478912L;
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l2));
        l13 = 4625196817309499392L;
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l13));
        l13 = 4647503709213818880L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l13));
        l13 = 4641240890982006784L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l4));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l13));
        i4 = 3;
        o4 = new double[i4];
        ((double[]) o4)[i7] = Double.longBitsToDouble(l8);
        ((double[]) o4)[i11] = Double.longBitsToDouble(l0);
        ((double[]) o4)[i12] = Double.longBitsToDouble(l2);
        return o4;
    }

    /** labInvf(D)D */
    public static double labInvf(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(bits0));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits0));
                    l2 = 4576259018578689238L;
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    return Double.longBitsToDouble(l0);
                case 2:
                    l0 = 4637863191261478912L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
                    l0 = 4625196817309499392L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l0));
                    l0 = 4651156694067819558L;
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(bits0);
            }
        }
    }

    /** linearized(I)D */
    public static double linearized(int arg1) throws Throwable {
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits((double) arg1);
                    l2 = 4643176031446892544L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
                    l2 = 4585990271170090765L;
                    arg1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    l2 = 4636737291354636288L;
                    if (arg1 > 0) { block = 3; continue; }
                case 1:
                    l4 = 4623462931452961751L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l4));
                case 2:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    return Double.longBitsToDouble(l0);
                case 3:
                    l4 = 4588087156379966505L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l4));
                    l4 = 4607430116779522785L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l4));
                    l4 = 4612586738352862003L;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l4)));
                    block = 2; continue;
            }
        }
    }

    /** lstarFromArgb(I)D */
    public static double lstarFromArgb(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        oA0 = api.com.google.android.material.color.utilities.ColorUtils.xyzFromArgb(arg1);
        i0 = 1;
        l0 = Double.doubleToRawLongBits(((double[]) oA0)[i0]);
        l2 = 4636737291354636288L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labF(Double.longBitsToDouble(l0)));
        l2 = 4637863191261478912L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        l2 = 4625196817309499392L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** lstarFromY(D)D */
    public static double lstarFromY(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L;
        l0 = 4636737291354636288L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
        bits0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labF(Double.longBitsToDouble(bits0)));
        l0 = 4637863191261478912L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
        l0 = 4625196817309499392L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(bits0);
    }

    /** redFromArgb(I)I */
    public static int redFromArgb(int arg1) throws Throwable {
        arg1 = arg1 >> 16;
        arg1 = arg1 & 255;
        return arg1;
    }

    /** whitePointD65()[D */
    public static Object whitePointD65() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.utilities.ColorUtils.WHITE_POINT_D65;
        return o0;
    }

    /** xyzFromArgb(I)[D */
    public static Object xyzFromArgb(int arg1) throws Throwable {
        Object o0 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        i0 = api.com.google.android.material.color.utilities.ColorUtils.redFromArgb(arg1);
        l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(i0));
        i2 = api.com.google.android.material.color.utilities.ColorUtils.greenFromArgb(arg1);
        l2 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(i2));
        arg1 = api.com.google.android.material.color.utilities.ColorUtils.blueFromArgb(arg1);
        l4 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(arg1));
        arg1 = 3;
        oA0 = new double[arg1];
        i6 = 0;
        o6 = null;
        ((double[]) oA0)[i6] = Double.longBitsToDouble(l0);
        i0 = 1;
        ((double[]) oA0)[i0] = Double.longBitsToDouble(l2);
        i0 = 2;
        ((double[]) oA0)[i0] = Double.longBitsToDouble(l4);
        o0 = api.com.google.android.material.color.utilities.ColorUtils.SRGB_TO_XYZ;
        oA0 = api.com.google.android.material.color.utilities.MathUtils.matrixMultiply(oA0, o0);
        return oA0;
    }

    /** yFromLstar(D)D */
    public static double yFromLstar(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L;
        l0 = 4625196817309499392L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(l0));
        l0 = 4637863191261478912L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l0));
        bits0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.labInvf(Double.longBitsToDouble(bits0)));
        l0 = 4636737291354636288L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(bits0);
    }
}
