package com.google.android.material.color;

/** DynamicColorsOptions.java */
public class DynamicColorsOptions$Builder {
    private android.graphics.Bitmap contentBasedSource;
    private com.google.android.material.color.DynamicColors$OnAppliedCallback onAppliedCallback;
    private com.google.android.material.color.DynamicColors$Precondition precondition;
    private int themeOverlay;

    public DynamicColorsOptions$Builder() {
        com.google.android.material.color.DynamicColors$Precondition precondition = com.google.android.material.color.DynamicColorsOptions.access$400();
        this.precondition = precondition;
        com.google.android.material.color.DynamicColors$OnAppliedCallback onAppliedCallback = com.google.android.material.color.DynamicColorsOptions.access$500();
        this.onAppliedCallback = onAppliedCallback;
    }

    public static int access$000(com.google.android.material.color.DynamicColorsOptions$Builder builder) {
        return builder.themeOverlay;
    }

    public static com.google.android.material.color.DynamicColors$Precondition access$100(com.google.android.material.color.DynamicColorsOptions$Builder builder) {
        return builder.precondition;
    }

    public static com.google.android.material.color.DynamicColors$OnAppliedCallback access$200(com.google.android.material.color.DynamicColorsOptions$Builder builder) {
        return builder.onAppliedCallback;
    }

    public static android.graphics.Bitmap access$300(com.google.android.material.color.DynamicColorsOptions$Builder builder) {
        return builder.contentBasedSource;
    }

    public com.google.android.material.color.DynamicColorsOptions build() {
        return new com.google.android.material.color.DynamicColorsOptions(this, (com.google.android.material.color.DynamicColorsOptions$1) null);
    }

    public com.google.android.material.color.DynamicColorsOptions$Builder setContentBasedSource(android.graphics.Bitmap bitmap) {
        this.contentBasedSource = bitmap;
        return this;
    }

    public com.google.android.material.color.DynamicColorsOptions$Builder setOnAppliedCallback(com.google.android.material.color.DynamicColors$OnAppliedCallback onAppliedCallback) {
        this.onAppliedCallback = onAppliedCallback;
        return this;
    }

    public com.google.android.material.color.DynamicColorsOptions$Builder setPrecondition(com.google.android.material.color.DynamicColors$Precondition precondition) {
        this.precondition = precondition;
        return this;
    }

    public com.google.android.material.color.DynamicColorsOptions$Builder setThemeOverlay(int value) {
        this.themeOverlay = value;
        return this;
    }
}
