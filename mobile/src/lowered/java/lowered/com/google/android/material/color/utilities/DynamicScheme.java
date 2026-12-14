package lowered.com.google.android.material.color.utilities;

/** com.google.android.material.color.utilities.DynamicScheme */
public final class DynamicScheme {
    public double contrastLevel;
    /** Lcom/google/android/material/color/utilities/TonalPalette; */
    public Object errorPalette;
    public boolean isDark;
    /** Lcom/google/android/material/color/utilities/TonalPalette; */
    public Object neutralPalette;
    /** Lcom/google/android/material/color/utilities/TonalPalette; */
    public Object neutralVariantPalette;
    /** Lcom/google/android/material/color/utilities/TonalPalette; */
    public Object primaryPalette;
    /** Lcom/google/android/material/color/utilities/TonalPalette; */
    public Object secondaryPalette;
    public int sourceColorArgb;
    /** Lcom/google/android/material/color/utilities/Hct; */
    public Object sourceColorHct;
    /** Lcom/google/android/material/color/utilities/TonalPalette; */
    public Object tertiaryPalette;
    /** Lcom/google/android/material/color/utilities/Variant; */
    public Object variant;

    /** <init>(Lcom/google/android/material/color/utilities/Hct;Lcom/google/android/material/color/utilities/Variant;ZDLcom/google/android/material/color/utilities/TonalPalette;Lcom/google/android/material/color/utilities/TonalPalette;Lcom/google/android/material/color/utilities/TonalPalette;Lcom/google/android/material/color/utilities/TonalPalette;Lcom/google/android/material/color/utilities/TonalPalette;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, double arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        long bits4 = Double.doubleToRawLongBits(arg4);
        int i0 = 0;
        long lA1 = 0L, lA3 = 0L;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.com.google.android.material.color.utilities.Hct) arg1).toInt();
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).sourceColorArgb = i0;
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).sourceColorHct = arg1;
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).variant = arg2;
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).isDark = arg3;
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).contrastLevel = Double.longBitsToDouble(bits4);
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).primaryPalette = arg5;
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).secondaryPalette = arg6;
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).tertiaryPalette = arg7;
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).neutralPalette = arg8;
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).neutralVariantPalette = arg9;
        lA1 = 4627730092099895296L;
        lA3 = 4635611391447793664L;
        arg1 = api.com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(Double.longBitsToDouble(lA1), Double.longBitsToDouble(lA3));
        ((api.com.google.android.material.color.utilities.DynamicScheme) self).errorPalette = arg1;
        return;
    }

    /** getRotatedHue(Lcom/google/android/material/color/utilities/Hct;[D[D)D */
    public static double getRotatedHue(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        long l0 = 0L, l4 = 0L, l6 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.com.google.android.material.color.utilities.Hct) arg1).getHue());
                    iA0 = java.lang.reflect.Array.getLength(arg3);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (iA0 != i2) { block = 2; continue; }
                case 1:
                    lA0 = Double.doubleToRawLongBits(((double[]) arg3)[i3]);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(lA0));
                    lA0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(Double.longBitsToDouble(l0)));
                    return Double.longBitsToDouble(lA0);
                case 2:
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                case 3:
                    i2 = iA0 + -2;
                    if (i3 > i2) { block = 8; continue; }
                case 4:
                    l4 = Double.doubleToRawLongBits(((double[]) arg2)[i3]);
                    i2 = i3 + 1;
                    l6 = Double.doubleToRawLongBits(((double[]) arg2)[i2]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l4), Double.longBitsToDouble(l0));
                    if (i4 >= 0) { block = 7; continue; }
                case 5:
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l6));
                    if (i4 >= 0) { block = 7; continue; }
                case 6:
                    lA0 = Double.doubleToRawLongBits(((double[]) arg3)[i3]);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(lA0));
                    lA0 = Double.doubleToRawLongBits(api.com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(Double.longBitsToDouble(l0)));
                    return Double.longBitsToDouble(lA0);
                case 7:
                    i3 = i2;
                    block = 3; continue;
                case 8:
                    return Double.longBitsToDouble(l0);
            }
        }
    }
}
