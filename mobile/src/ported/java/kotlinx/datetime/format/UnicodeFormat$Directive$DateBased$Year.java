package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$DateBased$Year extends kotlinx.datetime.format.UnicodeFormat$Directive$DateBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$DateBased$Year(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 117;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        int value = this.getFormatLength();
        if (value == 1) {
            kotlinx.datetime.format.Padding padding = kotlinx.datetime.format.Padding.NONE;
            builder.year(padding);
            return;
        }
        if (value == 2) {
            builder.yearTwoDigits(2000);
            return;
        }
        if (value == 3) {
            int value2 = this.getFormatLength();
            kotlinx.datetime.format.UnicodeKt.access$unsupportedPadding((kotlinx.datetime.format.UnicodeFormat$Directive) this, value2);
            e7.d item = new e7.d();
            throw item;
        }
        if (value != 4) {
            int value3 = this.getFormatLength();
            kotlinx.datetime.format.UnicodeKt.access$unsupportedPadding((kotlinx.datetime.format.UnicodeFormat$Directive) this, value3);
            e7.d item2 = new e7.d();
            throw item2;
        }
        kotlinx.datetime.format.Padding padding2 = kotlinx.datetime.format.Padding.ZERO;
        builder.year(padding2);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }
}
