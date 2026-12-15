package lowered.kotlinx.datetime.serializers;

/** DayOfWeekSerializers.kt (kotlinx.datetime.serializers.DayOfWeekSerializer) */
public final class DayOfWeekSerializer {
    /** Lkotlinx/datetime/serializers/DayOfWeekSerializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/KSerializer; */
    public Object $$delegate_0;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DayOfWeekSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.DayOfWeekSerializer) o0).$init();
        api.kotlinx.datetime.serializers.DayOfWeekSerializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "kotlinx.datetime.DayOfWeek";
        o1 = api.java.time.DayOfWeek.values();
        o0 = api.kotlinx.datetime.serializers.MonthSerializersKt.createEnumSerializer(o0, o1);
        ((api.kotlinx.datetime.serializers.DayOfWeekSerializer) self).$$delegate_0 = o0;
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.DayOfWeekSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/time/DayOfWeek; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null;
        o0 = "decoder";
        api.kotlin.jvm.internal.Intrinsics.g(decoder, o0);
        o0 = ((api.kotlinx.datetime.serializers.DayOfWeekSerializer) self).$$delegate_0;
        decoder = ((api.kotlinx.serialization.KSerializer) o0).deserialize(decoder);
        decoder = bridge.Runtime.cast(decoder, api.java.time.DayOfWeek.class);
        return decoder;
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.serializers.DayOfWeekSerializer) self).$$delegate_0;
        o0 = ((api.kotlinx.serialization.KSerializer) o0).getDescriptor();
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.time.DayOfWeek.class);
        ((api.kotlinx.datetime.serializers.DayOfWeekSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/time/DayOfWeek;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null;
        o0 = "encoder";
        api.kotlin.jvm.internal.Intrinsics.g(encoder, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = ((api.kotlinx.datetime.serializers.DayOfWeekSerializer) self).$$delegate_0;
        ((api.kotlinx.serialization.KSerializer) o0).serialize(encoder, value);
        return;
    }
}
