package com.google.android.material.sidesheet;

/** SheetUtils.java */
final class SheetUtils {
    private SheetUtils() {}

    public static boolean isSwipeMostlyHorizontal(float value, float value2) {
        float value3 = Math.abs(value);
        float value4 = Math.abs(value2);
        int value5 = (value3 == value4 ? 0 : value3 > value4 ? 1 : -1);
        if (value5 <= 0) {
            return false;
        }
        return true;
    }
}
