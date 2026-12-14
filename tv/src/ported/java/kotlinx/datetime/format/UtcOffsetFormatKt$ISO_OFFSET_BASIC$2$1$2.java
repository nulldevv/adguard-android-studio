package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
final class UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2 INSTANCE;

    static {
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2 item = new kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2();
        INSTANCE = item;
    }

    public UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2() {
        super(1);
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset = (kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset) object;
        this.invoke(withUtcOffset);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset withUtcOffset) {
        kotlin.jvm.internal.p.f((Object) withUtcOffset, "$this$alternativeParsing");
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1 item = kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2$1.INSTANCE;
        kotlinx.datetime.format.DateTimeFormatBuilderKt.optional((kotlinx.datetime.format.DateTimeFormatBuilder) withUtcOffset, "Z", (kotlin.jvm.functions.Function1) item);
    }
}
