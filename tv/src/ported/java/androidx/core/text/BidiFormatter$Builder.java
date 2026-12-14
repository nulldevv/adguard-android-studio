package androidx.core.text;

/** BidiFormatter.java */
public final class BidiFormatter$Builder {
    private int mFlags;
    private boolean mIsRtlContext;
    private androidx.core.text.TextDirectionHeuristicCompat mTextDirectionHeuristicCompat;

    public BidiFormatter$Builder() {
        java.util.Locale locale = java.util.Locale.getDefault();
        boolean flag = androidx.core.text.BidiFormatter.isRtlLocale(locale);
        this.initialize(flag);
    }

    public BidiFormatter$Builder(java.util.Locale locale) {
        boolean flag = androidx.core.text.BidiFormatter.isRtlLocale(locale);
        this.initialize(flag);
    }

    public BidiFormatter$Builder(boolean flag) {
        this.initialize(flag);
    }

    private static androidx.core.text.BidiFormatter getDefaultInstanceFromContext(boolean flag) {
        if (!flag) {
            return androidx.core.text.BidiFormatter.DEFAULT_LTR_INSTANCE;
        }
        androidx.core.text.BidiFormatter bidiFormatter = androidx.core.text.BidiFormatter.DEFAULT_RTL_INSTANCE;
        return bidiFormatter;
    }

    private void initialize(boolean flag) {
        this.mIsRtlContext = flag;
        androidx.core.text.TextDirectionHeuristicCompat textDirectionHeuristicCompat = androidx.core.text.BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC;
        this.mTextDirectionHeuristicCompat = textDirectionHeuristicCompat;
        this.mFlags = 2;
    }

    public androidx.core.text.BidiFormatter build() {
        int value = this.mFlags;
        if (value != 2) {
            boolean flag = this.mIsRtlContext;
            int value2 = this.mFlags;
            androidx.core.text.TextDirectionHeuristicCompat textDirectionHeuristicCompat = this.mTextDirectionHeuristicCompat;
            return new androidx.core.text.BidiFormatter(flag, value2, textDirectionHeuristicCompat);
        }
        androidx.core.text.TextDirectionHeuristicCompat textDirectionHeuristicCompat2 = this.mTextDirectionHeuristicCompat;
        androidx.core.text.TextDirectionHeuristicCompat textDirectionHeuristicCompat3 = androidx.core.text.BidiFormatter.DEFAULT_TEXT_DIRECTION_HEURISTIC;
        if (textDirectionHeuristicCompat2 != textDirectionHeuristicCompat3) {
            boolean flag2 = this.mIsRtlContext;
            int value3 = this.mFlags;
            androidx.core.text.TextDirectionHeuristicCompat textDirectionHeuristicCompat4 = this.mTextDirectionHeuristicCompat;
            return new androidx.core.text.BidiFormatter(flag2, value3, textDirectionHeuristicCompat4);
        }
        boolean flag3 = this.mIsRtlContext;
        return androidx.core.text.BidiFormatter$Builder.getDefaultInstanceFromContext(flag3);
    }

    public androidx.core.text.BidiFormatter$Builder setTextDirectionHeuristic(androidx.core.text.TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        this.mTextDirectionHeuristicCompat = textDirectionHeuristicCompat;
        return this;
    }

    public androidx.core.text.BidiFormatter$Builder stereoReset(boolean flag) {
        if (!flag) {
            int value = this.mFlags;
            int value2 = (value & -3);
            this.mFlags = value2;
            return this;
        }
        int value3 = this.mFlags;
        int value4 = (value3 | 2);
        this.mFlags = value4;
        return this;
    }
}
