package lowered.kotlinx.datetime.format;

/** DateTimeComponents.kt (kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1) */
public final class DateTimeComponents$Formats$RFC_1123$1 {
    /** Lkotlinx/datetime/format/DateTimeComponents$Formats$RFC_1123$1; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.$allocate();
        ((api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1) o0).$init();
        api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.INSTANCE = o0;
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
        ((api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "$this$Format";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 1;
        o1 = new api.kotlin.jvm.functions.Function1[i0];
        o2 = api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$1.INSTANCE;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        o2 = api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$2.INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing(arg1, o1, o2);
        o1 = api.kotlinx.datetime.format.Padding.NONE;
        ((api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate) arg1).dayOfMonth(o1);
        i1 = 32;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i1);
        o2 = api.kotlinx.datetime.format.MonthNames.Companion;
        o2 = ((api.kotlinx.datetime.format.MonthNames$Companion) o2).getENGLISH_ABBREVIATED();
        ((api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate) arg1).monthName(o2);
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i1);
        i2 = 0;
        o2 = null;
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate$DefaultImpls.year$default(arg1, o2, i0, o2);
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i1);
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime$DefaultImpls.hour$default(arg1, o2, i0, o2);
        i1 = 58;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i1);
        api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime$DefaultImpls.minute$default(arg1, o2, i0, o2);
        o1 = api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$3.INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.optional$default(arg1, o2, o1, i0, o2);
        o1 = " ";
        ((api.kotlinx.datetime.format.DateTimeFormatBuilder) arg1).chars(o1);
        i1 = 2;
        o1 = new api.kotlin.jvm.functions.Function1[i1];
        o2 = api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$4.INSTANCE;
        ((Object[]) o1)[i3] = o2;
        o2 = api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$5.INSTANCE;
        ((Object[]) o1)[i0] = o2;
        o0 = api.kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6.INSTANCE;
        api.kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing(arg1, o1, o0);
        return;
    }
}
