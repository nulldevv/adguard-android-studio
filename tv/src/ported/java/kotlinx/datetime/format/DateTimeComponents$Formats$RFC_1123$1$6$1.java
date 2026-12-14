package kotlinx.datetime.format;

/** DateTimeComponents.kt */
final class DateTimeComponents$Formats$RFC_1123$1$6$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6$1 INSTANCE;

    static {
        kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6$1 item = new kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6$1();
        INSTANCE = item;
    }

    public DateTimeComponents$Formats$RFC_1123$1$6$1() {
        super(1);
    }

    public Object invoke(Object object) {
        kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents withDateTimeComponents = (kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents) object;
        this.invoke(withDateTimeComponents);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents withDateTimeComponents) {
        kotlin.jvm.internal.p.f((Object) withDateTimeComponents, "$this$optional");
        kotlinx.datetime.UtcOffset$Formats formats = kotlinx.datetime.UtcOffset$Formats.INSTANCE;
        kotlinx.datetime.format.DateTimeFormat dateTimeFormat = formats.getFOUR_DIGITS();
        ((kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset) withDateTimeComponents).offset(dateTimeFormat);
    }
}
