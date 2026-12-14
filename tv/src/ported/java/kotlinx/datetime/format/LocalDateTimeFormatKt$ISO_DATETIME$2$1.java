package kotlinx.datetime.format;

/** LocalDateTimeFormat.kt */
final class LocalDateTimeFormatKt$ISO_DATETIME$2$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1 INSTANCE;

    static {
        kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1 item = new kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1();
        INSTANCE = item;
    }

    public LocalDateTimeFormatKt$ISO_DATETIME$2$1() {
        super(1);
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTime withDateTime = (kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTime) object;
        this.invoke(withDateTime);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTime withDateTime) {
        kotlin.jvm.internal.p.f((Object) withDateTime, "$this$build");
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat = kotlinx.datetime.format.LocalDateFormatKt.getISO_DATE();
        ((kotlinx.datetime.format.DateTimeFormatBuilder$WithDate) withDateTime).date(dateTimeFormat);
        kotlin.jvm.functions.Function1[] array = new kotlin.jvm.functions.Function1[1];
        kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1$1 item = kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1$1.INSTANCE;
        array[0] = item;
        kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1$2 item2 = kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1$2.INSTANCE;
        kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing((kotlinx.datetime.format.DateTimeFormatBuilder) withDateTime, array, (kotlin.jvm.functions.Function1) item2);
        kotlinx.datetime.format.LocalTimeFormat localTimeFormat = kotlinx.datetime.format.LocalTimeFormatKt.getISO_TIME();
        ((kotlinx.datetime.format.DateTimeFormatBuilder$WithTime) withDateTime).time((kotlinx.datetime.format.DateTimeFormat) localTimeFormat);
    }
}
