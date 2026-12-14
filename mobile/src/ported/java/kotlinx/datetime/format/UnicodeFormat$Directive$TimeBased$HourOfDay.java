package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$TimeBased$HourOfDay extends kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$TimeBased$HourOfDay(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 72;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        int value = this.getFormatLength();
        if (value == 1) {
            kotlinx.datetime.format.Padding padding = kotlinx.datetime.format.Padding.NONE;
            builder.hour(padding);
            return;
        }
        if (value != 2) {
            kotlinx.datetime.format.UnicodeKt.access$unknownLength((kotlinx.datetime.format.UnicodeFormat$Directive) this);
            e7.d item = new e7.d();
            throw item;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        builder.hour(padding2);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
