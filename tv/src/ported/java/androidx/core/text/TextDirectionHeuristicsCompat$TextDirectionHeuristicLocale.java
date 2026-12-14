package androidx.core.text;

/** TextDirectionHeuristicsCompat.java */
class TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale extends androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicImpl {
    static final androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale INSTANCE;

    static {
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale textDirectionHeuristicLocale = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale();
        INSTANCE = textDirectionHeuristicLocale;
    }

    public TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale() {
        super((androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm) null);
    }

    public boolean defaultIsRtl() {
        java.util.Locale locale = java.util.Locale.getDefault();
        int value = androidx.core.text.TextUtilsCompat.getLayoutDirectionFromLocale(locale);
        if (value != 1) {
            return false;
        }
        return true;
    }
}
