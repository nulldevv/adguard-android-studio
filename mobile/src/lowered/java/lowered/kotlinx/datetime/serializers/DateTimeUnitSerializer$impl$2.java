package lowered.kotlinx.datetime.serializers;

/** DateTimeUnitSerializers.kt (kotlinx.datetime.serializers.DateTimeUnitSerializer$impl$2) */
public final class DateTimeUnitSerializer$impl$2 {
    /** Lkotlinx/datetime/serializers/DateTimeUnitSerializer$impl$2; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DateTimeUnitSerializer$impl$2.$allocate();
        ((api.kotlinx.datetime.serializers.DateTimeUnitSerializer$impl$2) o0).$init();
        api.kotlinx.datetime.serializers.DateTimeUnitSerializer$impl$2.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.serializers.DateTimeUnitSerializer$impl$2) self).invoke();
        return o0;
    }

    /** invoke()Lkotlinx/serialization/SealedClassSerializer; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        o0 = api.kotlinx.serialization.SealedClassSerializer.$allocate();
        o1 = api.kotlinx.datetime.DateTimeUnit.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = api.kotlinx.datetime.DateTimeUnit$DayBased.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.kotlinx.datetime.DateTimeUnit$MonthBased.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.kotlinx.datetime.DateTimeUnit$TimeBased.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o4);
        i5 = 3;
        o6 = new api.kotlin.reflect.KClass[i5];
        i7 = 0;
        o7 = null;
        ((Object[]) o6)[i7] = o2;
        i2 = 1;
        ((Object[]) o6)[i2] = o3;
        i3 = 2;
        ((Object[]) o6)[i3] = o4;
        o4 = new api.kotlinx.serialization.KSerializer[i5];
        o5 = api.kotlinx.datetime.serializers.DayBasedDateTimeUnitSerializer.INSTANCE;
        ((Object[]) o4)[i7] = o5;
        o5 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.INSTANCE;
        ((Object[]) o4)[i2] = o5;
        o2 = api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer.INSTANCE;
        ((Object[]) o4)[i3] = o2;
        o2 = "kotlinx.datetime.DateTimeUnit";
        ((api.kotlinx.serialization.SealedClassSerializer) o0).$init(o2, o1, o6, o4);
        return o0;
    }
}
