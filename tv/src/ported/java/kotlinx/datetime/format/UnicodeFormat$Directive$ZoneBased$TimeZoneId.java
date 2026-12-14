package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$ZoneBased$TimeZoneId extends kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$ZoneBased$TimeZoneId(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 86;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        int value = this.getFormatLength();
        if (value != 2) {
            kotlinx.datetime.format.UnicodeKt.access$unknownLength((kotlinx.datetime.format.UnicodeFormat$Directive) this);
            m6.d item = new m6.d();
            throw item;
        }
        builder.timeZoneId();
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
