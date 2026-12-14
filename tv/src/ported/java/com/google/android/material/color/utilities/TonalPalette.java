package com.google.android.material.color.utilities;

/** TonalPalette.java */
public final class TonalPalette {
    java.util.Map cache;
    double chroma;
    double hue;

    private TonalPalette(double value, double value2) {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.cache = hashMap;
        this.hue = value;
        this.chroma = value2;
    }

    public static final com.google.android.material.color.utilities.TonalPalette fromHct(com.google.android.material.color.utilities.Hct hct) {
        double value = hct.getHue();
        double value2 = hct.getChroma();
        return com.google.android.material.color.utilities.TonalPalette.fromHueAndChroma(value, value2);
    }

    public static final com.google.android.material.color.utilities.TonalPalette fromHueAndChroma(double value, double value2) {
        return new com.google.android.material.color.utilities.TonalPalette(value, value2);
    }

    public static final com.google.android.material.color.utilities.TonalPalette fromInt(int value) {
        com.google.android.material.color.utilities.Hct hct = com.google.android.material.color.utilities.Hct.fromInt(value);
        return com.google.android.material.color.utilities.TonalPalette.fromHct(hct);
    }

    public double getChroma() {
        return this.chroma;
    }

    public com.google.android.material.color.utilities.Hct getHct(double value) {
        double value2 = this.hue;
        double value3 = this.chroma;
        return com.google.android.material.color.utilities.Hct.from(value2, value3, value);
    }

    public double getHue() {
        return this.hue;
    }

    public int tone(int value) {
        java.util.Map map = this.cache;
        Integer integer = Integer.valueOf(value);
        Object object = map.get((Object) integer);
        Integer integer2 = (Integer) object;
        if (integer2 != null) {
            return integer2.intValue();
        }
        double value2 = this.hue;
        double value3 = this.chroma;
        double value4 = (double) value;
        com.google.android.material.color.utilities.Hct hct = com.google.android.material.color.utilities.Hct.from(value2, value3, value4);
        int value5 = hct.toInt();
        Integer integer3 = Integer.valueOf(value5);
        java.util.Map map2 = this.cache;
        Integer integer4 = Integer.valueOf(value);
        map2.put((Object) integer4, (Object) integer3);
        return integer3.intValue();
    }
}
