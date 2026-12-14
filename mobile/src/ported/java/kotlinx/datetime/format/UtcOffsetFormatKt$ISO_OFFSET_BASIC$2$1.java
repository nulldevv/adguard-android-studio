package kotlinx.datetime.format;

/** UtcOffsetFormat.kt */
final class UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1 INSTANCE;

    static {
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1 item = new kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1();
        INSTANCE = item;
    }

    public UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1() {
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
        kotlin.jvm.functions.Function1[] array = new kotlin.jvm.functions.Function1[1];
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$1 item = kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$1.INSTANCE;
        array[0] = item;
        kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2 item2 = kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2$1$2.INSTANCE;
        kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing((kotlinx.datetime.format.DateTimeFormatBuilder) withUtcOffset, array, (kotlin.jvm.functions.Function1) item2);
    }
}
