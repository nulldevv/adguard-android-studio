package lowered.com.google.android.material.color.utilities;

/** com.google.android.material.color.utilities.ViewingConditions */
public final class ViewingConditions {
    /** Lcom/google/android/material/color/utilities/ViewingConditions; */
    public static Object DEFAULT;
    public double aw;
    public double c;
    public double fl;
    public double flRoot;
    public double n;
    public double nbb;
    public double nc;
    public double ncb;
    /** [D */
    public double[] rgbD;
    public double z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = 4632233691727265792L;
        o0 = api.com.google.android.material.color.utilities.ViewingConditions.defaultWithBackgroundLstar(Double.longBitsToDouble(l0));
        api.com.google.android.material.color.utilities.ViewingConditions.DEFAULT = o0;
        return;
    }

    /** <init>(DDDDDD[DDDD)V */
    public static void initialize(Object self, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, Object arg7, double arg8, double arg9, double arg10) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long bits2 = Double.doubleToRawLongBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        long bits4 = Double.doubleToRawLongBits(arg4);
        long bits5 = Double.doubleToRawLongBits(arg5);
        long bits6 = Double.doubleToRawLongBits(arg6);
        long bits8 = Double.doubleToRawLongBits(arg8);
        long bits9 = Double.doubleToRawLongBits(arg9);
        long bits10 = Double.doubleToRawLongBits(arg10);
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        l1 = bits1;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).n = Double.longBitsToDouble(l1);
        l1 = bits2;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).aw = Double.longBitsToDouble(l1);
        l1 = bits3;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).nbb = Double.longBitsToDouble(l1);
        l1 = bits4;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).ncb = Double.longBitsToDouble(l1);
        l1 = bits5;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).c = Double.longBitsToDouble(l1);
        l1 = bits6;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).nc = Double.longBitsToDouble(l1);
        o1 = arg7;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).rgbD = o1;
        l1 = bits8;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).fl = Double.longBitsToDouble(l1);
        l1 = bits9;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).flRoot = Double.longBitsToDouble(l1);
        l1 = bits10;
        ((api.com.google.android.material.color.utilities.ViewingConditions) o0).z = Double.longBitsToDouble(l1);
        return;
    }

    /** defaultWithBackgroundLstar(D)Lcom/google/android/material/color/utilities/ViewingConditions; */
    public static Object defaultWithBackgroundLstar(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o7 = null, oA0 = null;
        int i7 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        o0 = api.com.google.android.material.color.utilities.ColorUtils.whitePointD65();
        l1 = 4632233691727265792L;
        l1 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.yFromLstar(Double.longBitsToDouble(l1)));
        l3 = 4634156444089534796L;
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
        l3 = 4636737291354636288L;
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
        l5 = 4611686018427387904L;
        i7 = 0;
        o7 = null;
        l3 = bits0;
        oA0 = api.com.google.android.material.color.utilities.ViewingConditions.make(o0, Double.longBitsToDouble(l1), Double.longBitsToDouble(l3), Double.longBitsToDouble(l5), i7);
        return oA0;
    }

    /** make([DDDDZ)Lcom/google/android/material/color/utilities/ViewingConditions; */
    public static Object make(Object arg1, double arg2, double arg3, double arg4, int arg5) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        long bits3 = Double.doubleToRawLongBits(arg4);
        Object o2 = null, o3 = null, o7 = null, o8 = null, o11 = null, o24 = null, o37 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i14 = 0, i17 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l17 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l25 = 0L, l26 = 0L, l27 = 0L, l28 = 0L, l29 = 0L, l31 = 0L, l33 = 0L, l35 = 0L, l38 = 0L, l40 = 0L, l42 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = bits1;
                    i2 = 3;
                    l3 = 4591870180066957722L;
                    l5 = bits2;
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5)));
                    o7 = api.com.google.android.material.color.utilities.Cam16.XYZ_TO_CAM16RGB;
                    i8 = 0;
                    o8 = null;
                    l9 = Double.doubleToRawLongBits(((double[]) arg1)[i8]);
                    o11 = ((Object[]) o7)[i8];
                    l12 = Double.doubleToRawLongBits(((double[]) o11)[i8]);
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l9));
                    i14 = 1;
                    l15 = Double.doubleToRawLongBits(((double[]) arg1)[i14]);
                    l17 = Double.doubleToRawLongBits(((double[]) o11)[i14]);
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) * Double.longBitsToDouble(l15));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) + Double.longBitsToDouble(l17));
                    i17 = 2;
                    l18 = Double.doubleToRawLongBits(((double[]) arg1)[i17]);
                    l20 = Double.doubleToRawLongBits(((double[]) o11)[i17]);
                    l20 = Double.doubleToRawLongBits(Double.longBitsToDouble(l20) * Double.longBitsToDouble(l18));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) + Double.longBitsToDouble(l20));
                    o11 = ((Object[]) o7)[i14];
                    l20 = Double.doubleToRawLongBits(((double[]) o11)[i8]);
                    l20 = Double.doubleToRawLongBits(Double.longBitsToDouble(l20) * Double.longBitsToDouble(l9));
                    l22 = Double.doubleToRawLongBits(((double[]) o11)[i14]);
                    l22 = Double.doubleToRawLongBits(Double.longBitsToDouble(l22) * Double.longBitsToDouble(l15));
                    l20 = Double.doubleToRawLongBits(Double.longBitsToDouble(l20) + Double.longBitsToDouble(l22));
                    l22 = Double.doubleToRawLongBits(((double[]) o11)[i17]);
                    l22 = Double.doubleToRawLongBits(Double.longBitsToDouble(l22) * Double.longBitsToDouble(l18));
                    l20 = Double.doubleToRawLongBits(Double.longBitsToDouble(l20) + Double.longBitsToDouble(l22));
                    o7 = ((Object[]) o7)[i17];
                    l22 = Double.doubleToRawLongBits(((double[]) o7)[i8]);
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l22));
                    l22 = Double.doubleToRawLongBits(((double[]) o7)[i14]);
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l22));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l15));
                    l15 = Double.doubleToRawLongBits(((double[]) o7)[i17]);
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) * Double.longBitsToDouble(l15));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l18));
                    l15 = 4621819117588971520L;
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits3) / Double.longBitsToDouble(l15));
                    l22 = 4605380978949069210L;
                    l35 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) + Double.longBitsToDouble(l22));
                    l18 = 4606281698874543309L;
                    i7 = bridge.Runtime.cmpl(Double.longBitsToDouble(l35), Double.longBitsToDouble(l18));
                    if (i7 < 0) { block = 3; continue; }
                case 1:
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l35) - Double.longBitsToDouble(l18));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) * Double.longBitsToDouble(l15));
                    l22 = 4603489467105573601L;
                    l24 = 4604390187031047700L;
                    l15 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.lerp(Double.longBitsToDouble(l22), Double.longBitsToDouble(l24), Double.longBitsToDouble(l26)));
                case 2:
                    l33 = l15;
                    block = 4; continue;
                case 3:
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l35) - Double.longBitsToDouble(l22));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) * Double.longBitsToDouble(l15));
                    l22 = 4602903999154015437L;
                    l24 = 4603489467105573601L;
                    l15 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.lerp(Double.longBitsToDouble(l22), Double.longBitsToDouble(l24), Double.longBitsToDouble(l26)));
                    block = 2; continue;
                case 4:
                    l15 = 4607182418800017408L;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    l26 = l15;
                    block = 7; continue;
                case 6:
                    l3 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l0));
                    l22 = 4631107791820423168L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l22));
                    l22 = 4636174341401214976L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l22));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.exp(Double.longBitsToDouble(l3)));
                    l22 = 4598675619503873138L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l22));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) - Double.longBitsToDouble(l3));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l35));
                    l26 = l3;
                case 7:
                    l22 = 0L;
                    l24 = 4607182418800017408L;
                    l3 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.clampDouble(Double.longBitsToDouble(l22), Double.longBitsToDouble(l24), Double.longBitsToDouble(l26)));
                    l22 = 4636737291354636288L;
                    l24 = Double.doubleToRawLongBits(Double.longBitsToDouble(l22) / Double.longBitsToDouble(l12));
                    l24 = Double.doubleToRawLongBits(Double.longBitsToDouble(l24) * Double.longBitsToDouble(l3));
                    l24 = Double.doubleToRawLongBits(Double.longBitsToDouble(l24) + Double.longBitsToDouble(l15));
                    l24 = Double.doubleToRawLongBits(Double.longBitsToDouble(l24) - Double.longBitsToDouble(l3));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l22) / Double.longBitsToDouble(l20));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l26) * Double.longBitsToDouble(l3));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l26) + Double.longBitsToDouble(l15));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l26) - Double.longBitsToDouble(l3));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l22) / Double.longBitsToDouble(l9));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) * Double.longBitsToDouble(l3));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) + Double.longBitsToDouble(l15));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) - Double.longBitsToDouble(l3));
                    o3 = new double[i2];
                    o37 = o3;
                    ((double[]) o3)[i8] = Double.longBitsToDouble(l24);
                    ((double[]) o3)[i14] = Double.longBitsToDouble(l26);
                    ((double[]) o3)[i17] = Double.longBitsToDouble(l28);
                    l24 = 4617315517961601024L;
                    l24 = Double.doubleToRawLongBits(Double.longBitsToDouble(l24) * Double.longBitsToDouble(l0));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l24) + Double.longBitsToDouble(l15));
                    l26 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l26));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l26) * Double.longBitsToDouble(l26));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) * Double.longBitsToDouble(l26));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) * Double.longBitsToDouble(l26));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) - Double.longBitsToDouble(l28));
                    l28 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) * Double.longBitsToDouble(l0));
                    l0 = 4591870180066957722L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l15));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l15));
                    l15 = Double.doubleToRawLongBits(api.java.lang.Math.cbrt(Double.longBitsToDouble(l24)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l15));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l28) + Double.longBitsToDouble(l0));
                    l38 = l0;
                    l4 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.ColorUtils.yFromLstar(Double.longBitsToDouble(l5)));
                    l6 = Double.doubleToRawLongBits(((double[]) arg1)[i14]);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
                    l25 = l4;
                    l6 = 4609344146621155246L;
                    l15 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l4)));
                    l42 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) + Double.longBitsToDouble(l6));
                    l6 = 4596373779694328218L;
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6)));
                    l6 = 4604705439004963635L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l4));
                    l29 = l6;
                    l31 = l6;
                    l4 = Double.doubleToRawLongBits(((double[]) o3)[i8]);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l0));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l12));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l22));
                    l11 = 4601237667291888353L;
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l4), Double.longBitsToDouble(l11)));
                    l15 = Double.doubleToRawLongBits(((double[]) o3)[i14]);
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l0));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l20));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l22));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l14), Double.longBitsToDouble(l11)));
                    l15 = Double.doubleToRawLongBits(((double[]) o3)[i17]);
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l0));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l22));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11)));
                    o3 = new double[i2];
                    ((double[]) o3)[i8] = Double.longBitsToDouble(l4);
                    i4 = 1;
                    ((double[]) o3)[i4] = Double.longBitsToDouble(l13);
                    ((double[]) o3)[i17] = Double.longBitsToDouble(l9);
                    l9 = Double.doubleToRawLongBits(((double[]) o3)[i8]);
                    l11 = 4645744490609377280L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l11));
                    l15 = 4628329633800288993L;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l15));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) / Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(((double[]) o3)[i4]);
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l11));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l15));
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) / Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(((double[]) o3)[i17]);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l15));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l9));
                    o2 = new double[i2];
                    ((double[]) o2)[i8] = Double.longBitsToDouble(l13);
                    ((double[]) o2)[i4] = Double.longBitsToDouble(l18);
                    ((double[]) o2)[i17] = Double.longBitsToDouble(l11);
                    l9 = 4611686018427387904L;
                    l11 = Double.doubleToRawLongBits(((double[]) o2)[i8]);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l9));
                    l3 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l3));
                    l3 = 4587366580439587226L;
                    l8 = Double.doubleToRawLongBits(((double[]) o2)[i17]);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l3));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l8));
                    l27 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l6));
                    o2 = api.com.google.android.material.color.utilities.ViewingConditions.$allocate();
                    o24 = o2;
                    l3 = 4598175219545276416L;
                    l40 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l3)));
                    ((api.com.google.android.material.color.utilities.ViewingConditions) o24).$init(Double.longBitsToDouble(l25), Double.longBitsToDouble(l27), Double.longBitsToDouble(l29), Double.longBitsToDouble(l31), Double.longBitsToDouble(l33), Double.longBitsToDouble(l35), o37, Double.longBitsToDouble(l38), Double.longBitsToDouble(l40), Double.longBitsToDouble(l42));
                    return o2;
            }
        }
    }

    /** getAw()D */
    public static double getAw(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).aw);
        return Double.longBitsToDouble(l0);
    }

    /** getC()D */
    public static double getC(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).c);
        return Double.longBitsToDouble(l0);
    }

    /** getFl()D */
    public static double getFl(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).fl);
        return Double.longBitsToDouble(l0);
    }

    /** getFlRoot()D */
    public static double getFlRoot(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).flRoot);
        return Double.longBitsToDouble(l0);
    }

    /** getN()D */
    public static double getN(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).n);
        return Double.longBitsToDouble(l0);
    }

    /** getNbb()D */
    public static double getNbb(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).nbb);
        return Double.longBitsToDouble(l0);
    }

    /** getNc()D */
    public static double getNc(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).nc);
        return Double.longBitsToDouble(l0);
    }

    /** getNcb()D */
    public static double getNcb(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).ncb);
        return Double.longBitsToDouble(l0);
    }

    /** getRgbD()[D */
    public static Object getRgbD(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.color.utilities.ViewingConditions) self).rgbD;
        return o0;
    }

    /** getZ()D */
    public static double getZ(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ViewingConditions) self).z);
        return Double.longBitsToDouble(l0);
    }
}
