package lowered.kotlinx.datetime.serializers;

/** DateTimeUnitSerializers.kt (kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) */
public final class TimeBasedDateTimeUnitSerializer {
    /** Lkotlinx/datetime/serializers/TimeBasedDateTimeUnitSerializer; */
    public static Object INSTANCE;
    /** Le7/g; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) o0).$init();
        api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer.INSTANCE = o0;
        o0 = api.e7.Lazy$k.PUBLICATION;
        o1 = api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer$descriptor$2.INSTANCE;
        o0 = api.e7.h.a(o0, o1);
        api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/DateTimeUnit$TimeBased; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0;
        long l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.g(decoder, o0);
                    o0 = ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) self).getDescriptor();
                    decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).beginStructure(o0);
                    i1 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeSequentially();
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer.INSTANCE;
                    o1 = ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) o1).getDescriptor();
                    l3 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeLongElement(o1, i3);
                    block = 8; continue;
                case 2:
                    l4 = 0L;
                    i1 = i3;
                case 3:
                    o6 = api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer.INSTANCE;
                    o7 = ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) o6).getDescriptor();
                    i7 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeElementIndex(o7);
                    i8 = -1;
                    if (i7 == i8) { block = 7; continue; }
                case 4:
                    if (i7 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) o6).getDescriptor();
                    l4 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeLongElement(o1, i3);
                    i1 = i2;
                    block = 3; continue;
                case 6:
                    api.kotlinx.datetime.serializers.DateTimeUnitSerializersKt.throwUnknownIndexException(i7);
                    decoder = api.e7.ExceptionsH.$allocate();
                    ((api.e7.ExceptionsH) decoder).$init();
                    throw (Throwable) decoder;
                case 7:
                    i2 = i1;
                    l3 = l4;
                case 8:
                    o1 = api.e7.Unit.a;
                    ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).endStructure(o0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    decoder = api.kotlinx.datetime.DateTimeUnit$TimeBased.$allocate();
                    ((api.kotlinx.datetime.DateTimeUnit$TimeBased) decoder).$init(l3);
                    return decoder;
                case 10:
                    decoder = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o0 = ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) self).getDescriptor();
                    o0 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o0).getSerialName();
                    o1 = "nanoseconds";
                    ((api.kotlinx.serialization.MissingFieldException) decoder).$init(o1, o0);
                    throw (Throwable) decoder;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer.descriptor;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.descriptors.SerialDescriptor.class);
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.DateTimeUnit$TimeBased.class);
        ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/DateTimeUnit$TimeBased;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l3 = 0L;
        o0 = "encoder";
        api.kotlin.jvm.internal.Intrinsics.g(encoder, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) self).getDescriptor();
        encoder = ((api.kotlinx.serialization.encoding.Encoder) encoder).beginStructure(o0);
        o1 = api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer.INSTANCE;
        o1 = ((api.kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer) o1).getDescriptor();
        i2 = 0;
        o2 = null;
        l3 = ((api.kotlinx.datetime.DateTimeUnit$TimeBased) value).getNanoseconds();
        ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeLongElement(o1, i2, l3);
        ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).endStructure(o0);
        return;
    }
}
