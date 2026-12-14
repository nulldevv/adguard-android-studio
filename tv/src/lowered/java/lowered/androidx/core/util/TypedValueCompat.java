package lowered.androidx.core.util;

/** androidx.core.util.TypedValueCompat */
public final class TypedValueCompat {
    public static final float INCHES_PER_MM = 0x1.42850a0000000p-5f;
    public static final float INCHES_PER_PT = 0x1.c71c720000000p-7f;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deriveDimension(IFLandroid/util/DisplayMetrics;)F */
    public static float deriveDimension(int arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits(api.androidx.core.util.TypedValueCompat$Api34Impl.deriveDimension(arg1, Float.intBitsToFloat(bits1), arg3));
                    return Float.intBitsToFloat(arg1);
                case 2:
                    if (arg1 == 0) { block = 25; continue; }
                case 3:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == i0) { block = 22; continue; }
                case 4:
                    i0 = 2;
                    if (arg1 == i0) { block = 19; continue; }
                case 5:
                    i0 = 3;
                    if (arg1 == i0) { block = 16; continue; }
                case 6:
                    i0 = 4;
                    if (arg1 == i0) { block = 13; continue; }
                case 7:
                    i0 = 5;
                    if (arg1 != i0) { block = 12; continue; }
                case 8:
                    arg1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg3).xdpi);
                    iA2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    if (iA2 != 0) { block = 10; continue; }
                case 9:
                    return Float.intBitsToFloat(i1);
                case 10:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(arg1));
                    arg1 = 0x3d214285;
                case 11:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(arg1));
                    return Float.intBitsToFloat(bits1);
                case 12:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Invalid unitToConvertTo ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA0);
                    throw (Throwable) oA1;
                case 13:
                    arg1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg3).xdpi);
                    iA2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    if (iA2 != 0) { block = 15; continue; }
                case 14:
                    return Float.intBitsToFloat(i1);
                case 15:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(arg1));
                    return Float.intBitsToFloat(bits1);
                case 16:
                    arg1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg3).xdpi);
                    iA2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    if (iA2 != 0) { block = 18; continue; }
                case 17:
                    return Float.intBitsToFloat(i1);
                case 18:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(arg1));
                    arg1 = 0x3c638e39;
                    block = 11; continue;
                case 19:
                    arg1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg3).scaledDensity);
                    iA2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    if (iA2 != 0) { block = 21; continue; }
                case 20:
                    return Float.intBitsToFloat(i1);
                case 21:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(arg1));
                    return Float.intBitsToFloat(bits1);
                case 22:
                    arg1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg3).density);
                    iA2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    if (iA2 != 0) { block = 24; continue; }
                case 23:
                    return Float.intBitsToFloat(i1);
                case 24:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(arg1));
                case 25:
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** dpToPx(FLandroid/util/DisplayMetrics;)F */
    public static float dpToPx(float arg1, Object arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = 1;
        bits0 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i0, Float.intBitsToFloat(bits0), arg2));
        return Float.intBitsToFloat(bits0);
    }

    /** getUnitFromComplexDimension(I)I */
    public static int getUnitFromComplexDimension(int arg1) throws Throwable {
        arg1 = arg1 & 15;
        return arg1;
    }

    /** pxToDp(FLandroid/util/DisplayMetrics;)F */
    public static float pxToDp(float arg1, Object arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = 1;
        bits0 = Float.floatToRawIntBits(api.androidx.core.util.TypedValueCompat.deriveDimension(i0, Float.intBitsToFloat(bits0), arg2));
        return Float.intBitsToFloat(bits0);
    }

    /** pxToSp(FLandroid/util/DisplayMetrics;)F */
    public static float pxToSp(float arg1, Object arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = 2;
        bits0 = Float.floatToRawIntBits(api.androidx.core.util.TypedValueCompat.deriveDimension(i0, Float.intBitsToFloat(bits0), arg2));
        return Float.intBitsToFloat(bits0);
    }

    /** spToPx(FLandroid/util/DisplayMetrics;)F */
    public static float spToPx(float arg1, Object arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = 2;
        bits0 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i0, Float.intBitsToFloat(bits0), arg2));
        return Float.intBitsToFloat(bits0);
    }
}
