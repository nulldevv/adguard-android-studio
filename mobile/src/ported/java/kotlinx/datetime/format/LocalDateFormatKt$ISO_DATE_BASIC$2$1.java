package kotlinx.datetime.format;

/** LocalDateFormat.kt */
final class LocalDateFormatKt$ISO_DATE_BASIC$2$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2$1 INSTANCE;

    static {
        kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2$1 item = new kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2$1();
        INSTANCE = item;
    }

    public LocalDateFormatKt$ISO_DATE_BASIC$2$1() {
        super(1);
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate = (kotlinx.datetime.format.DateTimeFormatBuilder$WithDate) object;
        this.invoke(withDate);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate) {
        kotlin.jvm.internal.p.g((Object) withDate, "$this$build");
        kotlinx.datetime.format.DateTimeFormatBuilder$WithDate$DefaultImpls.year$default(withDate, (kotlinx.datetime.format.Padding) null, 1, (Object) null);
        kotlinx.datetime.format.DateTimeFormatBuilder$WithDate$DefaultImpls.monthNumber$default(withDate, (kotlinx.datetime.format.Padding) null, 1, (Object) null);
        kotlinx.datetime.format.DateTimeFormatBuilder$WithDate$DefaultImpls.dayOfMonth$default(withDate, (kotlinx.datetime.format.Padding) null, 1, (Object) null);
    }
}
