package com.google.android.material.color.utilities;

/** PointProvider.java */
public interface PointProvider {
    double distance(double[] array, double[] array2);

    double[] fromInt(int value);

    int toInt(double[] array);
}
