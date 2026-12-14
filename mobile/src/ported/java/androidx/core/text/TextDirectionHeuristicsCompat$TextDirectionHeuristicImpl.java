package androidx.core.text;

/** TextDirectionHeuristicsCompat.java */
abstract class TextDirectionHeuristicsCompat$TextDirectionHeuristicImpl implements androidx.core.text.TextDirectionHeuristicCompat {
    private final androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm mAlgorithm;

    public TextDirectionHeuristicsCompat$TextDirectionHeuristicImpl(androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm textDirectionAlgorithm) {
        this.mAlgorithm = textDirectionAlgorithm;
    }

    private boolean doCheck(CharSequence charSequence, int value, int value2) {
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm textDirectionAlgorithm = this.mAlgorithm;
        int value3 = textDirectionAlgorithm.checkRtl(charSequence, value, value2);
        if (value3 == 0) {
            return true;
        }
        if (value3 == 1) {
            return false;
        }
        return this.defaultIsRtl();
    }

    public abstract boolean defaultIsRtl();

    public boolean isRtl(CharSequence charSequence, int value, int value2) {
        if (charSequence == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        if (value < 0) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException();
            throw illegalArgumentException2;
        }
        if (value2 < 0) {
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException();
            throw illegalArgumentException3;
        }
        int value3 = charSequence.length();
        int value4 = (value3 - value2);
        if (value4 < value) {
            IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException();
            throw illegalArgumentException4;
        }
        androidx.core.text.TextDirectionHeuristicsCompat$TextDirectionAlgorithm textDirectionAlgorithm = this.mAlgorithm;
        if (textDirectionAlgorithm != null) {
            return this.doCheck(charSequence, value, value2);
        }
        return this.defaultIsRtl();
    }

    public boolean isRtl(char[] array, int value, int value2) {
        java.nio.CharBuffer charBuffer = java.nio.CharBuffer.wrap(array);
        return this.isRtl((CharSequence) charBuffer, value, value2);
    }
}
