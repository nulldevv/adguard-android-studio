package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Directive$OffsetBased$ZoneOffset2 extends kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased {
    private final int formatLength;
    private final char formatLetter;

    public UnicodeFormat$Directive$OffsetBased$ZoneOffset2(int value) {
        super((kotlin.jvm.internal.h) null);
        this.formatLength = value;
        this.formatLetter = (char) 120;
    }

    public void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        int value = this.getFormatLength();
        if (value == 1) {
            this.offset(builder, false, false);
            return;
        }
        if (value == 2) {
            this.offset(builder, false, false);
            return;
        }
        if (value == 3) {
            this.offset(builder, false, true);
            return;
        }
        if (value == 4) {
            this.offset(builder, false, false);
            return;
        }
        if (value != 5) {
            kotlinx.datetime.format.UnicodeKt.access$unknownLength((kotlinx.datetime.format.UnicodeFormat$Directive) this);
            e7.d item = new e7.d();
            throw item;
        }
        this.offset(builder, false, true);
    }

    public int getFormatLength() {
        return this.formatLength;
    }

    public char getFormatLetter() {
        return this.formatLetter;
    }

    public kotlinx.datetime.format.WhenToOutput outputMinutes() {
        int value = this.getFormatLength();
        if (value != 1) {
            return kotlinx.datetime.format.WhenToOutput.ALWAYS;
        }
        kotlinx.datetime.format.WhenToOutput whenToOutput = kotlinx.datetime.format.WhenToOutput.IF_NONZERO;
        return whenToOutput;
    }

    public kotlinx.datetime.format.WhenToOutput outputSeconds() {
        int value = this.getFormatLength();
        if (value > 3) {
            return kotlinx.datetime.format.WhenToOutput.IF_NONZERO;
        }
        kotlinx.datetime.format.WhenToOutput whenToOutput = kotlinx.datetime.format.WhenToOutput.NEVER;
        return whenToOutput;
    }
}
