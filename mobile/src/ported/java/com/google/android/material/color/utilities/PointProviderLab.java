package com.google.android.material.color.utilities;

/** PointProviderLab.java */
public final class PointProviderLab implements com.google.android.material.color.utilities.PointProvider {
    public PointProviderLab() {}

    public double distance(double[] array, double[] array2) {
        double value = array[0];
        double value2 = array2[0];
        double value3 = (value - value2);
        double value4 = array[1];
        double value5 = array2[1];
        double value6 = (value4 - value5);
        double value7 = array[2];
        double value8 = array2[2];
        double value9 = (value7 - value8);
        double value10 = (value3 * value3);
        double value11 = (value6 * value6);
        double value12 = (value10 + value11);
        double value13 = (value9 * value9);
        return (value12 + value13);
    }

    public double[] fromInt(int value) {
        double[] array = com.google.android.material.color.utilities.ColorUtils.labFromArgb(value);
        double value2 = array[0];
        double value3 = array[1];
        double value4 = array[2];
        double[] array2 = new double[3];
        array2[0] = value2;
        array2[1] = value3;
        array2[2] = value4;
        return array2;
    }

    public int toInt(double[] array) {
        double value = array[0];
        double value2 = array[1];
        double value3 = array[2];
        return com.google.android.material.color.utilities.ColorUtils.argbFromLab(value, value2, value3);
    }
}
