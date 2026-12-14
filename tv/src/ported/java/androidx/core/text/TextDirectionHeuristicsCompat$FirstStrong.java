package androidx.core.text;

class TextDirectionHeuristicsCompat$FirstStrong implements TextDirectionHeuristicsCompat$TextDirectionAlgorithm {
    static final TextDirectionHeuristicsCompat$FirstStrong INSTANCE = new TextDirectionHeuristicsCompat$FirstStrong();

    private TextDirectionHeuristicsCompat$FirstStrong() {}

    @Override
    public int checkRtl(CharSequence text, int start, int count) {
        int end = start + count;
        for (int i = start; i < end; i++) {
            byte direction = Character.getDirectionality(text.charAt(i));
            int state = TextDirectionHeuristicsCompat.isRtlTextOrFormat(direction);
            if (state != 2) return state;
        }
        return 2;
    }
}
