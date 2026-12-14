package kotlinx.datetime.format;

/** LocalDateFormat.kt */
final class LocalDateFormatKt$ISO_DATE_BASIC$2 extends kotlin.jvm.internal.r implements t7.a {
    public static final kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2 INSTANCE;

    static {
        kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2 item = new kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2();
        INSTANCE = item;
    }

    public LocalDateFormatKt$ISO_DATE_BASIC$2() {
        super(0);
    }

    public Object invoke() {
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat = this.invokeTyped();
        return dateTimeFormat;
    }

    public final kotlinx.datetime.format.DateTimeFormat invokeTyped() {
        kotlinx.datetime.format.LocalDateFormat$Companion companion = kotlinx.datetime.format.LocalDateFormat.Companion;
        kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2$1 item = kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2$1.INSTANCE;
        return companion.build((kotlin.jvm.functions.Function1) item);
    }
}
