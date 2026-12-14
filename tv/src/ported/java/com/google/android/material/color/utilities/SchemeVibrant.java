package com.google.android.material.color.utilities;

/** SchemeVibrant.java */
public class SchemeVibrant extends com.google.android.material.color.utilities.DynamicScheme {
    private static final double[] HUES;
    private static final double[] SECONDARY_ROTATIONS;
    private static final double[] TERTIARY_ROTATIONS;

    static {
        double[] array = new double[9];
        array[0] = 0.0d;
        array[1] = 41.0d;
        array[2] = 61.0d;
        array[3] = 101.0d;
        array[4] = 131.0d;
        array[5] = 181.0d;
        array[6] = 251.0d;
        array[7] = 301.0d;
        array[8] = 360.0d;
        HUES = array;
        double[] array2 = new double[9];
        array2[0] = 18.0d;
        array2[1] = 15.0d;
        array2[2] = 10.0d;
        array2[3] = 12.0d;
        array2[4] = 15.0d;
        array2[5] = 18.0d;
        array2[6] = 15.0d;
        array2[7] = 12.0d;
        array2[8] = 12.0d;
        SECONDARY_ROTATIONS = array2;
        double[] array3 = new double[9];
        array3[0] = 35.0d;
        array3[1] = 30.0d;
        array3[2] = 20.0d;
        array3[3] = 25.0d;
        array3[4] = 30.0d;
        array3[5] = 35.0d;
        array3[6] = 30.0d;
        array3[7] = 25.0d;
        array3[8] = 25.0d;
        TERTIARY_ROTATIONS = array3;
    }

    public SchemeVibrant(com.google.android.material.color.utilities.Hct hct, boolean flag, double value) {
        super(hct, com.google.android.material.color.utilities.Variant.VIBRANT, flag, value, com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 200.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(com.google.android.material.color.utilities.DynamicScheme.getRotatedHue(hct, com.google.android.material.color.utilities.SchemeVibrant.HUES, com.google.android.material.color.utilities.SchemeVibrant.SECONDARY_ROTATIONS), 24.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(com.google.android.material.color.utilities.DynamicScheme.getRotatedHue(hct, com.google.android.material.color.utilities.SchemeVibrant.HUES, com.google.android.material.color.utilities.SchemeVibrant.TERTIARY_ROTATIONS), 32.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 8.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 12.0d));
    }
}
