package kotlinx.datetime.format;

/** DateTimeComponents.kt */
final class DateTimeComponents$Formats$RFC_1123$1$6 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6 INSTANCE;

    static {
        kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6 item = new kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6();
        INSTANCE = item;
    }

    public DateTimeComponents$Formats$RFC_1123$1$6() {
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
        kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6$1 item = kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6$1.INSTANCE;
        kotlinx.datetime.format.DateTimeFormatBuilderKt.optional((kotlinx.datetime.format.DateTimeFormatBuilder) withDateTimeComponents, "GMT", (kotlin.jvm.functions.Function1) item);
    }
}
