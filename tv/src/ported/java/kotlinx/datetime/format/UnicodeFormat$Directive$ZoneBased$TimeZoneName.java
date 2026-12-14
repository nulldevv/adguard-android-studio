package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$ZoneBased$TimeZoneName extends kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$ZoneBased$TimeZoneName(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 122;
    }

    public Void addToFormatTyped(kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        kotlinx.datetime.format.UnicodeKt.access$localizedDirective((kotlinx.datetime.format.UnicodeFormat$Directive) this, "Format \'V\' can be used to format time zone IDs in a locale-invariant manner.");
        m6.d item = new m6.d();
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
