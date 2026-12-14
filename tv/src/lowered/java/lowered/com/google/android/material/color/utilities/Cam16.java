package lowered.com.google.android.material.color.utilities;

/** com.google.android.material.color.utilities.Cam16 */
public final class Cam16 {
    /** [[D */
    public static double[][] CAM16RGB_TO_XYZ;
    /** [[D */
    public static double[][] XYZ_TO_CAM16RGB;
    public double astar;
    public double bstar;
    public double chroma;
    public double hue;
    public double j;
    public double jstar;
    public double m;
    public double q;
    public double s;
    /** [D */
    public double[] tempArray;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = 3;
        o1 = new double[i0];
        ((double[]) o1)[0] = Double.longBitsToDouble(4600900581866978926L);
        ((double[]) o1)[1] = Double.longBitsToDouble(4604031457306329131L);
        ((double[]) o1)[2] = Double.longBitsToDouble(-4635794904125409757L);
        o2 = new double[i0];
        ((double[]) o2)[0] = Double.longBitsToDouble(-4625191989450698851L);
        ((double[]) o2)[1] = Double.longBitsToDouble(4608103017614246721L);
        ((double[]) o2)[2] = Double.longBitsToDouble(4586769078869824727L);
        o3 = new double[i0];
        ((double[]) o3)[0] = Double.longBitsToDouble(-4656431766712308090L);
        ((double[]) o3)[1] = Double.longBitsToDouble(4587215547722483729L);
        ((double[]) o3)[2] = Double.longBitsToDouble(4606760224349349933L);
        o1 = new double[][] {(double[]) o1, (double[]) o2, (double[]) o3};
        api.com.google.android.material.color.utilities.Cam16.XYZ_TO_CAM16RGB = o1;
        o1 = new double[i0];
        ((double[]) o1)[0] = Double.longBitsToDouble(4611064827022865511L);
        ((double[]) o1)[1] = Double.longBitsToDouble(-4616138931392032233L);
        ((double[]) o1)[2] = Double.longBitsToDouble(4594543040505068257L);
        o2 = new double[i0];
        ((double[]) o2)[0] = Double.longBitsToDouble(4600652677442466630L);
        ((double[]) o2)[1] = Double.longBitsToDouble(4603772720463705113L);
        ((double[]) o2)[2] = Double.longBitsToDouble(-4647045267811766492L);
        o0 = new double[i0];
        ((double[]) o0)[0] = Double.longBitsToDouble(-4643148813942544530L);
        ((double[]) o0)[1] = Double.longBitsToDouble(-4638293581903180231L);
        ((double[]) o0)[2] = Double.longBitsToDouble(4607407438453239198L);
        o0 = new double[][] {(double[]) o1, (double[]) o2, (double[]) o0};
        api.com.google.android.material.color.utilities.Cam16.CAM16RGB_TO_XYZ = o0;
        return;
    }

    /** <init>(DDDDDDDDD)V */
    public static void initialize(Object self, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long bits2 = Double.doubleToRawLongBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        long bits4 = Double.doubleToRawLongBits(arg4);
        long bits5 = Double.doubleToRawLongBits(arg5);
        long bits6 = Double.doubleToRawLongBits(arg6);
        long bits7 = Double.doubleToRawLongBits(arg7);
        long bits8 = Double.doubleToRawLongBits(arg8);
        long bits9 = Double.doubleToRawLongBits(arg9);
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        i1 = 3;
        o1 = new double[i1];
        ((double[]) o1)[0] = Double.longBitsToDouble(0L);
        ((double[]) o1)[1] = Double.longBitsToDouble(0L);
        ((double[]) o1)[2] = Double.longBitsToDouble(0L);
        ((api.com.google.android.material.color.utilities.Cam16) o0).tempArray = o1;
        l1 = bits1;
        ((api.com.google.android.material.color.utilities.Cam16) o0).hue = Double.longBitsToDouble(l1);
        l1 = bits2;
        ((api.com.google.android.material.color.utilities.Cam16) o0).chroma = Double.longBitsToDouble(l1);
        l1 = bits3;
        ((api.com.google.android.material.color.utilities.Cam16) o0).j = Double.longBitsToDouble(l1);
        l1 = bits4;
        ((api.com.google.android.material.color.utilities.Cam16) o0).q = Double.longBitsToDouble(l1);
        l1 = bits5;
        ((api.com.google.android.material.color.utilities.Cam16) o0).m = Double.longBitsToDouble(l1);
        l1 = bits6;
        ((api.com.google.android.material.color.utilities.Cam16) o0).s = Double.longBitsToDouble(l1);
        l1 = bits7;
        ((api.com.google.android.material.color.utilities.Cam16) o0).jstar = Double.longBitsToDouble(l1);
        l1 = bits8;
        ((api.com.google.android.material.color.utilities.Cam16) o0).astar = Double.longBitsToDouble(l1);
        l1 = bits9;
        ((api.com.google.android.material.color.utilities.Cam16) o0).bstar = Double.longBitsToDouble(l1);
        return;
    }

    /** fromInt(I)Lcom/google/android/material/color/utilities/Cam16; */
    public static Object fromInt(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.com.google.android.material.color.utilities.ViewingConditions.DEFAULT;
        oA0 = api.com.google.android.material.color.utilities.Cam16.fromIntInViewingConditions(arg1, o0);
        return oA0;
    }

    /** fromIntInViewingConditions(ILcom/google/android/material/color/utilities/ViewingConditions;)Lcom/google/android/material/color/utilities/Cam16; */
    public static Object fromIntInViewingConditions(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        i0 = arg1;
        i1 = 0xff0000;
        i1 = i1 & i0;
        i1 = i1 >> 16;
        i2 = 65280;
        i2 = i2 & i0;
        i2 = i2 >> 8;
        i0 = i0 & 255;
        l3 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(i1));
        l1 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(i2));
        l5 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.linearized(i0));
        l7 = 4601099658084187286L;
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l3));
        l9 = 4600113940642081913L;
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l1));
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
        l9 = 4595671593572523358L;
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l5));
        l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
        l7 = 4596827742536767164L;
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l3));
        l9 = 4604617168452267173L;
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l1));
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
        l9 = 4589866978952703325L;
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l5));
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
        l7 = 4581226238680505381L;
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l7));
        l7 = 4593251078828733646L;
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l7));
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l1));
        l0 = 4606735164339439408L;
        l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l0));
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
        o17 = arg2;
        o0 = api.com.google.android.material.color.utilities.Cam16.fromXyzInViewingConditions(Double.longBitsToDouble(l11), Double.longBitsToDouble(l13), Double.longBitsToDouble(l15), o17);
        return o0;
    }

    /** fromJch(DDD)Lcom/google/android/material/color/utilities/Cam16; */
    public static Object fromJch(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o6 = null, oA0 = null;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        o6 = api.com.google.android.material.color.utilities.ViewingConditions.DEFAULT;
        l0 = bits0;
        l2 = bits1;
        l4 = bits2;
        oA0 = api.com.google.android.material.color.utilities.Cam16.fromJchInViewingConditions(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), Double.longBitsToDouble(l4), o6);
        return oA0;
    }

    /** fromJchInViewingConditions(DDDLcom/google/android/material/color/utilities/ViewingConditions;)Lcom/google/android/material/color/utilities/Cam16; */
    public static Object fromJchInViewingConditions(double arg1, double arg2, double arg3, Object arg4) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, o19 = null;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L;
        l5 = bits0;
        l3 = bits1;
        l1 = bits2;
        l7 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getC());
        l11 = 4616189618054758400L;
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l7));
        l9 = 4636737291354636288L;
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l9));
        l9 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l13)));
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l9));
        l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getAw());
        l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l11));
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l9));
        l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getFlRoot());
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l9));
        l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getFlRoot());
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l9));
        l9 = l15;
        l13 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l13)));
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l13));
        l17 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getC());
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l17));
        l17 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getAw());
        l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) + Double.longBitsToDouble(l11));
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) / Double.longBitsToDouble(l17));
        l11 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l13)));
        l13 = 4632233691727265792L;
        l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l13));
        l17 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(bits2)));
        l13 = 4610334938539176756L;
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(bits0));
        l19 = 4574720472685930873L;
        l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) * Double.longBitsToDouble(bits0));
        l21 = 4607182418800017408L;
        l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) + Double.longBitsToDouble(l21));
        l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) / Double.longBitsToDouble(l19));
        l19 = 4582228873984682964L;
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l19));
        l15 = Double.doubleToRawLongBits(api.java.lang.Math.log1p(Double.longBitsToDouble(l15)));
        l19 = 4631369514167189216L;
        l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) * Double.longBitsToDouble(l15));
        l15 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l17)));
        l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l19));
        l17 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l17)));
        l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) * Double.longBitsToDouble(l19));
        o19 = api.com.google.android.material.color.utilities.Cam16.$allocate();
        o0 = o19;
        ((api.com.google.android.material.color.utilities.Cam16) o0).$init(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3), Double.longBitsToDouble(l5), Double.longBitsToDouble(l7), Double.longBitsToDouble(l9), Double.longBitsToDouble(l11), Double.longBitsToDouble(l13), Double.longBitsToDouble(l15), Double.longBitsToDouble(l17));
        return o19;
    }

    /** fromUcs(DDD)Lcom/google/android/material/color/utilities/Cam16; */
    public static Object fromUcs(double arg1, double arg2, double arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o6 = null, oA0 = null;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        o6 = api.com.google.android.material.color.utilities.ViewingConditions.DEFAULT;
        l0 = bits0;
        l2 = bits1;
        l4 = bits2;
        oA0 = api.com.google.android.material.color.utilities.Cam16.fromUcsInViewingConditions(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), Double.longBitsToDouble(l4), o6);
        return oA0;
    }

    /** fromUcsInViewingConditions(DDDLcom/google/android/material/color/utilities/ViewingConditions;)Lcom/google/android/material/color/utilities/Cam16; */
    public static Object fromUcsInViewingConditions(double arg1, double arg2, double arg3, Object arg4) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, o10 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(bits1), Double.longBitsToDouble(bits2)));
                    l2 = 4582228873984682964L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.expm1(Double.longBitsToDouble(l0)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getFlRoot());
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
                    l0 = bits1;
                    l2 = bits2;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l2), Double.longBitsToDouble(bits1)));
                    l2 = 4633260481411531256L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l2 = 0L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    l2 = 4645040803167600640L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                case 2:
                    l8 = l0;
                    l0 = 4636737291354636288L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l0));
                    l2 = 4574720472685930873L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l2 = 4607182418800017408L;
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) / Double.longBitsToDouble(l2));
                    o10 = arg4;
                    o0 = api.com.google.android.material.color.utilities.Cam16.fromJchInViewingConditions(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6), Double.longBitsToDouble(l8), o10);
                    return o0;
            }
        }
    }

    /** fromXyzInViewingConditions(DDDLcom/google/android/material/color/utilities/ViewingConditions;)Lcom/google/android/material/color/utilities/Cam16; */
    public static Object fromXyzInViewingConditions(double arg1, double arg2, double arg3, Object arg4) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o4 = null, o18 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L, l35 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.color.utilities.Cam16.XYZ_TO_CAM16RGB;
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
                    l9 = Double.doubleToRawLongBits(((double[]) o0)[i1]);
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(bits0));
                    l11 = Double.doubleToRawLongBits(((double[]) o0)[i5]);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(bits1));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l11));
                    l11 = Double.doubleToRawLongBits(((double[]) o0)[i6]);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(bits2));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l11));
                    o0 = ((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getRgbD();
                    l0 = Double.doubleToRawLongBits(((double[]) o0)[i1]);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l3));
                    o2 = ((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getRgbD();
                    l2 = Double.doubleToRawLongBits(((double[]) o2)[i5]);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l7));
                    o4 = ((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getRgbD();
                    l4 = Double.doubleToRawLongBits(((double[]) o4)[i6]);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l9));
                    l6 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getFl());
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l0)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
                    l8 = 4636737291354636288L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l8));
                    l10 = 4601237667291888353L;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l10)));
                    l12 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getFl());
                    l14 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l2)));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l14));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) / Double.longBitsToDouble(l8));
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l12), Double.longBitsToDouble(l10)));
                    l14 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getFl());
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l4)));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l16));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) / Double.longBitsToDouble(l8));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l14), Double.longBitsToDouble(l10)));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.signum(Double.longBitsToDouble(l0)));
                    l14 = 4645744490609377280L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l14));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l6));
                    l16 = 4628329633800288993L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l16));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l6));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.signum(Double.longBitsToDouble(l2)));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l14));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l12));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) + Double.longBitsToDouble(l16));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l12));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.signum(Double.longBitsToDouble(l4)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l14));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l10));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) + Double.longBitsToDouble(l16));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l10));
                    l6 = 4622382067542392832L;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l6));
                    l12 = -4600427019358961664L;
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l2));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) + Double.longBitsToDouble(l12));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) + Double.longBitsToDouble(l4));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) / Double.longBitsToDouble(l6));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    l12 = 4611686018427387904L;
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l12));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l14));
                    l14 = 4621256167635550208L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l14));
                    l14 = 4626322717216342016L;
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l14));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l14));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) + Double.longBitsToDouble(l2));
                    l18 = 4626604192193052672L;
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) * Double.longBitsToDouble(l4));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) + Double.longBitsToDouble(l18));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) / Double.longBitsToDouble(l14));
                    l18 = 4630826316843712512L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l18));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l4));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l14));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l6), Double.longBitsToDouble(l10)));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l2)));
                    l4 = 0L;
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                    l14 = 4645040803167600640L;
                    if (i4 >= 0) { block = 3; continue; }
                case 1:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l14));
                case 2:
                    l19 = l2;
                    block = 5; continue;
                case 3:
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l14));
                    if (i4 < 0) { block = 2; continue; }
                case 4:
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l14));
                    block = 2; continue;
                case 5:
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l19)));
                    l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getNbb());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getAw());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getC());
                    l21 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getZ());
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l21));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l4)));
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l8));
                    l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getC());
                    l4 = 4616189618054758400L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l0));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) / Double.longBitsToDouble(l8));
                    l21 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l8)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l21));
                    l21 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getAw());
                    l21 = Double.doubleToRawLongBits(Double.longBitsToDouble(l21) + Double.longBitsToDouble(l4));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l21));
                    l21 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getFlRoot());
                    l25 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l21));
                    l0 = 4626362123713081508L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l19), Double.longBitsToDouble(l0));
                    if (i0 >= 0) { block = 7; continue; }
                case 6:
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) + Double.longBitsToDouble(l14));
                    block = 8; continue;
                case 7:
                    l14 = l19;
                case 8:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l14)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l12));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
                    l12 = 4615739258092021350L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l12));
                    l12 = 4598175219545276416L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l12));
                    l12 = 4660676196825845445L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l12));
                    l12 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getNc());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l12));
                    l12 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getNcb());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l12));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l10), Double.longBitsToDouble(l6)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l6));
                    l6 = 4599166011463297925L;
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) + Double.longBitsToDouble(l6));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l16));
                    l6 = 4598895795485655695L;
                    l10 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getN());
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l10)));
                    l10 = 4610064722561534525L;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l6));
                    l6 = 4604750475001237340L;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l10), Double.longBitsToDouble(l6)));
                    l10 = 4606281698874543309L;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l10)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l8)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l6));
                    l21 = l0;
                    l8 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getFlRoot());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l8));
                    l27 = l0;
                    l8 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getC());
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
                    l8 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg4).getAw());
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l4));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l8));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l6)));
                    l6 = 4632233691727265792L;
                    l29 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l6));
                    l4 = 4610334938539176756L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l23));
                    l6 = 4574720472685930873L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l23));
                    l8 = 4607182418800017408L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    l31 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
                    l4 = 4582228873984682964L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.log1p(Double.longBitsToDouble(l0)));
                    l4 = 4631369514167189216L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l2)));
                    l35 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    o0 = api.com.google.android.material.color.utilities.Cam16.$allocate();
                    o18 = o0;
                    ((api.com.google.android.material.color.utilities.Cam16) o18).$init(Double.longBitsToDouble(l19), Double.longBitsToDouble(l21), Double.longBitsToDouble(l23), Double.longBitsToDouble(l25), Double.longBitsToDouble(l27), Double.longBitsToDouble(l29), Double.longBitsToDouble(l31), Double.longBitsToDouble(l33), Double.longBitsToDouble(l35));
                    return o0;
            }
        }
    }

    /** distance(Lcom/google/android/material/color/utilities/Cam16;)D */
    public static double distance(Object self, Object arg1) throws Throwable {
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getJstar());
        l2 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) arg1).getJstar());
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
        l2 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getAstar());
        l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) arg1).getAstar());
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l4));
        l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getBstar());
        l6 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) arg1).getBstar());
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l6));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l0));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l0)));
        l2 = 4603849755075763241L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
        l2 = 4609028894647239311L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** getAstar()D */
    public static double getAstar(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).astar);
        return Double.longBitsToDouble(l0);
    }

    /** getBstar()D */
    public static double getBstar(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).bstar);
        return Double.longBitsToDouble(l0);
    }

    /** getChroma()D */
    public static double getChroma(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).chroma);
        return Double.longBitsToDouble(l0);
    }

    /** getHue()D */
    public static double getHue(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).hue);
        return Double.longBitsToDouble(l0);
    }

    /** getJ()D */
    public static double getJ(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).j);
        return Double.longBitsToDouble(l0);
    }

    /** getJstar()D */
    public static double getJstar(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).jstar);
        return Double.longBitsToDouble(l0);
    }

    /** getM()D */
    public static double getM(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).m);
        return Double.longBitsToDouble(l0);
    }

    /** getQ()D */
    public static double getQ(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).q);
        return Double.longBitsToDouble(l0);
    }

    /** getS()D */
    public static double getS(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).s);
        return Double.longBitsToDouble(l0);
    }

    /** toInt()I */
    public static int toInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.google.android.material.color.utilities.ViewingConditions.DEFAULT;
        i0 = ((api.com.google.android.material.color.utilities.Cam16) self).viewed(o0);
        return i0;
    }

    /** viewed(Lcom/google/android/material/color/utilities/ViewingConditions;)I */
    public static int viewed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        o0 = ((api.com.google.android.material.color.utilities.Cam16) self).tempArray;
        arg1 = ((api.com.google.android.material.color.utilities.Cam16) self).xyzInViewingConditions(arg1, o0);
        i0 = 0;
        o0 = null;
        l1 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        i0 = 1;
        l3 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        i0 = 2;
        l5 = Double.doubleToRawLongBits(((double[]) arg1)[i0]);
        iA1 = api.com.google.android.material.color.utilities.ColorUtils.argbFromXyz(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
        return iA1;
    }

    /** xyzInViewingConditions(Lcom/google/android/material/color/utilities/ViewingConditions;[D)[D */
    public static Object xyzInViewingConditions(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i2 = 0;
                    o2 = null;
                    l3 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getChroma());
                    l5 = 0L;
                    i3 = bridge.Runtime.cmpl(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    l7 = 4636737291354636288L;
                    if (i3 == 0) { block = 4; continue; }
                case 1:
                    l3 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getJ());
                    i3 = bridge.Runtime.cmpl(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    l3 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getChroma());
                    l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getJ());
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l7));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l9)));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l9));
                    block = 5; continue;
                case 4:
                    l3 = l5;
                case 5:
                    l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getN());
                    l11 = 4598895795485655695L;
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l11), Double.longBitsToDouble(l9)));
                    l11 = 4610064722561534525L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l9));
                    l9 = 4604750475001237340L;
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l11), Double.longBitsToDouble(l9)));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l9));
                    l9 = 4607682818758614130L;
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l3), Double.longBitsToDouble(l9)));
                    l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getHue());
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l9)));
                    l11 = 4611686018427387904L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l9));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l11)));
                    l13 = 4615739258092021350L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l13));
                    l13 = 4598175219545276416L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l13));
                    l13 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getAw());
                    l15 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Cam16) self).getJ());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l7));
                    l15 = 4607182418800017408L;
                    l17 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getC());
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l17));
                    l17 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getZ());
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l17));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l7)));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l0));
                    l0 = 4660676196825845445L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l0));
                    l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getNc());
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l0));
                    l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getNcb());
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l0));
                    l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getNbb());
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) / Double.longBitsToDouble(l0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l9)));
                    l7 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l9)));
                    l9 = 4599166011463297925L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l13));
                    l15 = 4627167142146473984L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l15));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l3));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l15));
                    l15 = 4622382067542392832L;
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l3));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l7));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l15));
                    l15 = 4637300241308057600L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l15));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l0));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l3));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l11));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l0));
                    l0 = 4646800021772042240L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l0));
                    l0 = 4646641692097642496L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l7));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l13));
                    l3 = 4643774165772402688L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l9));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l3));
                    l3 = 4653885274701430784L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l3));
                    l11 = 4651048534701768704L;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l7));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l11));
                    l15 = 4643299176749203456L;
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l9));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l15));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l3));
                    l15 = 4641944578423783424L;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l15));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l7));
                    l7 = 4663648937956081664L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l7));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l9));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) / Double.longBitsToDouble(l3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l0)));
                    l7 = 4628329633800288993L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l7));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l0)));
                    l15 = 4645744490609377280L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) - Double.longBitsToDouble(l9));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l9));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l5), Double.longBitsToDouble(l3)));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.signum(Double.longBitsToDouble(l0)));
                    l9 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getFl());
                    l17 = 4636737291354636288L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) / Double.longBitsToDouble(l9));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l9));
                    l9 = 4612543846927839427L;
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l3), Double.longBitsToDouble(l9)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l11)));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l7));
                    l17 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l11)));
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) - Double.longBitsToDouble(l17));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l17));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l5), Double.longBitsToDouble(l3)));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.signum(Double.longBitsToDouble(l11)));
                    l17 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getFl());
                    l19 = 4636737291354636288L;
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) / Double.longBitsToDouble(l17));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l17));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l3), Double.longBitsToDouble(l9)));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l13)));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l7));
                    l7 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l13)));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) - Double.longBitsToDouble(l7));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l15));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l5), Double.longBitsToDouble(l3)));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.signum(Double.longBitsToDouble(l13)));
                    l7 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getFl());
                    l13 = 4636737291354636288L;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) / Double.longBitsToDouble(l7));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l3), Double.longBitsToDouble(l9)));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l3));
                    o3 = ((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getRgbD();
                    l3 = Double.doubleToRawLongBits(((double[]) o3)[i2]);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l3));
                    o3 = ((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getRgbD();
                    i4 = 1;
                    l7 = Double.doubleToRawLongBits(((double[]) o3)[i4]);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l7));
                    o3 = ((api.com.google.android.material.color.utilities.ViewingConditions) arg1).getRgbD();
                    i7 = 2;
                    l8 = Double.doubleToRawLongBits(((double[]) o3)[i7]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) / Double.longBitsToDouble(l8));
                    o3 = api.com.google.android.material.color.utilities.Cam16.CAM16RGB_TO_XYZ;
                    o8 = ((Object[]) o3)[i2];
                    l9 = Double.doubleToRawLongBits(((double[]) o8)[i2]);
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l0));
                    l13 = Double.doubleToRawLongBits(((double[]) o8)[i4]);
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l11));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l13));
                    l13 = Double.doubleToRawLongBits(((double[]) o8)[i7]);
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l5));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l13));
                    o8 = ((Object[]) o3)[i4];
                    l13 = Double.doubleToRawLongBits(((double[]) o8)[i2]);
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l0));
                    l15 = Double.doubleToRawLongBits(((double[]) o8)[i4]);
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l11));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l15));
                    l15 = Double.doubleToRawLongBits(((double[]) o8)[i7]);
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l5));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l15));
                    o3 = ((Object[]) o3)[i7];
                    l15 = Double.doubleToRawLongBits(((double[]) o3)[i2]);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l15));
                    l15 = Double.doubleToRawLongBits(((double[]) o3)[i4]);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l15));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l11));
                    l11 = Double.doubleToRawLongBits(((double[]) o3)[i7]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l11));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l5));
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    ((double[]) arg2)[i2] = Double.longBitsToDouble(l9);
                    ((double[]) arg2)[i4] = Double.longBitsToDouble(l13);
                    ((double[]) arg2)[i7] = Double.longBitsToDouble(l0);
                    return arg2;
                case 7:
                    i3 = 3;
                    o3 = new double[i3];
                    ((double[]) o3)[i2] = Double.longBitsToDouble(l9);
                    ((double[]) o3)[i4] = Double.longBitsToDouble(l13);
                    ((double[]) o3)[i7] = Double.longBitsToDouble(l0);
                    return o3;
            }
        }
    }
}
