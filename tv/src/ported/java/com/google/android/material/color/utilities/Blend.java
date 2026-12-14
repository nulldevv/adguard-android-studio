package com.google.android.material.color.utilities;

/** Blend.java */
public class Blend {
    private Blend() {}

    public static int cam16Ucs(int value, int value2, double value3) {
        com.google.android.material.color.utilities.Cam16 cam16 = com.google.android.material.color.utilities.Cam16.fromInt(value);
        com.google.android.material.color.utilities.Cam16 cam162 = com.google.android.material.color.utilities.Cam16.fromInt(value2);
        double value4 = cam16.getJstar();
        double value5 = cam16.getAstar();
        double value6 = cam16.getBstar();
        double value7 = cam162.getJstar();
        double value8 = cam162.getAstar();
        double value9 = cam162.getBstar();
        double value10 = (value7 - value4);
        double value11 = (value10 * value3);
        double value12 = (value4 + value11);
        double value13 = (value8 - value5);
        double value14 = (value13 * value3);
        double value15 = (value5 + value14);
        double value16 = (value9 - value6);
        double value17 = (value16 * value3);
        double value18 = (value6 + value17);
        com.google.android.material.color.utilities.Cam16 cam163 = com.google.android.material.color.utilities.Cam16.fromUcs(value12, value15, value18);
        return cam163.toInt();
    }

    public static int harmonize(int value, int value2) {
        com.google.android.material.color.utilities.Hct hct = com.google.android.material.color.utilities.Hct.fromInt(value);
        com.google.android.material.color.utilities.Hct hct2 = com.google.android.material.color.utilities.Hct.fromInt(value2);
        double value3 = hct.getHue();
        double value4 = hct2.getHue();
        double value5 = com.google.android.material.color.utilities.MathUtils.differenceDegrees(value3, value4);
        double value6 = (value5 * 0.5d);
        double value7 = Math.min(value6, 15.0d);
        double value8 = hct.getHue();
        double value9 = hct.getHue();
        double value10 = hct2.getHue();
        double value11 = com.google.android.material.color.utilities.MathUtils.rotationDirection(value9, value10);
        double value12 = (value7 * value11);
        double value13 = (value8 + value12);
        double value14 = com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(value13);
        double value15 = hct.getChroma();
        double value16 = hct.getTone();
        com.google.android.material.color.utilities.Hct hct3 = com.google.android.material.color.utilities.Hct.from(value14, value15, value16);
        return hct3.toInt();
    }

    public static int hctHue(int value, int value2, double value3) {
        int value4 = com.google.android.material.color.utilities.Blend.cam16Ucs(value, value2, value3);
        com.google.android.material.color.utilities.Cam16 cam16 = com.google.android.material.color.utilities.Cam16.fromInt(value4);
        com.google.android.material.color.utilities.Cam16 cam162 = com.google.android.material.color.utilities.Cam16.fromInt(value);
        double value5 = cam16.getHue();
        double value6 = cam162.getChroma();
        double value7 = com.google.android.material.color.utilities.ColorUtils.lstarFromArgb(value);
        com.google.android.material.color.utilities.Hct hct = com.google.android.material.color.utilities.Hct.from(value5, value6, value7);
        return hct.toInt();
    }
}
