package lowered.kotlinx.datetime.format;

/** DateTimeComponents.kt (kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1) */
public final class DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1 {
    /** Lkotlinx/datetime/format/DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.$allocate();
        ((api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1) o0).$init();
        api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.INSTANCE = o0;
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
        ((api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "$this$Format";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.kotlinx.datetime.format.LocalDateFormatKt.getISO_DATE();
        ((api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate) arg1).date(o0);
        i0 = 1;
        o1 = new api.kotlin.jvm.functions.Function1[i0];
        o2 = api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$1.INSTANCE;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        o2 = api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$2.INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing(arg1, o1, o2);
        i1 = 0;
        o1 = null;
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime$DefaultImpls.hour$default(arg1, o1, i0, o1);
        i2 = 58;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i2);
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime$DefaultImpls.minute$default(arg1, o1, i0, o1);
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i2);
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime$DefaultImpls.second$default(arg1, o1, i0, o1);
        o2 = api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3.INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.optional$default(arg1, o1, o2, i0, o1);
        o0 = new api.kotlin.jvm.functions.Function1[i0];
        o1 = api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$4.INSTANCE;
        ((Object[]) o0)[i3] = o1;
        o1 = api.kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$5.INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing(arg1, o0, o1);
        return;
    }
}
