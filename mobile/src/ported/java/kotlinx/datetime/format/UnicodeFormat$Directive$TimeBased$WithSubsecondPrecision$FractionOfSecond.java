package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$FractionOfSecond extends kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$FractionOfSecond(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 83;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        int value = this.getFormatLength();
        builder.secondFraction(value);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
