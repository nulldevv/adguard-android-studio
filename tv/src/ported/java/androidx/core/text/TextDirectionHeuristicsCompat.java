package androidx.core.text;

/** TextDirectionHeuristicsCompat.java */
public final class TextDirectionHeuristicsCompat {
    public static final androidx.core.text.TextDirectionHeuristicCompat ANYRTL_LTR;
    public static final androidx.core.text.TextDirectionHeuristicCompat FIRSTSTRONG_LTR;
    public static final androidx.core.text.TextDirectionHeuristicCompat FIRSTSTRONG_RTL;
    public static final androidx.core.text.TextDirectionHeuristicCompat LOCALE;
    public static final androidx.core.text.TextDirectionHeuristicCompat LTR;
    public static final androidx.core.text.TextDirectionHeuristicCompat RTL;
    private static final int STATE_FALSE = 1;
    private static final int STATE_TRUE = 0;
    private static final int STATE_UNKNOWN = 2;

    static {
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal textDirectionHeuristicInternal = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal((androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm) null, false);
        LTR = textDirectionHeuristicInternal;
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal textDirectionHeuristicInternal2 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal((androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm) null, true);
        RTL = textDirectionHeuristicInternal2;
        androidx.core.text.TextDirectionHeuristicsCompat$FirstStrong firstStrong = androidx.core.text.TextDirectionHeuristicsCompat$FirstStrong.INSTANCE;
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal textDirectionHeuristicInternal3 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal((androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm) firstStrong, false);
        FIRSTSTRONG_LTR = textDirectionHeuristicInternal3;
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal textDirectionHeuristicInternal4 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal((androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm) firstStrong, true);
        FIRSTSTRONG_RTL = textDirectionHeuristicInternal4;
        androidx.core.text.TextDirectionHeuristicsCompat$AnyStrong anyStrong = androidx.core.text.TextDirectionHeuristicsCompat$AnyStrong.INSTANCE_RTL;
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal textDirectionHeuristicInternal5 = new androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal((androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm) anyStrong, false);
        ANYRTL_LTR = textDirectionHeuristicInternal5;
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale textDirectionHeuristicLocale = androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicLocale.INSTANCE;
        LOCALE = textDirectionHeuristicLocale;
    }

    private TextDirectionHeuristicsCompat() {}

    public static int isRtlText(int value) {
        if (value == 0) {
            return 1;
        }
        if (value == 1) {
            return 0;
        }
        if (value == 2) {
            return 0;
        }
        return 2;
    }

    public static int isRtlTextOrFormat(int value) {
        if (value == 0) {
            return 1;
        }
        if (value == 1) {
            return 0;
        }
        if (value == 2) {
            return 0;
        }
        switch (value) {
            case 14:
            case 15:
            {
                return 1;
            }
            case 16:
            case 17:
            {
                return 0;
            }
        }
        return 2;
    }
}
