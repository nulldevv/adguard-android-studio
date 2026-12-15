package lowered.kotlinx.datetime;

/** DateTimeUnit.kt (kotlinx.datetime.DateTimeUnit$Companion) */
public final class DateTimeUnit$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.DateTimeUnit$Companion) self).$init();
        return;
    }

    /** getCENTURY()Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object getCENTURY(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getCENTURY$cp();
        return o0;
    }

    /** getDAY()Lkotlinx/datetime/DateTimeUnit$DayBased; */
    public static Object getDAY(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getDAY$cp();
        return o0;
    }

    /** getHOUR()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object getHOUR(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getHOUR$cp();
        return o0;
    }

    /** getMICROSECOND()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object getMICROSECOND(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getMICROSECOND$cp();
        return o0;
    }

    /** getMILLISECOND()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object getMILLISECOND(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getMILLISECOND$cp();
        return o0;
    }

    /** getMINUTE()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object getMINUTE(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getMINUTE$cp();
        return o0;
    }

    /** getMONTH()Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object getMONTH(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getMONTH$cp();
        return o0;
    }

    /** getNANOSECOND()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object getNANOSECOND(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getNANOSECOND$cp();
        return o0;
    }

    /** getQUARTER()Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object getQUARTER(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getQUARTER$cp();
        return o0;
    }

    /** getSECOND()Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object getSECOND(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getSECOND$cp();
        return o0;
    }

    /** getWEEK()Lkotlinx/datetime/DateTimeUnit$DayBased; */
    public static Object getWEEK(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getWEEK$cp();
        return o0;
    }

    /** getYEAR()Lkotlinx/datetime/DateTimeUnit$MonthBased; */
    public static Object getYEAR(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.DateTimeUnit.access$getYEAR$cp();
        return o0;
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DateTimeUnitSerializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
