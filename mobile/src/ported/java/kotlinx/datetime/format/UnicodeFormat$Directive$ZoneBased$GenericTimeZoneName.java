package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$ZoneBased$GenericTimeZoneName extends kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$ZoneBased$GenericTimeZoneName(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 118;
    }

    public Void addToFormatTyped(kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
        e7.d item = new e7.d();
        throw item;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents withDateTimeComponents) {
        this.addToFormatTyped(withDateTimeComponents);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
