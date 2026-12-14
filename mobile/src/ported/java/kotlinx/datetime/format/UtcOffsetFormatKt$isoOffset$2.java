package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
final class UtcOffsetFormatKt$isoOffset$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final kotlinx.datetime.format.WhenToOutput $outputMinute;
    final kotlinx.datetime.format.WhenToOutput $outputSecond;
    final boolean $useSeparator;

    public UtcOffsetFormatKt$isoOffset$2(kotlinx.datetime.format.WhenToOutput whenToOutput, boolean flag, kotlinx.datetime.format.WhenToOutput whenToOutput2) {
        super(1);
        this.$outputMinute = whenToOutput;
        this.$useSeparator = flag;
        this.$outputSecond = whenToOutput2;
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset = (kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset) object;
        this.invoke(withUtcOffset);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset) {
        kotlin.jvm.internal.p.g((Object) withUtcOffset, "$this$optional");
        kotlin.jvm.functions.Function1[] array = new kotlin.jvm.functions.Function1[1];
        kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2$1 item = kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2$1.INSTANCE;
        array[0] = item;
        kotlinx.datetime.format.WhenToOutput whenToOutput = this.$outputMinute;
        boolean flag = this.$useSeparator;
        kotlinx.datetime.format.WhenToOutput whenToOutput2 = this.$outputSecond;
        kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2$2 item2 = new kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2$2(whenToOutput, flag, whenToOutput2);
        kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing((kotlinx.datetime.format.DateTimeFormatBuilder) withUtcOffset, array, (kotlin.jvm.functions.Function1) item2);
    }
}
