package com.google.android.material.color;

/** HarmonizedColorAttributes.java */
public final class HarmonizedColorAttributes {
    private static final int[] HARMONIZED_MATERIAL_ATTRIBUTES;
    private final int[] attributes;
    private final int themeOverlay;

    static {
        int value = com.google.android.material.R.attr.colorError;
        int value2 = com.google.android.material.R.attr.colorOnError;
        int value3 = com.google.android.material.R.attr.colorErrorContainer;
        int value4 = com.google.android.material.R.attr.colorOnErrorContainer;
        int[] array = new int[] {value, value2, value3, value4};
        HARMONIZED_MATERIAL_ATTRIBUTES = array;
    }

    private HarmonizedColorAttributes(int[] array, int value) {
        if (value == 0) {
            this.attributes = array;
            this.themeOverlay = value;
            return;
        }
        int length = array.length;
        if (length == 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Theme overlay should be used with the accompanying int[] attributes.");
            throw illegalArgumentException;
        }
        this.attributes = array;
        this.themeOverlay = value;
    }

    public static com.google.android.material.color.HarmonizedColorAttributes create(int[] array) {
        return new com.google.android.material.color.HarmonizedColorAttributes(array, 0);
    }

    public static com.google.android.material.color.HarmonizedColorAttributes create(int[] array, int value) {
        return new com.google.android.material.color.HarmonizedColorAttributes(array, value);
    }

    public static com.google.android.material.color.HarmonizedColorAttributes createMaterialDefaults() {
        int[] array = com.google.android.material.color.HarmonizedColorAttributes.HARMONIZED_MATERIAL_ATTRIBUTES;
        int value = com.google.android.material.R.style.ThemeOverlay_Material3_HarmonizedColors;
        return com.google.android.material.color.HarmonizedColorAttributes.create(array, value);
    }

    public int[] getAttributes() {
        return this.attributes;
    }

    public int getThemeOverlay() {
        return this.themeOverlay;
    }
}
