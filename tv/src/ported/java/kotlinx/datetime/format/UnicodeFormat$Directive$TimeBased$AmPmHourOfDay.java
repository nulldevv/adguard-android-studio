package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$TimeBased$AmPmHourOfDay extends kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$TimeBased$AmPmHourOfDay(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 104;
    }

    public Void addToFormatTyped(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
        m6.d item = new m6.d();
        throw item;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithTime withTime) {
        this.addToFormatTyped(withTime);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
