package com.google.android.material.color.utilities;

/** Contrast.java */
public final class Contrast {
    private static final double CONTRAST_RATIO_EPSILON = 0.04;
    private static final double LUMINANCE_GAMUT_MAP_TOLERANCE = 0.4;
    public static final double RATIO_30 = 3.0;
    public static final double RATIO_45 = 4.5;
    public static final double RATIO_70 = 7.0;
    public static final double RATIO_MAX = 21.0;
    public static final double RATIO_MIN = 1.0;

    private Contrast() {}

    public static double darker(double value, double value2) {
        int value3 = (value == 0.0d ? 0 : value < 0.0d ? -1 : 1);
        if (value3 < 0) {
            return -1.0d;
        }
        int value4 = (value == 100.0d ? 0 : value > 100.0d ? 1 : -1);
        if (value4 <= 0) {
            double value5 = com.google.android.material.color.utilities.ColorUtils.yFromLstar(value);
            double value6 = (value5 + 5.0d);
            double value7 = (value6 / value2);
            double value8 = (value7 - 5.0d);
            int value9 = (value8 == 0.0d ? 0 : value8 < 0.0d ? -1 : 1);
            if (value9 < 0) {
                return -1.0d;
            }
            int value10 = (value8 == 100.0d ? 0 : value8 > 100.0d ? 1 : -1);
            if (value10 <= 0) {
                double value11 = com.google.android.material.color.utilities.Contrast.ratioOfYs(value5, value8);
                double value12 = (value11 - value2);
                double value13 = Math.abs(value12);
                int value14 = (value11 == value2 ? 0 : value11 < value2 ? -1 : 1);
                if (value14 >= 0) {
                    double value15 = com.google.android.material.color.utilities.ColorUtils.lstarFromY(value8);
                    double value16 = (value15 - 0.4d);
                    int value17 = (value16 == 0.0d ? 0 : value16 < 0.0d ? -1 : 1);
                    if (value17 < 0) {
                        return -1.0d;
                    }
                    int value18 = (value16 == 100.0d ? 0 : value16 > 100.0d ? 1 : -1);
                    if (value18 <= 0) {
                        return value16;
                    }
                    return -1.0d;
                }
                int value19 = (value13 == 0.04d ? 0 : value13 > 0.04d ? 1 : -1);
                if (value19 <= 0) {
                    double value20 = com.google.android.material.color.utilities.ColorUtils.lstarFromY(value8);
                    double value21 = (value20 - 0.4d);
                    int value22 = (value21 == 0.0d ? 0 : value21 < 0.0d ? -1 : 1);
                    if (value22 < 0) {
                        return -1.0d;
                    }
                    int value23 = (value21 == 100.0d ? 0 : value21 > 100.0d ? 1 : -1);
                    if (value23 <= 0) {
                        return value21;
                    }
                    return -1.0d;
                }
                return -1.0d;
            }
            return -1.0d;
        }
        return -1.0d;
    }

    public static double darkerUnsafe(double value, double value2) {
        double value3 = com.google.android.material.color.utilities.Contrast.darker(value, value2);
        return Math.max(0.0d, value3);
    }

    public static double lighter(double value, double value2) {
        int value3 = (value == 0.0d ? 0 : value < 0.0d ? -1 : 1);
        if (value3 < 0) {
            return -1.0d;
        }
        int value4 = (value == 100.0d ? 0 : value > 100.0d ? 1 : -1);
        if (value4 <= 0) {
            double value5 = com.google.android.material.color.utilities.ColorUtils.yFromLstar(value);
            double value6 = (value5 + 5.0d);
            double value7 = (value6 * value2);
            double value8 = (value7 - 5.0d);
            int value9 = (value8 == 0.0d ? 0 : value8 < 0.0d ? -1 : 1);
            if (value9 < 0) {
                return -1.0d;
            }
            int value10 = (value8 == 100.0d ? 0 : value8 > 100.0d ? 1 : -1);
            if (value10 <= 0) {
                double value11 = com.google.android.material.color.utilities.Contrast.ratioOfYs(value8, value5);
                double value12 = (value11 - value2);
                double value13 = Math.abs(value12);
                int value14 = (value11 == value2 ? 0 : value11 < value2 ? -1 : 1);
                if (value14 >= 0) {
                    double value15 = com.google.android.material.color.utilities.ColorUtils.lstarFromY(value8);
                    double value16 = (value15 + 0.4d);
                    int value17 = (value16 == 0.0d ? 0 : value16 < 0.0d ? -1 : 1);
                    if (value17 < 0) {
                        return -1.0d;
                    }
                    int value18 = (value16 == 100.0d ? 0 : value16 > 100.0d ? 1 : -1);
                    if (value18 <= 0) {
                        return value16;
                    }
                    return -1.0d;
                }
                int value19 = (value13 == 0.04d ? 0 : value13 > 0.04d ? 1 : -1);
                if (value19 <= 0) {
                    double value20 = com.google.android.material.color.utilities.ColorUtils.lstarFromY(value8);
                    double value21 = (value20 + 0.4d);
                    int value22 = (value21 == 0.0d ? 0 : value21 < 0.0d ? -1 : 1);
                    if (value22 < 0) {
                        return -1.0d;
                    }
                    int value23 = (value21 == 100.0d ? 0 : value21 > 100.0d ? 1 : -1);
                    if (value23 <= 0) {
                        return value21;
                    }
                    return -1.0d;
                }
                return -1.0d;
            }
            return -1.0d;
        }
        return -1.0d;
    }

    public static double lighterUnsafe(double value, double value2) {
        double value3 = com.google.android.material.color.utilities.Contrast.lighter(value, value2);
        int value4 = (value3 == 0.0d ? 0 : value3 < 0.0d ? -1 : 1);
        if (value4 >= 0) {
            return value3;
        }
        return 100.0d;
    }

    public static double ratioOfTones(double value, double value2) {
        double value3 = com.google.android.material.color.utilities.ColorUtils.yFromLstar(value);
        double value4 = com.google.android.material.color.utilities.ColorUtils.yFromLstar(value2);
        return com.google.android.material.color.utilities.Contrast.ratioOfYs(value3, value4);
    }

    public static double ratioOfYs(double value, double value2) {
        double value3 = Math.max(value, value2);
        int value4 = (value3 == value2 ? 0 : value3 > value2 ? 1 : -1);
        if (value4 != 0) {
            double value5 = (value3 + 5.0d);
            double value6 = (value2 + 5.0d);
            return (value5 / value6);
        }
        double value7 = (value3 + 5.0d);
        double value8 = (value + 5.0d);
        return (value7 / value8);
    }
}
