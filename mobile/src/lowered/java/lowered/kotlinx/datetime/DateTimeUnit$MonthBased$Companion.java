package lowered.kotlinx.datetime;

/** DateTimeUnit.kt (kotlinx.datetime.DateTimeUnit$MonthBased$Companion) */
public final class DateTimeUnit$MonthBased$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.DateTimeUnit$MonthBased$Companion) self).$init();
        return;
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
