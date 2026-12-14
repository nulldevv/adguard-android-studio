package androidx.core.text;

class TextDirectionHeuristicsCompat$AnyStrong implements TextDirectionHeuristicsCompat$TextDirectionAlgorithm {
    static final TextDirectionHeuristicsCompat$AnyStrong INSTANCE_RTL = new TextDirectionHeuristicsCompat$AnyStrong(true);
    private final boolean mLookForRtl;

    private TextDirectionHeuristicsCompat$AnyStrong(boolean lookForRtl) {
        mLookForRtl = lookForRtl;
    }

    @Override
    public int checkRtl(CharSequence text, int start, int count) {
        int end = start + count;
        int wanted = mLookForRtl ? 0 : 1;
        int other = 2;
        for (int i = start; i < end; i++) {
            byte direction = Character.getDirectionality(text.charAt(i));
            int state = TextDirectionHeuristicsCompat.isRtlText(direction);
            if (state == wanted) return state;
            if (state != 2) other = state;
        }
        return other;
    }
}
