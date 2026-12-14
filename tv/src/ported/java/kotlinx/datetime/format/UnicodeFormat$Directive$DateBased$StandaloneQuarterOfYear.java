package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$DateBased$StandaloneQuarterOfYear extends kotlinx.datetime.format.UnicodeFormat$Directive$DateBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$DateBased$StandaloneQuarterOfYear(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 113;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        int value = this.getFormatLength();
        if (value == 1) {
            kotlinx.datetime.format.UnicodeKt.unsupportedDirective$default("standalone-quarter-of-year", (String) null, 2, (Object) null);
            m6.d item = new m6.d();
            throw item;
        }
        if (value == 2) {
            kotlinx.datetime.format.UnicodeKt.unsupportedDirective$default("standalone-quarter-of-year", (String) null, 2, (Object) null);
            m6.d item2 = new m6.d();
            throw item2;
        }
        if (value == 3) {
            kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
            m6.d item3 = new m6.d();
            throw item3;
        }
        if (value == 4) {
            kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
            m6.d item4 = new m6.d();
            throw item4;
        }
        if (value == 5) {
            kotlinx.datetime.format.UnicodeKt.localizedDirective$default((kotlinx.datetime.format.UnicodeFormat$Directive) this, (String) null, 1, (Object) null);
            m6.d item5 = new m6.d();
            throw item5;
        }
        kotlinx.datetime.format.UnicodeKt.access$unknownLength((kotlinx.datetime.format.UnicodeFormat$Directive) this);
        m6.d item6 = new m6.d();
        throw item6;
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
