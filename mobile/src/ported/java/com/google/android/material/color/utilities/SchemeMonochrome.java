package com.google.android.material.color.utilities;

/** SchemeMonochrome.java */
public class SchemeMonochrome extends com.google.android.material.color.utilities.DynamicScheme {
    public SchemeMonochrome(com.google.android.material.color.utilities.Hct hct, boolean flag, double value) {
        super(hct, com.google.android.material.color.utilities.Variant.MONOCHROME, flag, value, com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d), com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d));
    }
}
