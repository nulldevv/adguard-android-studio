package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
final class UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1$1 INSTANCE;

    static {
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1$1 item = new kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1$1();
        INSTANCE = item;
    }

    public UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1$1() {
        super(1);
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset = (kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset) object;
        this.invoke(withUtcOffset);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset) {
        kotlin.jvm.internal.p.f((Object) withUtcOffset, "$this$optional");
        kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset$DefaultImpls.offsetMinutesOfHour$default(withUtcOffset, (kotlinx.datetime.format.Padding) null, 1, (Object) null);
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1$1$1 item = kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1$1$1.INSTANCE;
        kotlinx.datetime.format.DateTimeFormatBuilderKt.optional$default((kotlinx.datetime.format.DateTimeFormatBuilder) withUtcOffset, (String) null, (kotlin.jvm.functions.Function1) item, 1, (Object) null);
    }
}
