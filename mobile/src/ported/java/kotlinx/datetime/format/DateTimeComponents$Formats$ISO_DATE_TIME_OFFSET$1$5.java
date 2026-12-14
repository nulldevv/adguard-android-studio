package kotlinx.datetime.format;

/** DateTimeComponents.kt */
final class DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$5 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$5 INSTANCE;

    static {
        kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$5 item = new kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$5();
        INSTANCE = item;
    }

    public DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$5() {
        super(1);
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents withDateTimeComponents = (kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents) object;
        this.invoke(withDateTimeComponents);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents withDateTimeComponents) {
        kotlin.jvm.internal.p.g((Object) withDateTimeComponents, "$this$alternativeParsing");
        kotlinx.datetime.UtcOffset$Formats formats = kotlinx.datetime.UtcOffset$Formats.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat = formats.getISO();
        ((kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset) withDateTimeComponents).offset(dateTimeFormat);
    }
}
