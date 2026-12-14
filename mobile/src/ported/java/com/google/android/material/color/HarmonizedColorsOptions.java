package com.google.android.material.color;

/** HarmonizedColorsOptions.java */
public class HarmonizedColorsOptions {
    private final int colorAttributeToHarmonizeWith;
    private final com.google.android.material.color.HarmonizedColorAttributes colorAttributes;
    private final int[] colorResourceIds;

    private HarmonizedColorsOptions(com.google.android.material.color.HarmonizedColorsOptions$Builder builder) {
        int[] array = com.google.android.material.color.HarmonizedColorsOptions$Builder.access$000(builder);
        this.colorResourceIds = array;
        com.google.android.material.color.HarmonizedColorAttributes harmonizedColorAttributes = com.google.android.material.color.HarmonizedColorsOptions$Builder.access$100(builder);
        this.colorAttributes = harmonizedColorAttributes;
        int value = com.google.android.material.color.HarmonizedColorsOptions$Builder.access$200(builder);
        this.colorAttributeToHarmonizeWith = value;
    }

    public HarmonizedColorsOptions(com.google.android.material.color.HarmonizedColorsOptions$Builder builder, com.google.android.material.color.HarmonizedColorsOptions$1 item) {
        this(builder);
    }

    public static com.google.android.material.color.HarmonizedColorsOptions createMaterialDefaults() {
        com.google.android.material.color.HarmonizedColorsOptions$Builder builder = new com.google.android.material.color.HarmonizedColorsOptions$Builder();
        com.google.android.material.color.HarmonizedColorAttributes harmonizedColorAttributes = com.google.android.material.color.HarmonizedColorAttributes.createMaterialDefaults();
        com.google.android.material.color.HarmonizedColorsOptions$Builder builder2 = builder.setColorAttributes(harmonizedColorAttributes);
        return builder2.build();
    }

    public int getColorAttributeToHarmonizeWith() {
        return this.colorAttributeToHarmonizeWith;
    }

    public com.google.android.material.color.HarmonizedColorAttributes getColorAttributes() {
        return this.colorAttributes;
    }

    public int[] getColorResourceIds() {
        return this.colorResourceIds;
    }

    public int getThemeOverlayResourceId(int value) {
        com.google.android.material.color.HarmonizedColorAttributes harmonizedColorAttributes = this.colorAttributes;
        if (harmonizedColorAttributes == null) {
            return value;
        }
        int value2 = harmonizedColorAttributes.getThemeOverlay();
        if (value2 == 0) {
            return value;
        }
        com.google.android.material.color.HarmonizedColorAttributes harmonizedColorAttributes2 = this.colorAttributes;
        return harmonizedColorAttributes2.getThemeOverlay();
    }
}
