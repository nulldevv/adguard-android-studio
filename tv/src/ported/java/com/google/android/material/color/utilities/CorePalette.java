package com.google.android.material.color.utilities;

/** CorePalette.java */
public final class CorePalette {
    public com.google.android.material.color.utilities.TonalPalette a1;
    public com.google.android.material.color.utilities.TonalPalette a2;
    public com.google.android.material.color.utilities.TonalPalette a3;
    public com.google.android.material.color.utilities.TonalPalette error;
    public com.google.android.material.color.utilities.TonalPalette n1;
    public com.google.android.material.color.utilities.TonalPalette n2;

    private CorePalette(int value, boolean flag) {
        com.google.android.material.color.utilities.Hct hct = com.google.android.material.color.utilities.Hct.fromInt(value);
        double value2 = hct.getHue();
        double value3 = hct.getChroma();
        if (!flag) {
            double value4 = Math.max(48.0d, value3);
            com.google.android.material.color.utilities.TonalPalette tonalPalette = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value2, value4);
            this.a1 = tonalPalette;
            com.google.android.material.color.utilities.TonalPalette tonalPalette2 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value2, 16.0d);
            this.a2 = tonalPalette2;
            double value5 = (60.0d + value2);
            com.google.android.material.color.utilities.TonalPalette tonalPalette3 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value5, 24.0d);
            this.a3 = tonalPalette3;
            com.google.android.material.color.utilities.TonalPalette tonalPalette4 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value2, 4.0d);
            this.n1 = tonalPalette4;
            com.google.android.material.color.utilities.TonalPalette tonalPalette5 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value2, 8.0d);
            this.n2 = tonalPalette5;
            com.google.android.material.color.utilities.TonalPalette tonalPalette6 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(25.0d, 84.0d);
            this.error = tonalPalette6;
            return;
        }
        com.google.android.material.color.utilities.TonalPalette tonalPalette7 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value2, value3);
        this.a1 = tonalPalette7;
        double value6 = (value3 / 3.0d);
        com.google.android.material.color.utilities.TonalPalette tonalPalette8 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value2, value6);
        this.a2 = tonalPalette8;
        double value7 = (60.0d + value2);
        double value8 = (value3 / 2.0d);
        com.google.android.material.color.utilities.TonalPalette tonalPalette9 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value7, value8);
        this.a3 = tonalPalette9;
        double value9 = (value3 / 12.0d);
        double value10 = Math.min(value9, 4.0d);
        com.google.android.material.color.utilities.TonalPalette tonalPalette10 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value2, value10);
        this.n1 = tonalPalette10;
        double value11 = (value3 / 6.0d);
        double value12 = Math.min(value11, 8.0d);
        com.google.android.material.color.utilities.TonalPalette tonalPalette11 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value2, value12);
        this.n2 = tonalPalette11;
        com.google.android.material.color.utilities.TonalPalette tonalPalette12 = com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(25.0d, 84.0d);
        this.error = tonalPalette12;
    }

    public static com.google.android.material.color.utilities.CorePalette contentOf(int value) {
        return new com.google.android.material.color.utilities.CorePalette(value, true);
    }

    public static com.google.android.material.color.utilities.CorePalette of(int value) {
        return new com.google.android.material.color.utilities.CorePalette(value, false);
    }
}
