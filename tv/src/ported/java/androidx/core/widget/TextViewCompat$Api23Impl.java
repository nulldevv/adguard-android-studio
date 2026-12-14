package androidx.core.widget;

/** TextViewCompat.java */
class TextViewCompat$Api23Impl {
    private TextViewCompat$Api23Impl() {}

    public static int getBreakStrategy(android.widget.TextView textView) {
        return textView.getBreakStrategy();
    }

    public static android.content.res.ColorStateList getCompoundDrawableTintList(android.widget.TextView textView) {
        return textView.getCompoundDrawableTintList();
    }

    public static android.graphics.PorterDuff.Mode getCompoundDrawableTintMode(android.widget.TextView textView) {
        return textView.getCompoundDrawableTintMode();
    }

    public static int getHyphenationFrequency(android.widget.TextView textView) {
        return textView.getHyphenationFrequency();
    }

    public static void setBreakStrategy(android.widget.TextView textView, int value) {
        textView.setBreakStrategy(value);
    }

    public static void setCompoundDrawableTintList(android.widget.TextView textView, android.content.res.ColorStateList colorStateList) {
        textView.setCompoundDrawableTintList(colorStateList);
    }

    public static void setCompoundDrawableTintMode(android.widget.TextView textView, android.graphics.PorterDuff.Mode mode) {
        textView.setCompoundDrawableTintMode(mode);
    }

    public static void setHyphenationFrequency(android.widget.TextView textView, int value) {
        textView.setHyphenationFrequency(value);
    }
}
