package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$DateBased$ModifiedJulianDay extends kotlinx.datetime.format.UnicodeFormat$Directive$DateBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$DateBased$ModifiedJulianDay(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 103;
    }

    public Void addToFormatTyped(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        kotlinx.datetime.format.UnicodeKt.unsupportedDirective$default("modified-julian-day", (String) null, 2, (Object) null);
        e7.d item = new e7.d();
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
