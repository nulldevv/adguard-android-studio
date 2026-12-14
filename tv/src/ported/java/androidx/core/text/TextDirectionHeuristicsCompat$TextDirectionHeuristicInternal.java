package androidx.core.text;

/** TextDirectionHeuristicsCompat.java */
class TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal extends androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionHeuristicImpl {
    private final boolean mDefaultIsRtl;

    public TextDirectionHeuristicsCompat$TextDirectionHeuristicInternal(androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm textDirectionAlgorithm, boolean flag) {
        super(textDirectionAlgorithm);
        this.mDefaultIsRtl = flag;
    }

    public boolean defaultIsRtl() {
        return this.mDefaultIsRtl;
    }
}
