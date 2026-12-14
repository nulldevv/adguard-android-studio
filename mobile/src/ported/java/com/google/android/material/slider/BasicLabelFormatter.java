package com.google.android.material.slider;

/** BasicLabelFormatter.java */
public final class BasicLabelFormatter implements com.google.android.material.slider.LabelFormatter {
    private static final int BILLION = 0x3b9aca00;
    private static final int MILLION = 0xf4240;
    private static final int THOUSAND = 1000;
    private static final long TRILLION = 1000000000000L;

    public BasicLabelFormatter() {}

    public String getFormattedValue(float value) {
        int value2 = (value == 999999995904.0f ? 0 : value > 999999995904.0f ? 1 : -1);
        if (value2 < 0) {
            int value3 = (value == 1000000000.0f ? 0 : value > 1000000000.0f ? 1 : -1);
            if (value3 < 0) {
                int value4 = (value == 1000000.0f ? 0 : value > 1000000.0f ? 1 : -1);
                if (value4 < 0) {
                    int value5 = (value == 1000.0f ? 0 : value > 1000.0f ? 1 : -1);
                    if (value5 < 0) {
                        java.util.Locale locale = java.util.Locale.US;
                        Float item = Float.valueOf(value);
                        Object[] array = new Object[] {item};
                        return String.format(locale, "%.0f", array);
                    }
                    java.util.Locale locale2 = java.util.Locale.US;
                    float value6 = (value / 1000.0f);
                    Float item2 = Float.valueOf(value6);
                    Object[] array2 = new Object[] {item2};
                    return String.format(locale2, "%.1fK", array2);
                }
                java.util.Locale locale3 = java.util.Locale.US;
                float value7 = (value / 1000000.0f);
                Float item3 = Float.valueOf(value7);
                Object[] array3 = new Object[] {item3};
                return String.format(locale3, "%.1fM", array3);
            }
            java.util.Locale locale4 = java.util.Locale.US;
            float value8 = (value / 1000000000.0f);
            Float item4 = Float.valueOf(value8);
            Object[] array4 = new Object[] {item4};
            return String.format(locale4, "%.1fB", array4);
        }
        java.util.Locale locale5 = java.util.Locale.US;
        float value9 = (value / 999999995904.0f);
        Float item5 = Float.valueOf(value9);
        Object[] array5 = new Object[] {item5};
        return String.format(locale5, "%.1fT", array5);
    }
}
