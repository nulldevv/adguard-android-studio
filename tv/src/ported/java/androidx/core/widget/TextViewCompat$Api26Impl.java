package androidx.core.widget;

/** TextViewCompat.java */
class TextViewCompat$Api26Impl {
    private TextViewCompat$Api26Impl() {}

    public static int getAutoSizeMaxTextSize(android.widget.TextView textView) {
        return textView.getAutoSizeMaxTextSize();
    }

    public static int getAutoSizeMinTextSize(android.widget.TextView textView) {
        return textView.getAutoSizeMinTextSize();
    }

    public static int getAutoSizeStepGranularity(android.widget.TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static int[] getAutoSizeTextAvailableSizes(android.widget.TextView textView) {
        return textView.getAutoSizeTextAvailableSizes();
    }

    public static int getAutoSizeTextType(android.widget.TextView textView) {
        return textView.getAutoSizeTextType();
    }

    public static void setAutoSizeTextTypeUniformWithConfiguration(android.widget.TextView textView, int value, int value2, int value3, int value4) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(value, value2, value3, value4);
    }

    public static void setAutoSizeTextTypeUniformWithPresetSizes(android.widget.TextView textView, int[] array, int value) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(array, value);
    }

    public static void setAutoSizeTextTypeWithDefaults(android.widget.TextView textView, int value) {
        textView.setAutoSizeTextTypeWithDefaults(value);
    }
}
