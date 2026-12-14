package androidx.core.widget;

/** TextViewCompat.java */
class TextViewCompat$Api28Impl {
    private TextViewCompat$Api28Impl() {}

    public static CharSequence castToCharSequence(android.text.PrecomputedText precomputedText) {
        return precomputedText;
    }

    public static String[] getDigitStrings(android.icu.text.DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static android.text.PrecomputedText.Params getTextMetricsParams(android.widget.TextView textView) {
        return textView.getTextMetricsParams();
    }

    public static void setFirstBaselineToTopHeight(android.widget.TextView textView, int value) {
        textView.setFirstBaselineToTopHeight(value);
    }
}
