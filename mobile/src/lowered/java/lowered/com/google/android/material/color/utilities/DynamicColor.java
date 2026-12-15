package lowered.com.google.android.material.color.utilities;

/** DynamicColor.java (com.google.android.material.color.utilities.DynamicColor) */
public final class DynamicColor {
    /** Ljava/util/function/Function; */
    public Object background;
    /** Ljava/util/function/Function; */
    public Object chroma;
    /** Ljava/util/HashMap; */
    public Object hctCache;
    /** Ljava/util/function/Function; */
    public Object hue;
    /** Ljava/util/function/Function; */
    public Object opacity;
    /** Ljava/util/function/Function; */
    public Object tone;
    /** Ljava/util/function/Function; */
    public Object toneDeltaConstraint;
    /** Ljava/util/function/Function; */
    public Object toneMaxContrast;
    /** Ljava/util/function/Function; */
    public Object toneMinContrast;

    /** <init>(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.google.android.material.color.utilities.DynamicColor) self).hctCache = o0;
        ((api.com.google.android.material.color.utilities.DynamicColor) self).hue = arg1;
        ((api.com.google.android.material.color.utilities.DynamicColor) self).chroma = arg2;
        ((api.com.google.android.material.color.utilities.DynamicColor) self).tone = arg3;
        ((api.com.google.android.material.color.utilities.DynamicColor) self).opacity = arg4;
        ((api.com.google.android.material.color.utilities.DynamicColor) self).background = arg5;
        ((api.com.google.android.material.color.utilities.DynamicColor) self).toneMinContrast = arg6;
        ((api.com.google.android.material.color.utilities.DynamicColor) self).toneMaxContrast = arg7;
        ((api.com.google.android.material.color.utilities.DynamicColor) self).toneDeltaConstraint = arg8;
        return;
    }

    /** a(ILcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/TonalPalette; */
    public static Object a(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromArgb$2(arg1, arg2);
        return oA0;
    }

    /** b(ILcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/TonalPalette; */
    public static Object b(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromArgb$3(arg1, arg2);
        return oA0;
    }

