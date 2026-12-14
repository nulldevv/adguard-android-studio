package kotlinx.datetime.format;

/** Unicode.kt */
public abstract class UnicodeFormat$Directive$OffsetBased extends kotlinx.datetime.format.UnicodeFormat$Directive {
    private UnicodeFormat$Directive$OffsetBased() {
        super((kotlin.jvm.internal.h) null);
    }

    public UnicodeFormat$Directive$OffsetBased(kotlin.jvm.internal.h item) {
        this();
    }

    public abstract void addToFormat(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset);

    public final void offset(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) withUtcOffset, "<this>");
        kotlinx.datetime.format.WhenToOutput whenToOutput = this.outputMinutes();
        kotlinx.datetime.format.WhenToOutput whenToOutput2 = this.outputSeconds();
        kotlinx.datetime.format.UtcOffsetFormatKt.isoOffset(withUtcOffset, flag, flag2, whenToOutput, whenToOutput2);
    }

    public abstract kotlinx.datetime.format.WhenToOutput outputMinutes();

    public abstract kotlinx.datetime.format.WhenToOutput outputSeconds();
}
