package com.google.android.material.color;

/** DynamicColorsOptions.java */
public class DynamicColorsOptions {
    private static final com.google.android.material.color.DynamicColors$Precondition ALWAYS_ALLOW;
    private static final com.google.android.material.color.DynamicColors$OnAppliedCallback NO_OP_CALLBACK;
    private Integer contentBasedSeedColor;
    private final com.google.android.material.color.DynamicColors$OnAppliedCallback onAppliedCallback;
    private final com.google.android.material.color.DynamicColors$Precondition precondition;
    private final int themeOverlay;

    static {
        com.google.android.material.color.DynamicColorsOptions$1 item = new com.google.android.material.color.DynamicColorsOptions$1();
        ALWAYS_ALLOW = item;
        com.google.android.material.color.DynamicColorsOptions$2 item2 = new com.google.android.material.color.DynamicColorsOptions$2();
        NO_OP_CALLBACK = item2;
    }

    private DynamicColorsOptions(com.google.android.material.color.DynamicColorsOptions$Builder builder) {
        int value = com.google.android.material.color.DynamicColorsOptions$Builder.access$000(builder);
        this.themeOverlay = value;
        com.google.android.material.color.DynamicColors$Precondition precondition = com.google.android.material.color.DynamicColorsOptions$Builder.access$100(builder);
        this.precondition = precondition;
        com.google.android.material.color.DynamicColors$OnAppliedCallback onAppliedCallback = com.google.android.material.color.DynamicColorsOptions$Builder.access$200(builder);
        this.onAppliedCallback = onAppliedCallback;
        android.graphics.Bitmap bitmap = com.google.android.material.color.DynamicColorsOptions$Builder.access$300(builder);
        if (bitmap == null) {
            return;
        }
        android.graphics.Bitmap bitmap2 = com.google.android.material.color.DynamicColorsOptions$Builder.access$300(builder);
        int value2 = com.google.android.material.color.DynamicColorsOptions.extractSeedColorFromImage(bitmap2);
        Integer integer = Integer.valueOf(value2);
        this.contentBasedSeedColor = integer;
    }

    public DynamicColorsOptions(com.google.android.material.color.DynamicColorsOptions$Builder builder, com.google.android.material.color.DynamicColorsOptions$1 item) {
        this(builder);
    }

    public static com.google.android.material.color.DynamicColors$Precondition access$400() {
        return com.google.android.material.color.DynamicColorsOptions.ALWAYS_ALLOW;
    }

    public static com.google.android.material.color.DynamicColors$OnAppliedCallback access$500() {
        return com.google.android.material.color.DynamicColorsOptions.NO_OP_CALLBACK;
    }

    private static int extractSeedColorFromImage(android.graphics.Bitmap bitmap) {
        int value = bitmap.getWidth();
        int value2 = bitmap.getHeight();
        int value3 = (value * value2);
        int[] array = new int[value3];
        bitmap.getPixels(array, 0, value, 0, 0, value, value2);
        java.util.Map map = com.google.android.material.color.utilities.QuantizerCelebi.quantize(array, 128);
        java.util.List list = com.google.android.material.color.utilities.Score.score(map);
        Object object = list.get(0);
        Integer integer = (Integer) object;
        return integer.intValue();
    }

    public Integer getContentBasedSeedColor() {
        return this.contentBasedSeedColor;
    }

    public com.google.android.material.color.DynamicColors$OnAppliedCallback getOnAppliedCallback() {
        return this.onAppliedCallback;
    }

    public com.google.android.material.color.DynamicColors$Precondition getPrecondition() {
        return this.precondition;
    }

    public int getThemeOverlay() {
        return this.themeOverlay;
    }
}
