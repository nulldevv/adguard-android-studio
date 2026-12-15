package lowered.kotlinx.datetime;

/** DateTimePeriod.kt (kotlinx.datetime.DatePeriod$Companion) */
public final class DatePeriod$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.DatePeriod$Companion) self).$init();
        return;
    }

    /** parse(Ljava/lang/String;)Lkotlinx/datetime/DatePeriod; */
    public static Object parse(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.f(text, o0);
                    o0 = api.kotlinx.datetime.DateTimePeriod.Companion;
                    o0 = ((api.kotlinx.datetime.DateTimePeriod$Companion) o0).parse(text);
                    i1 = (o0 instanceof api.kotlinx.datetime.DatePeriod ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.DatePeriod.class);
                    return o0;
                case 2:
                    o1 = api.kotlinx.datetime.DateTimeFormatException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Period ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " (parsed from string ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(text);
                    text = ") is not date-based";
                    ((api.java.lang.StringBuilder) o2).append(text);
                    text = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlinx.datetime.DateTimeFormatException) o1).$init(text);
                    throw (Throwable) o1;
            }
        }
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DatePeriodIso8601Serializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
