package lowered.kotlinx.datetime.format;

/** LocalTimeFormat.kt (kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1) */
public final class LocalTimeFormatKt$ISO_TIME$2$1 {
    /** Lkotlinx/datetime/format/LocalTimeFormatKt$ISO_TIME$2$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1.$allocate();
        ((api.kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1) o0).$init();
        api.kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1.INSTANCE = o0;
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
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime.class);
        ((api.kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "$this$build";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 1;
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime$DefaultImpls.hour$default(arg1, o0, i1, o0);
        i2 = 58;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i2);
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime$DefaultImpls.minute$default(arg1, o0, i1, o0);
        o0 = new api.kotlin.jvm.functions.Function1[i1];
        o1 = api.kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$1.INSTANCE;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$2.INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing(arg1, o0, o1);
        return;
    }
}
