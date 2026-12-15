package lowered.kotlinx.datetime.serializers;

/** DateTimePeriodSerializers.kt (kotlinx.datetime.serializers.DatePeriodIso8601Serializer) */
public final class DatePeriodIso8601Serializer {
    /** Lkotlinx/datetime/serializers/DatePeriodIso8601Serializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlinx.datetime.serializers.DatePeriodIso8601Serializer.$allocate();
        ((api.kotlinx.datetime.serializers.DatePeriodIso8601Serializer) o0).$init();
        api.kotlinx.datetime.serializers.DatePeriodIso8601Serializer.INSTANCE = o0;
        o0 = api.kotlinx.serialization.descriptors.PrimitiveKind$STRING.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.descriptors.PrimitiveKind.class);
        o1 = "kotlinx.datetime.DatePeriod";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.PrimitiveSerialDescriptor(o1, o0);
        api.kotlinx.datetime.serializers.DatePeriodIso8601Serializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.DatePeriodIso8601Serializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/DatePeriod; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.f(decoder, o0);
                    o0 = api.kotlinx.datetime.DateTimePeriod.Companion;
                    decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).decodeString();
                    decoder = ((api.kotlinx.datetime.DateTimePeriod$Companion) o0).parse(decoder);
                    i0 = (decoder instanceof api.kotlinx.datetime.DatePeriod ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    decoder = bridge.Runtime.cast(decoder, api.kotlinx.datetime.DatePeriod.class);
                    return decoder;
                case 2:
                    o0 = api.kotlinx.serialization.SerializationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$2(decoder);
                    decoder = " is not a date-based period";
                    ((api.java.lang.StringBuilder) o1).append(decoder);
                    decoder = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.kotlinx.serialization.SerializationException) o0).$init(decoder);
                    throw (Throwable) o0;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.DatePeriodIso8601Serializer.descriptor;
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.DatePeriod.class);
        ((api.kotlinx.datetime.serializers.DatePeriodIso8601Serializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/DatePeriod;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null;
        o0 = "encoder";
        api.kotlin.jvm.internal.Intrinsics.f(encoder, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(value, o0);
        value = ((api.kotlinx.datetime.DateTimePeriod) value).$toString();
        ((api.kotlinx.serialization.encoding.Encoder) encoder).encodeString(value);
        return;
    }
}
