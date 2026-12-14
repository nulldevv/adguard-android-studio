package com.google.android.material.color.utilities;

/** SchemeExpressive.java */
public class SchemeExpressive extends com.google.android.material.color.utilities.DynamicScheme {
    private static final double[] HUES;
    private static final double[] SECONDARY_ROTATIONS;
    private static final double[] TERTIARY_ROTATIONS;

    static {
        double[] array = new double[9];
        array[0] = 0.0d;
        array[1] = 21.0d;
        array[2] = 51.0d;
        array[3] = 121.0d;
        array[4] = 151.0d;
        array[5] = 191.0d;
        array[6] = 271.0d;
        array[7] = 321.0d;
        array[8] = 360.0d;
        HUES = array;
        double[] array2 = new double[9];
        array2[0] = 45.0d;
        array2[1] = 95.0d;
        array2[2] = 45.0d;
        array2[3] = 20.0d;
        array2[4] = 45.0d;
        array2[5] = 90.0d;
        array2[6] = 45.0d;
        array2[7] = 45.0d;
        array2[8] = 45.0d;
        SECONDARY_ROTATIONS = array2;
        double[] array3 = new double[9];
        array3[0] = 120.0d;
        array3[1] = 120.0d;
        array3[2] = 20.0d;
        array3[3] = 45.0d;
        array3[4] = 20.0d;
        array3[5] = 15.0d;
        array3[6] = 20.0d;
        array3[7] = 120.0d;
        array3[8] = 120.0d;
        TERTIARY_ROTATIONS = array3;
    }

    public SchemeExpressive(com.google.android.material.color.utilities.Hct hct, boolean flag, double value) {
        super(hct, com.google.android.material.color.utilities.Variant.EXPRESSIVE, flag, value, com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble((hct.getHue() + 120.0d)), 40.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(com.google.android.material.color.utilities.DynamicScheme.getRotatedHue(hct, com.google.android.material.color.utilities.SchemeExpressive.HUES, com.google.android.material.color.utilities.SchemeExpressive.SECONDARY_ROTATIONS), 24.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(com.google.android.material.color.utilities.DynamicScheme.getRotatedHue(hct, com.google.android.material.color.utilities.SchemeExpressive.HUES, com.google.android.material.color.utilities.SchemeExpressive.TERTIARY_ROTATIONS), 32.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 8.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 12.0d));
    }
}
