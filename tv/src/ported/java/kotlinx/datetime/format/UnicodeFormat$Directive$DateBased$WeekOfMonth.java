package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$DateBased$WeekOfMonth extends kotlinx.datetime.format.UnicodeFormat$Directive$DateBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$DateBased$WeekOfMonth(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 87;
    }

    public Void addToFormatTyped(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        kotlinx.datetime.format.UnicodeKt.unsupportedDirective$default("week-of-month", (String) null, 2, (Object) null);
        m6.d item = new m6.d();
        throw item;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate) {
        this.addToFormatTyped(withDate);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
