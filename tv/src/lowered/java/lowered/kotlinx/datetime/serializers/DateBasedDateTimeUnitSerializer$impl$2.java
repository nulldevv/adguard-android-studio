package lowered.kotlinx.datetime.serializers;

/** DateTimeUnitSerializers.kt (kotlinx.datetime.serializers.DateBasedDateTimeUnitSerializer$impl$2) */
public final class DateBasedDateTimeUnitSerializer$impl$2 {
    /** Lkotlinx/datetime/serializers/DateBasedDateTimeUnitSerializer$impl$2; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DateBasedDateTimeUnitSerializer$impl$2.$allocate();
        ((api.kotlinx.datetime.serializers.DateBasedDateTimeUnitSerializer$impl$2) o0).$init();
        api.kotlinx.datetime.serializers.DateBasedDateTimeUnitSerializer$impl$2.INSTANCE = o0;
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
        o0 = ((api.kotlinx.datetime.serializers.DateBasedDateTimeUnitSerializer$impl$2) self).invoke();
        return o0;
    }

    /** invoke()Lkotlinx/serialization/SealedClassSerializer; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0, i6 = 0;
        o0 = api.kotlinx.serialization.SealedClassSerializer.$allocate();
        o1 = api.kotlinx.datetime.DateTimeUnit$DateBased.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = api.kotlinx.datetime.DateTimeUnit$DayBased.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.kotlinx.datetime.DateTimeUnit$MonthBased.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        i4 = 2;
        o5 = new api.kotlin.reflect.KClass[i4];
        i6 = 0;
        o6 = null;
        ((Object[]) o5)[i6] = o2;
        i2 = 1;
        ((Object[]) o5)[i2] = o3;
        o3 = new api.kotlinx.serialization.KSerializer[i4];
        o4 = api.kotlinx.datetime.serializers.DayBasedDateTimeUnitSerializer.INSTANCE;
        ((Object[]) o3)[i6] = o4;
        o4 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer.INSTANCE;
        ((Object[]) o3)[i2] = o4;
        o2 = "kotlinx.datetime.DateTimeUnit.DateBased";
        ((api.kotlinx.serialization.SealedClassSerializer) o0).$init(o2, o1, o5, o3);
        return o0;
    }
}
