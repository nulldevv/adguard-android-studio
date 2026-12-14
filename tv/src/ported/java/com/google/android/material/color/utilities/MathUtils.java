package com.google.android.material.color.utilities;

/** MathUtils.java */
public class MathUtils {
    private MathUtils() {}

    public static double clampDouble(double value, double value2, double value3) {
        int value4 = (value3 == value ? 0 : value3 < value ? -1 : 1);
        if (value4 >= 0) {
            int value5 = (value3 == value2 ? 0 : value3 > value2 ? 1 : -1);
            if (value5 <= 0) {
                return value3;
            }
            return value2;
        }
        return value;
    }

    public static int clampInt(int value, int value2, int value3) {
        if (value3 >= value) {
            if (value3 <= value2) {
                return value3;
            }
            return value2;
        }
        return value;
    }

    public static double differenceDegrees(double value, double value2) {
        double value3 = (value - value2);
        double value4 = Math.abs(value3);
        double value5 = (value4 - 180.0d);
        double value6 = Math.abs(value5);
        return (180.0d - value6);
    }

    public static double lerp(double value, double value2, double value3) {
        double value4 = (1.0d - value3);
        double value5 = (value4 * value);
        double value6 = (value3 * value2);
        return (value5 + value6);
    }

    public static double[] matrixMultiply(double[] array, double[][] array2) {
        double value = array[0];
        double[] array3 = array2[0];
        double value2 = array3[0];
        double value3 = (value2 * value);
        double value4 = array[1];
        double value5 = array3[1];
        double value6 = (value5 * value4);
        double value7 = (value3 + value6);
        double value8 = array[2];
        double value9 = array3[2];
        double value10 = (value9 * value8);
        double value11 = (value7 + value10);
        double[] array4 = array2[1];
        double value12 = array4[0];
        double value13 = (value12 * value);
        double value14 = array4[1];
        double value15 = (value14 * value4);
        double value16 = (value13 + value15);
        double value17 = array4[2];
        double value18 = (value17 * value8);
        double value19 = (value16 + value18);
        double[] array5 = array2[2];
        double value20 = array5[0];
        double value21 = (value * value20);
        double value22 = array5[1];
        double value23 = (value4 * value22);
        double value24 = (value21 + value23);
        double value25 = array5[2];
        double value26 = (value8 * value25);
        double value27 = (value24 + value26);
        double[] array6 = new double[3];
        array6[0] = value11;
        array6[1] = value19;
        array6[2] = value27;
        return array6;
    }

    public static double rotationDirection(double value, double value2) {
        double value3 = (value2 - value);
        double value4 = com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(value3);
        int value5 = (value4 == 180.0d ? 0 : value4 < 180.0d ? -1 : 1);
        if (value5 > 0) {
            return -1.0d;
        }
        return 1.0d;
    }

    public static double sanitizeDegreesDouble(double value) {
        double value2 = (value % 360.0d);
        int value3 = (value2 == 0.0d ? 0 : value2 < 0.0d ? -1 : 1);
        if (value3 >= 0) {
            return value2;
        }
        return (value2 + 360.0d);
    }

    public static int sanitizeDegreesInt(int value) {
        int value2 = (value % 360);
        if (value2 >= 0) {
            return value2;
        }
        return (value2 + 360);
    }

    public static int signum(double value) {
        int value2 = (value == 0.0d ? 0 : value < 0.0d ? -1 : 1);
        if (value2 >= 0) {
            int value3 = (value == 0.0d ? 0 : value > 0.0d ? 1 : -1);
            if (value3 != 0) {
                return 1;
            }
            return 0;
        }
        return -1;
    }
}
