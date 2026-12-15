package lowered.kotlinx.datetime.format;

/** LocalDateFormat.kt (kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2$1) */
public final class LocalDateFormatKt$ISO_DATE$2$1 {
    /** Lkotlinx/datetime/format/LocalDateFormatKt$ISO_DATE$2$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2$1.$allocate();
        ((api.kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2$1) o0).$init();
        api.kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2$1.INSTANCE = o0;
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
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate.class);
        ((api.kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2$1) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "$this$build";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 1;
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate$DefaultImpls.year$default(arg1, o0, i1, o0);
        i2 = 45;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i2);
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate$DefaultImpls.monthNumber$default(arg1, o0, i1, o0);
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i2);
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate$DefaultImpls.dayOfMonth$default(arg1, o0, i1, o0);
        return;
    }
}
