package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
final class UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2$1 INSTANCE;

    static {
        kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2$1 item = new kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2$1();
        INSTANCE = item;
    }

    public UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2$1() {
        super(1);
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset = (kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset) object;
        this.invoke(withUtcOffset);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset) {
        kotlin.jvm.internal.p.g((Object) withUtcOffset, "$this$build");
        kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset$DefaultImpls.offsetHours$default(withUtcOffset, (kotlinx.datetime.format.Padding) null, 1, (Object) null);
        kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset$DefaultImpls.offsetMinutesOfHour$default(withUtcOffset, (kotlinx.datetime.format.Padding) null, 1, (Object) null);
    }
}