    /** c(Lcom/google/android/material/color/utilities/DynamicColor;Lcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$getTone$11(arg1, arg2);
        return arg1;
    }

    /** calculateDynamicTone(Lcom/google/android/material/color/utilities/DynamicScheme;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BiFunction;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;)D */
    public static double calculateDynamicTone(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o12 = null, o13 = null;
        int i0 = 0, i3 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l5 = 0L, l7 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o4 = arg1;
                    o0 = arg5;
                    o1 = arg7;
                    o2 = arg2;
                    o3 = arg8;
                    o2 = ((api.java.util.function.Function) o2).apply(o4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Double.class);
                    l5 = Double.doubleToRawLongBits(((api.java.lang.Double) o2).doubleValue());
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.util.function.Function) o0).apply(o4);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.utilities.DynamicColor.class);
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return Double.longBitsToDouble(l5);
                case 5:
                    o2 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).tone;
                    o2 = ((api.java.util.function.Function) o2).apply(o4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Double.class);
                    l7 = Double.doubleToRawLongBits(((api.java.lang.Double) o2).doubleValue());
                    l7 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.ratioOfTones(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7)));
                    o9 = arg3;
                    o2 = ((api.java.util.function.Function) o9).apply(o0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Double.class);
                    l10 = Double.doubleToRawLongBits(((api.java.lang.Double) o2).doubleValue());
                    o12 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l7));
                    o13 = arg4;
                    o2 = ((api.java.util.function.BiFunction) o13).apply(o12, o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Double.class);
                    l12 = Double.doubleToRawLongBits(((api.java.lang.Double) o2).doubleValue());
                    l20 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.ratioOfTones(Double.longBitsToDouble(l10), Double.longBitsToDouble(l12)));
                    l14 = 4607182418800017408L;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l7));
                    o2 = ((api.java.util.function.Function) o1).apply(o2);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l7));
                    o1 = ((api.java.util.function.Function) o1).apply(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    l14 = l1;
                case 10:
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    l16 = 4626604192193052672L;
                    block = 15; continue;
                case 12:
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l7));
                    o1 = ((api.java.util.function.Function) o3).apply(o1);
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 11; continue;
                case 14:
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l7));
                    o1 = ((api.java.util.function.Function) o3).apply(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) o1).doubleValue());
                    l16 = l1;
                case 15:
                    l18 = l20;
                    l1 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.clampDouble(Double.longBitsToDouble(l14), Double.longBitsToDouble(l16), Double.longBitsToDouble(l18)));
                    i3 = bridge.Runtime.cmpl(Double.longBitsToDouble(l1), Double.longBitsToDouble(l20));
                    if (i3 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    l12 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.contrastingTone(Double.longBitsToDouble(l10), Double.longBitsToDouble(l1)));
                case 18:
                    o0 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).background;
                    if (o0 == null) { block = 22; continue; }
                case 19:
                    o0 = ((api.java.util.function.Function) o0).apply(o4);
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    l0 = l12;
                    block = 23; continue;
                case 22:
                    l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.enableLightForeground(Double.longBitsToDouble(l12)));
                case 23:
                    l2 = l5;
                    o4 = arg1;
                    o5 = arg6;
                    o6 = arg3;
                    l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.ensureToneDelta(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), o4, o5, o6));
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** contrastingTone(DD)D */
    public static double contrastingTone(double arg1, double arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object oA0 = null;
        int iA0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.lighterUnsafe(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits1)));
                    l2 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.darkerUnsafe(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits1)));
                    l4 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.ratioOfTones(Double.longBitsToDouble(l0), Double.longBitsToDouble(bits0)));
                    l6 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.ratioOfTones(Double.longBitsToDouble(l2), Double.longBitsToDouble(bits0)));
                    iA0 = api.com.google.android.material.color.utilities.DynamicColor.tonePrefersLightForeground(Double.longBitsToDouble(bits0));
                    if (iA0 == 0) { block = 12; continue; }
                case 1:
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l6));
                    bits0 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(bits0)));
                    l8 = 4591870180066957722L;
                    iA0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(l8));
                    if (iA0 >= 0) { block = 5; continue; }
                case 2:
                    iA0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l4), Double.longBitsToDouble(bits1));
                    if (iA0 >= 0) { block = 5; continue; }
                case 3:
                    iA0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l6), Double.longBitsToDouble(bits1));
                    if (iA0 >= 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    oA0 = null;
                case 6:
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(bits1));
                    if (iA1 >= 0) { block = 11; continue; }
                case 7:
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (iA1 >= 0) { block = 11; continue; }
                case 8:
                    if (iA0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    return Double.longBitsToDouble(l2);
                case 11:
                    return Double.longBitsToDouble(l0);
                case 12:
                    iA0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(bits1));
                    if (iA0 >= 0) { block = 14; continue; }
                case 13:
                    iA0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4));
                    if (iA0 < 0) { block = 15; continue; }
                case 14:
                    l0 = l2;
                case 15:
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** d(Lcom/google/android/material/color/utilities/DynamicScheme;Lcom/google/android/material/color/utilities/DynamicColor;)Ljava/lang/Double; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$getTone$9(arg1, arg2);
        return arg1;
    }

    /** e(Lcom/google/android/material/color/utilities/Hct;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromArgb$1(arg1, arg2);
        return arg1;
    }

    /** enableLightForeground(D)D */
    public static double enableLightForeground(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.color.utilities.DynamicColor.tonePrefersLightForeground(Double.longBitsToDouble(bits0));
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.com.google.android.material.color.utilities.DynamicColor.toneAllowsLightForeground(Double.longBitsToDouble(bits0));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    bits0 = 4632092954238910464L;
                case 3:
                    return Double.longBitsToDouble(bits0);
            }
        }
    }

    /** ensureToneDelta(DDLcom/google/android/material/color/utilities/DynamicScheme;Ljava/util/function/Function;Ljava/util/function/Function;)D */
    public static double ensureToneDelta(double arg1, double arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o2 = null, o6 = null;
        int i2 = 0, i6 = 0, i7 = 0, iA2 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    iA5 = 0;
                    arg4 = null;
                    block = 3; continue;
                case 2:
                    arg4 = ((api.java.util.function.Function) arg4).apply(arg3);
                    arg4 = bridge.Runtime.cast(arg4, api.com.google.android.material.color.utilities.ToneDeltaConstraint.class);
                case 3:
                    if (arg4 != null) { block = 5; continue; }
                case 4:
                    return Double.longBitsToDouble(bits0);
                case 5:
                    l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.ToneDeltaConstraint) arg4).delta);
                    o2 = ((api.com.google.android.material.color.utilities.ToneDeltaConstraint) arg4).keepAway;
                    arg5 = ((api.java.util.function.Function) arg5).apply(o2);
                    arg5 = bridge.Runtime.cast(arg5, api.java.lang.Double.class);
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) arg5).doubleValue());
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(l2));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l4)));
                    iA6 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l0));
                    if (iA6 < 0) { block = 7; continue; }
                case 6:
                    return Double.longBitsToDouble(bits0);
                case 7:
                    arg5 = api.com.google.android.material.color.utilities.DynamicColor$1.$SwitchMap$com$google$android$material$color$utilities$TonePolarity;
                    o6 = ((api.com.google.android.material.color.utilities.ToneDeltaConstraint) arg4).keepAwayPolarity;
                    i6 = ((api.java.lang.Enum) o6).ordinal();
                    iA6 = ((int[]) arg5)[i6];
                    i6 = 1;
                    if (iA6 == i6) { block = 22; continue; }
                case 8:
                    i7 = 2;
                    if (iA6 == i7) { block = 21; continue; }
                case 9:
                    i2 = 3;
                    if (iA6 == i2) { block = 11; continue; }
                case 10:
                    return Double.longBitsToDouble(bits0);
                case 11:
                    arg4 = ((api.com.google.android.material.color.utilities.ToneDeltaConstraint) arg4).keepAway;
                    arg4 = ((api.com.google.android.material.color.utilities.DynamicColor) arg4).tone;
                    arg3 = ((api.java.util.function.Function) arg4).apply(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Double.class);
                    lA4 = Double.doubleToRawLongBits(((api.java.lang.Double) arg3).doubleValue());
                    iA2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(lA4));
                    if (iA2 <= 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i6 = 0;
                    o6 = null;
                case 14:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l4)));
                    if (i6 == 0) { block = 17; continue; }
                case 15:
                    lA4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(bits1));
                    l0 = 4636737291354636288L;
                    iA4 = bridge.Runtime.cmpg(Double.longBitsToDouble(lA4), Double.longBitsToDouble(l0));
                    if (iA4 > 0) { block = 19; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    iA4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits0), Double.longBitsToDouble(bits1));
                    if (iA4 >= 0) { block = 19; continue; }
                case 18:
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) + Double.longBitsToDouble(bits1));
                    block = 20; continue;
                case 19:
                    bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) - Double.longBitsToDouble(bits1));
                case 20:
                    return Double.longBitsToDouble(bits0);
                case 21:
                    bits0 = 4636737291354636288L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
                    l0 = 0L;
                    l2 = bits0;
                    bits0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.clampDouble(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), Double.longBitsToDouble(l4)));
                    return Double.longBitsToDouble(bits0);
                case 22:
                    bits0 = 4636737291354636288L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l0));
                    l0 = 0L;
                    l2 = bits0;
                    bits0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.clampDouble(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2), Double.longBitsToDouble(l4)));
                    return Double.longBitsToDouble(bits0);
            }
        }
    }

    /** f(Lcom/google/android/material/color/utilities/TonalPalette;Lcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/TonalPalette; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromArgb$0(arg1, arg2);
        return arg1;
    }

    /** fromArgb(I)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object fromArgb(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        o0 = api.com.google.android.material.color.utilities.Hct.fromInt(arg1);
        oA0 = api.com.google.android.material.color.utilities.TonalPalette.fromInt(arg1);
        o1 = api.com.google.android.material.color.utilities.d.$allocate();
        ((api.com.google.android.material.color.utilities.d) o1).$init(oA0);
        oA0 = api.com.google.android.material.color.utilities.e.$allocate();
        ((api.com.google.android.material.color.utilities.e) oA0).$init(o0);
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.fromPalette(o1, oA0);
        return oA0;
    }

    /** fromArgb(ILjava/util/function/Function;)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object fromArgb$2(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.com.google.android.material.color.utilities.k.$allocate();
        ((api.com.google.android.material.color.utilities.k) o0).$init(arg1);
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.fromPalette(o0, arg2);
        return oA0;
    }

    /** fromArgb(ILjava/util/function/Function;Ljava/util/function/Function;)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object fromArgb$3(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.com.google.android.material.color.utilities.a.$allocate();
        ((api.com.google.android.material.color.utilities.a) o0).$init(arg1);
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.fromPalette(o0, arg2, arg3);
        return oA0;
    }

    /** fromArgb(ILjava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object fromArgb$4(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.com.google.android.material.color.utilities.q.$allocate();
        ((api.com.google.android.material.color.utilities.q) o0).$init(arg1);
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.fromPalette(o0, arg2, arg3, arg4);
        return oA0;
    }

    /** fromPalette(Ljava/util/function/Function;Ljava/util/function/Function;)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object fromPalette(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.fromPalette(arg1, arg2, o0, o0);
        return arg1;
    }

    /** fromPalette(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object fromPalette$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.fromPalette(arg1, arg2, arg3, o0);
        return arg1;
    }

    /** fromPalette(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object fromPalette$3(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i4 = 0;
        o9 = api.com.google.android.material.color.utilities.DynamicColor.$allocate();
        o1 = api.com.google.android.material.color.utilities.r.$allocate();
        ((api.com.google.android.material.color.utilities.r) o1).$init(arg1);
        o2 = api.com.google.android.material.color.utilities.s.$allocate();
        ((api.com.google.android.material.color.utilities.s) o2).$init(arg1);
        o6 = api.com.google.android.material.color.utilities.b.$allocate();
        ((api.com.google.android.material.color.utilities.b) o6).$init(arg2, arg3, arg4);
        o7 = api.com.google.android.material.color.utilities.c.$allocate();
        ((api.com.google.android.material.color.utilities.c) o7).$init(arg2, arg3, arg4);
        i4 = 0;
        o4 = null;
        o0 = o9;
        o3 = arg2;
        o5 = arg3;
        o8 = arg4;
        ((api.com.google.android.material.color.utilities.DynamicColor) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
        return o9;
    }

    /** g(DLjava/lang/Double;)Ljava/lang/Double; */
    public static Object g(double arg1, Object arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.lambda$getTone$13(Double.longBitsToDouble(bits0), arg2);
        return oA0;
    }

    /** h(Lcom/google/android/material/color/utilities/DynamicScheme;Lcom/google/android/material/color/utilities/DynamicColor;)Ljava/lang/Double; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$toneMaxContrastDefault$17(arg1, arg2);
        return arg1;
    }

    /** i(Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;Ljava/util/function/Function;Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$toneMinContrastDefault$15(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** j(Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromPalette$6(arg1, arg2);
        return arg1;
    }

    /** k(Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object k(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$toneMaxContrastDefault$18(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** l(ILcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/TonalPalette; */
    public static Object l(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromArgb$4(arg1, arg2);
        return oA0;
    }

    /** lambda$fromArgb$0(Lcom/google/android/material/color/utilities/TonalPalette;Lcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/TonalPalette; */
    public static Object lambda$fromArgb$0(Object arg1, Object arg2) throws Throwable {
        return arg1;
    }

    /** lambda$fromArgb$1(Lcom/google/android/material/color/utilities/Hct;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object lambda$fromArgb$1(Object arg1, Object arg2) throws Throwable {
        long lA0 = 0L;
        lA0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) arg1).getTone());
        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
        return arg1;
    }

    /** lambda$fromArgb$2(ILcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/TonalPalette; */
    public static Object lambda$fromArgb$2(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.TonalPalette.fromInt(arg1);
        return oA0;
    }

    /** lambda$fromArgb$3(ILcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/TonalPalette; */
    public static Object lambda$fromArgb$3(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.TonalPalette.fromInt(arg1);
        return oA0;
    }

    /** lambda$fromArgb$4(ILcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/TonalPalette; */
    public static Object lambda$fromArgb$4(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.TonalPalette.fromInt(arg1);
        return oA0;
    }

    /** lambda$fromPalette$5(Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object lambda$fromPalette$5(Object arg1, Object arg2) throws Throwable {
        long lA0 = 0L;
        arg1 = ((api.java.util.function.Function) arg1).apply(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.TonalPalette.class);
        lA0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.TonalPalette) arg1).getHue());
        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
        return arg1;
    }

    /** lambda$fromPalette$6(Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object lambda$fromPalette$6(Object arg1, Object arg2) throws Throwable {
        long lA0 = 0L;
        arg1 = ((api.java.util.function.Function) arg1).apply(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.TonalPalette.class);
        lA0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.TonalPalette) arg1).getChroma());
        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
        return arg1;
    }

    /** lambda$fromPalette$7(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object lambda$fromPalette$7(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        long lA0 = 0L;
        lA0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.toneMinContrastDefault(arg1, arg2, arg4, arg3));
        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
        return arg1;
    }

    /** lambda$fromPalette$8(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object lambda$fromPalette$8(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        long lA0 = 0L;
        lA0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.toneMaxContrastDefault(arg1, arg2, arg4, arg3));
        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
        return arg1;
    }

    /** lambda$getTone$10(DLjava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object lambda$getTone$10(double arg1, Object arg2, Object arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        oA0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits0));
        return oA0;
    }

    /** lambda$getTone$11(Lcom/google/android/material/color/utilities/DynamicColor;Lcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/DynamicColor; */
    public static Object lambda$getTone$11(Object arg1, Object arg2) throws Throwable {
        return arg1;
    }

    /** lambda$getTone$12(DLjava/lang/Double;)Ljava/lang/Double; */
    public static Object lambda$getTone$12(double arg1, Object arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        oA0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits0));
        return oA0;
    }

    /** lambda$getTone$13(DLjava/lang/Double;)Ljava/lang/Double; */
    public static Object lambda$getTone$13(double arg1, Object arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        oA0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits0));
        return oA0;
    }

    /** lambda$getTone$9(Lcom/google/android/material/color/utilities/DynamicScheme;Lcom/google/android/material/color/utilities/DynamicColor;)Ljava/lang/Double; */
    public static Object lambda$getTone$9(Object arg1, Object arg2) throws Throwable {
        long lA0 = 0L;
        lA0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.DynamicColor) arg2).getTone(arg1));
        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
        return arg1;
    }

    /** lambda$toneMaxContrastDefault$17(Lcom/google/android/material/color/utilities/DynamicScheme;Lcom/google/android/material/color/utilities/DynamicColor;)Ljava/lang/Double; */
    public static Object lambda$toneMaxContrastDefault$17(Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.google.android.material.color.utilities.DynamicColor) arg2).toneMaxContrast;
        arg1 = ((api.java.util.function.Function) arg2).apply(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
        return arg1;
    }

    /** lambda$toneMaxContrastDefault$18(Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object lambda$toneMaxContrastDefault$18(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o2 = null;
        long l0 = 0L, lA0 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4619567317775286272L;
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o2 = ((api.java.util.function.Function) arg1).apply(arg2);
                    if (o2 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.function.Function) arg1).apply(arg2);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.color.utilities.DynamicColor.class);
                    o2 = ((api.com.google.android.material.color.utilities.DynamicColor) o2).background;
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.java.util.function.Function) arg1).apply(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.DynamicColor.class);
                    arg1 = ((api.com.google.android.material.color.utilities.DynamicColor) arg1).background;
                    arg1 = ((api.java.util.function.Function) arg1).apply(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    lA0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg4).doubleValue());
                    lA0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.contrastingTone(Double.longBitsToDouble(lA0), Double.longBitsToDouble(l0)));
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
                    return arg1;
                case 5:
                    lA0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg4).doubleValue());
                    lA2 = Double.doubleToRawLongBits(((api.java.lang.Double) arg3).doubleValue());
                    lA2 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l0), Double.longBitsToDouble(lA2)));
                    lA0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.contrastingTone(Double.longBitsToDouble(lA0), Double.longBitsToDouble(lA2)));
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA0));
                    return arg1;
            }
        }
    }

    /** lambda$toneMinContrastDefault$14(Lcom/google/android/material/color/utilities/DynamicScheme;Lcom/google/android/material/color/utilities/DynamicColor;)Ljava/lang/Double; */
    public static Object lambda$toneMinContrastDefault$14(Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.google.android.material.color.utilities.DynamicColor) arg2).toneMinContrast;
        arg1 = ((api.java.util.function.Function) arg2).apply(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
        return arg1;
    }

    /** lambda$toneMinContrastDefault$15(Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;Ljava/util/function/Function;Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object lambda$toneMinContrastDefault$15(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, lA0 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.function.Function) arg1).apply(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) arg4).doubleValue());
                    l4 = 4619567317775286272L;
                    iA0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    lA0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg5).doubleValue());
                    lA2 = 4616752568008179712L;
                    l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.contrastingTone(Double.longBitsToDouble(lA0), Double.longBitsToDouble(lA2)));
                    block = 9; continue;
                case 2:
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) arg4).doubleValue());
                    l4 = 4613937818241073152L;
                    iA0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                    if (iA0 < 0) { block = 4; continue; }
                case 3:
                    lA0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg5).doubleValue());
                    l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.contrastingTone(Double.longBitsToDouble(lA0), Double.longBitsToDouble(l4)));
                    block = 9; continue;
                case 4:
                    if (arg3 == null) { block = 9; continue; }
                case 5:
                    arg1 = ((api.java.util.function.Function) arg3).apply(arg2);
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    arg1 = ((api.java.util.function.Function) arg3).apply(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.DynamicColor.class);
                    arg1 = ((api.com.google.android.material.color.utilities.DynamicColor) arg1).background;
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    arg1 = ((api.java.util.function.Function) arg3).apply(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.DynamicColor.class);
                    arg1 = ((api.com.google.android.material.color.utilities.DynamicColor) arg1).background;
                    arg1 = ((api.java.util.function.Function) arg1).apply(arg2);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    lA0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg5).doubleValue());
                    lA2 = Double.doubleToRawLongBits(((api.java.lang.Double) arg4).doubleValue());
                    l0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.contrastingTone(Double.longBitsToDouble(lA0), Double.longBitsToDouble(lA2)));
                case 9:
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return arg1;
            }
        }
    }

    /** lambda$toneMinContrastDefault$16(Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object lambda$toneMinContrastDefault$16(Object arg1) throws Throwable {
        return arg1;
    }

    /** m(Lcom/google/android/material/color/utilities/DynamicScheme;Lcom/google/android/material/color/utilities/DynamicColor;)Ljava/lang/Double; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$toneMinContrastDefault$14(arg1, arg2);
        return arg1;
    }

    /** n(DLjava/lang/Double;)Ljava/lang/Double; */
    public static Object n(double arg1, Object arg2) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.lambda$getTone$12(Double.longBitsToDouble(bits0), arg2);
        return oA0;
    }

    /** o(Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromPalette$5(arg1, arg2);
        return arg1;
    }

    /** p(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromPalette$8(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** q(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;)Ljava/lang/Double; */
    public static Object q(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$fromPalette$7(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** r(Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = api.com.google.android.material.color.utilities.DynamicColor.lambda$toneMinContrastDefault$16(arg1);
        return arg1;
    }

    /** s(DLjava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double; */
    public static Object s(double arg1, Object arg2, Object arg3) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.DynamicColor.lambda$getTone$10(Double.longBitsToDouble(bits0), arg2, arg3);
        return oA0;
    }

    /** toneAllowsLightForeground(D)Z */
    public static int toneAllowsLightForeground(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        int iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits0 = api.java.lang.Math.round(Double.longBitsToDouble(bits0));
                    l0 = 49L;
                    iA0 = Long.compare(bits0, l0);
                    if (iA0 > 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    oA0 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** toneMaxContrastDefault(Ljava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;Ljava/util/function/Function;)D */
    public static double toneMaxContrastDefault(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i6 = 0, i7 = 0;
        long lA0 = 0L;
        o2 = api.com.google.android.material.color.utilities.f.$allocate();
        ((api.com.google.android.material.color.utilities.f) o2).$init(arg3);
        o3 = api.com.google.android.material.color.utilities.g.$allocate();
        ((api.com.google.android.material.color.utilities.g) o3).$init(arg2, arg3);
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = arg3;
        o1 = arg1;
        o4 = arg2;
        o5 = arg4;
        lA0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.calculateDynamicTone(o0, o1, o2, o3, o4, o5, o6, o7));
        return Double.longBitsToDouble(lA0);
    }

    /** toneMinContrastDefault(Ljava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/DynamicScheme;Ljava/util/function/Function;)D */
    public static double toneMinContrastDefault(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i6 = 0;
        long lA0 = 0L;
        o2 = api.com.google.android.material.color.utilities.h.$allocate();
        ((api.com.google.android.material.color.utilities.h) o2).$init(arg3);
        o3 = api.com.google.android.material.color.utilities.i.$allocate();
        ((api.com.google.android.material.color.utilities.i) o3).$init(arg1, arg3, arg2);
        o7 = api.com.google.android.material.color.utilities.j.$allocate();
        ((api.com.google.android.material.color.utilities.j) o7).$init();
        i6 = 0;
        o6 = null;
        o0 = arg3;
        o1 = arg1;
        o4 = arg2;
        o5 = arg4;
        lA0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.calculateDynamicTone(o0, o1, o2, o3, o4, o5, o6, o7));
        return Double.longBitsToDouble(lA0);
    }

    /** tonePrefersLightForeground(D)Z */
    public static int tonePrefersLightForeground(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object oA0 = null;
        int iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits0 = api.java.lang.Math.round(Double.longBitsToDouble(bits0));
                    l0 = 60L;
                    iA0 = Long.compare(bits0, l0);
                    if (iA0 > 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    oA0 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getArgb(Lcom/google/android/material/color/utilities/DynamicScheme;)I */
    public static int getArgb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.utilities.DynamicColor) self).getHct(arg1);
                    i0 = ((api.com.google.android.material.color.utilities.Hct) o0).toInt();
                    o1 = ((api.com.google.android.material.color.utilities.DynamicColor) self).opacity;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.java.util.function.Function) o1).apply(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    l3 = 4643176031446892544L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
                    l1 = api.java.lang.Math.round(Double.longBitsToDouble(l1));
                    iA1 = (int) l1;
                    i1 = 0;
                    o1 = null;
                    i2 = 255;
                    iA1 = api.com.google.android.material.color.utilities.MathUtils.clampInt(i1, i2, iA1);
                    i1 = 0xffffff;
                    i0 = i0 & i1;
                    iA1 = iA1 << 24;
                    iA1 = iA1 | i0;
                    return iA1;
            }
        }
    }

    /** getHct(Lcom/google/android/material/color/utilities/DynamicScheme;)Lcom/google/android/material/color/utilities/Hct; */
    public static Object getHct(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.utilities.DynamicColor) self).hctCache;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.utilities.Hct.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.google.android.material.color.utilities.DynamicColor) self).hue;
                    o0 = ((api.java.util.function.Function) o0).apply(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                    o0 = ((api.com.google.android.material.color.utilities.DynamicColor) self).chroma;
                    o0 = ((api.java.util.function.Function) o0).apply(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Double.class);
                    l3 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                    l5 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.DynamicColor) self).getTone(arg1));
                    o0 = api.com.google.android.material.color.utilities.Hct.from(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    o1 = ((api.com.google.android.material.color.utilities.DynamicColor) self).hctCache;
                    i1 = ((api.java.util.HashMap) o1).size();
                    i2 = 4;
                    if (i1 <= i2) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.color.utilities.DynamicColor) self).hctCache;
                    ((api.java.util.HashMap) o1).clear();
                case 4:
                    o1 = ((api.com.google.android.material.color.utilities.DynamicColor) self).hctCache;
                    ((api.java.util.HashMap) o1).put(arg1, o0);
                    return o0;
            }
        }
    }

    /** getTone(Lcom/google/android/material/color/utilities/DynamicScheme;)D */
    public static double getTone(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).tone;
                    o2 = ((api.java.util.function.Function) o2).apply(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Double.class);
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) o2).doubleValue());
                    l4 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.DynamicScheme) o1).contrastLevel);
                    l6 = 0L;
                    i8 = bridge.Runtime.cmpg(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    i9 = 0;
                    o9 = null;
                    i10 = 1;
                    if (i8 >= 0) { block = 2; continue; }
                case 1:
                    i8 = i10;
                    block = 3; continue;
                case 2:
                    i8 = i9;
                case 3:
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i4 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).tone;
                    o2 = ((api.java.util.function.Function) o2).apply(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Double.class);
                    l2 = Double.doubleToRawLongBits(((api.java.lang.Double) o2).doubleValue());
                    if (i8 == 0) { block = 7; continue; }
                case 5:
                    o4 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).toneMinContrast;
                case 6:
                    o4 = ((api.java.util.function.Function) o4).apply(o1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Double.class);
                    block = 8; continue;
                case 7:
                    o4 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).toneMaxContrast;
                    block = 6; continue;
                case 8:
                    l4 = Double.doubleToRawLongBits(((api.java.lang.Double) o4).doubleValue());
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l2));
                    l6 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.DynamicScheme) o1).contrastLevel);
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l6)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l6));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l4));
                case 9:
                    o4 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).background;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    i4 = 0;
                    o4 = null;
                    block = 12; continue;
                case 11:
                    o4 = ((api.java.util.function.Function) o4).apply(o1);
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.color.utilities.DynamicColor.class);
                case 12:
                    l11 = 4607182418800017408L;
                    if (o4 == null) { block = 23; continue; }
                case 13:
                    o7 = ((api.com.google.android.material.color.utilities.DynamicColor) o4).background;
                    if (o7 == null) { block = 16; continue; }
                case 14:
                    o7 = ((api.java.util.function.Function) o7).apply(o1);
                    if (o7 == null) { block = 16; continue; }
                case 15:
                    i9 = i10;
                case 16:
                    o7 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).tone;
                    o7 = ((api.java.util.function.Function) o7).apply(o1);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Double.class);
                    l13 = Double.doubleToRawLongBits(((api.java.lang.Double) o7).doubleValue());
                    o7 = ((api.com.google.android.material.color.utilities.DynamicColor) o4).tone;
                    o7 = ((api.java.util.function.Function) o7).apply(o1);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Double.class);
                    l5 = Double.doubleToRawLongBits(((api.java.lang.Double) o7).doubleValue());
                    l5 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.ratioOfTones(Double.longBitsToDouble(l13), Double.longBitsToDouble(l5)));
                    if (i8 == 0) { block = 19; continue; }
                case 17:
                    o7 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).toneMinContrast;
                    o7 = ((api.java.util.function.Function) o7).apply(o1);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Double.class);
                    l7 = Double.doubleToRawLongBits(((api.java.lang.Double) o7).doubleValue());
                    o10 = ((api.com.google.android.material.color.utilities.DynamicColor) o4).toneMinContrast;
                    o10 = ((api.java.util.function.Function) o10).apply(o1);
                    o10 = bridge.Runtime.cast(o10, api.java.lang.Double.class);
                    l13 = Double.doubleToRawLongBits(((api.java.lang.Double) o10).doubleValue());
                    l7 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.ratioOfTones(Double.longBitsToDouble(l7), Double.longBitsToDouble(l13)));
                    if (i9 == 0) { block = 24; continue; }
                case 18:
                    l11 = l7;
                    block = 24; continue;
                case 19:
                    o7 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).toneMaxContrast;
                    o7 = ((api.java.util.function.Function) o7).apply(o1);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Double.class);
                    l7 = Double.doubleToRawLongBits(((api.java.lang.Double) o7).doubleValue());
                    o10 = ((api.com.google.android.material.color.utilities.DynamicColor) o4).toneMaxContrast;
                    o10 = ((api.java.util.function.Function) o10).apply(o1);
                    o10 = bridge.Runtime.cast(o10, api.java.lang.Double.class);
                    l13 = Double.doubleToRawLongBits(((api.java.lang.Double) o10).doubleValue());
                    l7 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.Contrast.ratioOfTones(Double.longBitsToDouble(l7), Double.longBitsToDouble(l13)));
                    if (i9 == 0) { block = 21; continue; }
                case 20:
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.min(Double.longBitsToDouble(l7), Double.longBitsToDouble(l5)));
                case 21:
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l7), Double.longBitsToDouble(l5)));
                    block = 24; continue;
                case 23:
                    l5 = 4626604192193052672L;
                case 24:
                    o7 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).tone;
                    o8 = api.com.google.android.material.color.utilities.l.$allocate();
                    ((api.com.google.android.material.color.utilities.l) o8).$init(o1);
                    o9 = api.com.google.android.material.color.utilities.m.$allocate();
                    ((api.com.google.android.material.color.utilities.m) o9).$init(Double.longBitsToDouble(l2));
                    o10 = api.com.google.android.material.color.utilities.n.$allocate();
                    ((api.com.google.android.material.color.utilities.n) o10).$init(o4);
                    o13 = ((api.com.google.android.material.color.utilities.DynamicColor) o0).toneDeltaConstraint;
                    o14 = api.com.google.android.material.color.utilities.o.$allocate();
                    ((api.com.google.android.material.color.utilities.o) o14).$init(Double.longBitsToDouble(l11));
                    o11 = api.com.google.android.material.color.utilities.p.$allocate();
                    ((api.com.google.android.material.color.utilities.p) o11).$init(Double.longBitsToDouble(l5));
                    o1 = arg1;
                    o2 = o7;
                    o3 = o8;
                    o4 = o9;
                    o5 = o10;
                    o6 = o13;
                    o7 = o14;
                    o8 = o11;
                    l1 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.DynamicColor.calculateDynamicTone(o1, o2, o3, o4, o5, o6, o7, o8));
                    return Double.longBitsToDouble(l1);
            }
        }
    }
}
