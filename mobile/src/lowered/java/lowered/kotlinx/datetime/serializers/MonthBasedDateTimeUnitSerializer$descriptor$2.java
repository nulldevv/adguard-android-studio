package lowered.kotlinx.datetime.serializers;

/** DateTimeUnitSerializers.kt (kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2) */
public final class MonthBasedDateTimeUnitSerializer$descriptor$2 {
    /** Lkotlinx/datetime/serializers/MonthBasedDateTimeUnitSerializer$descriptor$2; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2.$allocate();
        ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2) o0).$init();
        api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2.INSTANCE = o0;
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
        o0 = ((api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2) self).invoke();
        return o0;
    }

    /** invoke()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.kotlinx.serialization.descriptors.SerialDescriptor[i0];
        o1 = api.kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2$1.INSTANCE;
        o2 = "kotlinx.datetime.MonthBased";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor(o2, o0, o1);
        return o0;
    }
}
