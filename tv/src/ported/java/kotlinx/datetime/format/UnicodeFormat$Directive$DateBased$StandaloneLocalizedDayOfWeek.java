package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$DateBased$StandaloneLocalizedDayOfWeek extends kotlinx.datetime.format.UnicodeFormat$Directive$DateBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$DateBased$StandaloneLocalizedDayOfWeek(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 99;
    }

    public Void addToFormatTyped(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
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
