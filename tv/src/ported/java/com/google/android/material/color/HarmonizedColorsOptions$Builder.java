package com.google.android.material.color;

/** HarmonizedColorsOptions.java */
public class HarmonizedColorsOptions$Builder {
    private int colorAttributeToHarmonizeWith;
    private com.google.android.material.color.HarmonizedColorAttributes colorAttributes;
    private int[] colorResourceIds;

    public HarmonizedColorsOptions$Builder() {
        int[] array = new int[0];
        this.colorResourceIds = array;
        int value = com.google.android.material.R.attr.colorPrimary;
        this.colorAttributeToHarmonizeWith = value;
    }

    public static int[] access$000(com.google.android.material.color.HarmonizedColorsOptions$Builder builder) {
        return builder.colorResourceIds;
    }

    public static com.google.android.material.color.HarmonizedColorAttributes access$100(com.google.android.material.color.HarmonizedColorsOptions$Builder builder) {
        return builder.colorAttributes;
    }

    public static int access$200(com.google.android.material.color.HarmonizedColorsOptions$Builder builder) {
        return builder.colorAttributeToHarmonizeWith;
    }

    public com.google.android.material.color.HarmonizedColorsOptions build() {
        return new com.google.android.material.color.HarmonizedColorsOptions(this, (com.google.android.material.color.HarmonizedColorsOptions$1) null);
    }

    public com.google.android.material.color.HarmonizedColorsOptions$Builder setColorAttributeToHarmonizeWith(int value) {
        this.colorAttributeToHarmonizeWith = value;
        return this;
    }

    public com.google.android.material.color.HarmonizedColorsOptions$Builder setColorAttributes(com.google.android.material.color.HarmonizedColorAttributes harmonizedColorAttributes) {
        this.colorAttributes = harmonizedColorAttributes;
        return this;
    }

    public com.google.android.material.color.HarmonizedColorsOptions$Builder setColorResourceIds(int[] array) {
        this.colorResourceIds = array;
        return this;
    }
}
