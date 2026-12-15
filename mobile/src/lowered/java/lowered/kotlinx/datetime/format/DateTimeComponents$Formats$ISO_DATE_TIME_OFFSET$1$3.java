package lowered.kotlinx.datetime.format;

/** DateTimeComponents.kt (kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3) */
public final class DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3 {
    /** Lkotlinx/datetime/format/DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3.$allocate();
        ((api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3) o0).$init();
        api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents.class);
        ((api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "$this$optional";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 46;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i0);
        i0 = 1;
        i1 = 9;
        ((api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime) arg1).secondFraction(i0, i1);
        return;
    }
}
