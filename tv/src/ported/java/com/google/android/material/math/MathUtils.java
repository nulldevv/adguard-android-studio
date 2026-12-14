package com.google.android.material.math;

/** MathUtils.java */
public final class MathUtils {
    public static final float DEFAULT_EPSILON = 1.0E-4f;

    private MathUtils() {}

    public static float dist(float value, float value2, float value3, float value4) {
        float value5 = (value3 - value);
        float value6 = (value4 - value2);
        double value7 = (double) value5;
        double value8 = (double) value6;
        double value9 = Math.hypot(value7, value8);
        return (float) value9;
    }

    public static float distanceToFurthestCorner(float value, float value2, float value3, float value4, float value5, float value6) {
        float value7 = com.google.android.material.math.MathUtils.dist(value, value2, value3, value4);
        float value8 = com.google.android.material.math.MathUtils.dist(value, value2, value5, value4);
        float value9 = com.google.android.material.math.MathUtils.dist(value, value2, value5, value6);
        float value10 = com.google.android.material.math.MathUtils.dist(value, value2, value3, value6);
        return com.google.android.material.math.MathUtils.max(value7, value8, value9, value10);
    }

    public static float floorMod(float value, int value2) {
        float value3 = (float) value2;
        float value4 = (value / value3);
        int value5 = (int) value4;
        float value6 = Math.signum(value);
        float value7 = (value6 * value3);
        int value8 = (value7 == 0.0f ? 0 : value7 < 0.0f ? -1 : 1);
        if (value8 >= 0) {
            int value9 = (value5 * value2);
            float value10 = (float) value9;
            return (value - value10);
        }
        int value11 = (value5 * value2);
        float value12 = (float) value11;
        int value13 = (value12 == value ? 0 : value12 > value ? 1 : -1);
        if (value13 == 0) {
            int value14 = (value5 * value2);
            float value15 = (float) value14;
            return (value - value15);
        }
        int value16 = (value5 + -1);
        int value17 = (value16 * value2);
        float value18 = (float) value17;
        return (value - value18);
    }

    public static int floorMod(int value, int value2) {
        int value3 = (value / value2);
        int value4 = (value ^ value2);
        if (value4 >= 0) {
            int value5 = (value3 * value2);
            return (value - value5);
        }
        int value6 = (value3 * value2);
        if (value6 == value) {
            int value7 = (value3 * value2);
            return (value - value7);
        }
        int value8 = (value3 + -1);
        int value9 = (value8 * value2);
        return (value - value9);
    }

    public static boolean geq(float value, float value2, float value3) {
        float value4 = (value + value3);
        int value5 = (value4 == value2 ? 0 : value4 > value2 ? 1 : -1);
        if (value5 < 0) {
            return false;
        }
        return true;
    }

    public static float lerp(float value, float value2, float value3) {
        float value4 = (1.0f - value3);
        float value5 = (value4 * value);
        float value6 = (value3 * value2);
        return (value5 + value6);
    }

    private static float max(float value, float value2, float value3, float value4) {
        int value5 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value5 <= 0) {
            int value6 = (value2 == value3 ? 0 : value2 > value3 ? 1 : -1);
            if (value6 <= 0) {
                int value7 = (value3 == value4 ? 0 : value3 > value4 ? 1 : -1);
                if (value7 <= 0) {
                    return value4;
                }
                return value3;
            }
            int value8 = (value2 == value4 ? 0 : value2 > value4 ? 1 : -1);
            if (value8 <= 0) {
                int value9 = (value3 == value4 ? 0 : value3 > value4 ? 1 : -1);
                if (value9 <= 0) {
                    return value4;
                }
                return value3;
            }
            return value2;
        }
        int value10 = (value == value3 ? 0 : value > value3 ? 1 : -1);
        if (value10 <= 0) {
            int value11 = (value2 == value3 ? 0 : value2 > value3 ? 1 : -1);
            if (value11 <= 0) {
                int value12 = (value3 == value4 ? 0 : value3 > value4 ? 1 : -1);
                if (value12 <= 0) {
                    return value4;
                }
                return value3;
            }
            int value13 = (value2 == value4 ? 0 : value2 > value4 ? 1 : -1);
            if (value13 <= 0) {
                int value14 = (value3 == value4 ? 0 : value3 > value4 ? 1 : -1);
                if (value14 <= 0) {
                    return value4;
                }
                return value3;
            }
            return value2;
        }
        int value15 = (value == value4 ? 0 : value > value4 ? 1 : -1);
        if (value15 <= 0) {
            int value16 = (value2 == value3 ? 0 : value2 > value3 ? 1 : -1);
            if (value16 <= 0) {
                int value17 = (value3 == value4 ? 0 : value3 > value4 ? 1 : -1);
                if (value17 <= 0) {
                    return value4;
                }
                return value3;
            }
            int value18 = (value2 == value4 ? 0 : value2 > value4 ? 1 : -1);
            if (value18 <= 0) {
                int value19 = (value3 == value4 ? 0 : value3 > value4 ? 1 : -1);
                if (value19 <= 0) {
                    return value4;
                }
                return value3;
            }
            return value2;
        }
        return value;
    }
}
