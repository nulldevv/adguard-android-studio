package com.google.android.material.internal;

/** ManufacturerUtils.java */
public class ManufacturerUtils {
    private static final String LGE = "lge";
    private static final String MEIZU = "meizu";
    private static final String SAMSUNG = "samsung";

    private ManufacturerUtils() {}

    public static boolean isDateInputKeyboardMissingSeparatorCharacters() {
        boolean flag = com.google.android.material.internal.ManufacturerUtils.isLGEDevice();
        if (flag) {
            return true;
        }
        boolean flag2 = com.google.android.material.internal.ManufacturerUtils.isSamsungDevice();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public static boolean isLGEDevice() {
        String text = android.os.Build.MANUFACTURER;
        java.util.Locale locale = java.util.Locale.ENGLISH;
        String text2 = text.toLowerCase(locale);
        return text2.equals((Object) "lge");
    }

    public static boolean isMeizuDevice() {
        String text = android.os.Build.MANUFACTURER;
        java.util.Locale locale = java.util.Locale.ENGLISH;
        String text2 = text.toLowerCase(locale);
        return text2.equals((Object) "meizu");
    }

    public static boolean isSamsungDevice() {
        String text = android.os.Build.MANUFACTURER;
        java.util.Locale locale = java.util.Locale.ENGLISH;
        String text2 = text.toLowerCase(locale);
        return text2.equals((Object) "samsung");
    }
}
