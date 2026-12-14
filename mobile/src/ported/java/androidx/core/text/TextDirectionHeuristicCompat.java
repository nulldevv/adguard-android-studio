package androidx.core.text;

/** TextDirectionHeuristicCompat.java */
public interface TextDirectionHeuristicCompat {
    boolean isRtl(CharSequence charSequence, int value, int value2);

    boolean isRtl(char[] array, int value, int value2);
}
