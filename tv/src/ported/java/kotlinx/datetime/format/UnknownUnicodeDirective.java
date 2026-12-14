package kotlinx.datetime.format;

/** Unicode.kt */
final class UnknownUnicodeDirective extends kotlinx.datetime.format.UnicodeFormat$Directive {
    private final int formatLength;
    private final char formatLetter;

    public UnknownUnicodeDirective(char value, int value2) {
        super((kotlin.jvm.internal.h) null);
        this.formatLetter = value;
        this.formatLength = value2;
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
