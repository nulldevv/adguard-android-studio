package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$TimeBased$WithSecondPrecision$SecondOfMinute extends kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSecondPrecision {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$TimeBased$WithSecondPrecision$SecondOfMinute(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 115;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        int value = this.getFormatLength();
        if (value == 1) {
            kotlinx.datetime.format.Padding padding = kotlinx.datetime.format.Padding.NONE;
            builder.second(padding);
            return;
        }
        if (value != 2) {
            kotlinx.datetime.format.UnicodeKt.access$unknownLength((kotlinx.datetime.format.UnicodeFormat$Directive) this);
            m6.d item = new m6.d();
            throw item;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        builder.second(padding2);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
