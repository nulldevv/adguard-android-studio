package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset extends kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 79;
    }

    public Void addToFormatTyped(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
        m6.d item = new m6.d();
        throw item;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset) {
        this.addToFormatTyped(withUtcOffset);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }

    public kotlinx.datetime.format.WhenToOutput outputMinutes() {
        kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
        m6.d item = new m6.d();
        throw item;
    }

    public kotlinx.datetime.format.WhenToOutput outputSeconds() {
        kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
        m6.d item = new m6.d();
        throw item;
    }
}
