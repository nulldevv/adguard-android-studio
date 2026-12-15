package lowered.kotlinx.datetime.serializers;

/** LocalTimeSerializers.kt (kotlinx.datetime.serializers.LocalTimeComponentSerializer) */
public final class LocalTimeComponentSerializer {
    /** Lkotlinx/datetime/serializers/LocalTimeComponentSerializer; */
    public static Object INSTANCE;
    /** Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object descriptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.kotlinx.datetime.serializers.LocalTimeComponentSerializer.$allocate();
        ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o0).$init();
        api.kotlinx.datetime.serializers.LocalTimeComponentSerializer.INSTANCE = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.kotlinx.serialization.descriptors.SerialDescriptor[i0];
        o1 = api.kotlinx.datetime.serializers.LocalTimeComponentSerializer$descriptor$1.INSTANCE;
        o2 = "kotlinx.datetime.LocalTime";
        o0 = api.kotlinx.serialization.descriptors.SerialDescriptorsKt.buildClassSerialDescriptor(o2, o0, o1);
        api.kotlinx.datetime.serializers.LocalTimeComponentSerializer.descriptor = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) self).deserialize(arg1);
        return arg1;
    }

    /** deserialize(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/datetime/LocalTime; */
    public static Object deserialize2(Object self, Object decoder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "decoder";
                    api.kotlin.jvm.internal.Intrinsics.g(decoder, o0);
                    o0 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) self).getDescriptor();
                    decoder = ((api.kotlinx.serialization.encoding.Decoder) decoder).beginStructure(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = o1;
                    i4 = i2;
                    i5 = i4;
                case 1:
                    o6 = api.kotlinx.datetime.serializers.LocalTimeComponentSerializer.INSTANCE;
                    o7 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o6).getDescriptor();
                    i7 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeElementIndex(o7);
                    i8 = -1;
                    if (i7 == i8) { block = 11; continue; }
                case 2:
                    if (i7 == 0) { block = 10; continue; }
                case 3:
                    i8 = 1;
                    if (i7 == i8) { block = 9; continue; }
                case 4:
                    i8 = 2;
                    if (i7 == i8) { block = 8; continue; }
                case 5:
                    i5 = 3;
                    if (i7 != i5) { block = 7; continue; }
                case 6:
                    o6 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o6).getDescriptor();
                    i5 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeIntElement(o6, i5);
                    block = 1; continue;
                case 7:
                    decoder = api.kotlinx.serialization.SerializationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected index: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(i7);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlinx.serialization.SerializationException) decoder).$init(o0);
                    throw (Throwable) decoder;
                case 8:
                    o4 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o6).getDescriptor();
                    i4 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeShortElement(o4, i8);
                    block = 1; continue;
                case 9:
                    o3 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o6).getDescriptor();
                    i3 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeShortElement(o3, i8);
                    o3 = api.java.lang.Short.valueOf(i3);
                    block = 1; continue;
                case 10:
                    o1 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o6).getDescriptor();
                    i1 = ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).decodeShortElement(o1, i2);
                    o1 = api.java.lang.Short.valueOf(i1);
                    block = 1; continue;
                case 11:
                    if (o1 == null) { block = 15; continue; }
                case 12:
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    o2 = api.kotlinx.datetime.LocalTime.$allocate();
                    i1 = ((api.java.lang.Short) o1).shortValue();
                    i3 = ((api.java.lang.Short) o3).shortValue();
                    ((api.kotlinx.datetime.LocalTime) o2).$init(i1, i3, i4, i5);
                    ((api.kotlinx.serialization.encoding.CompositeDecoder) decoder).endStructure(o0);
                    return o2;
                case 14:
                    decoder = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o0 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o6).getDescriptor();
                    o0 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o0).getSerialName();
                    o1 = "minute";
                    ((api.kotlinx.serialization.MissingFieldException) decoder).$init(o1, o0);
                    throw (Throwable) decoder;
                case 15:
                    decoder = api.kotlinx.serialization.MissingFieldException.$allocate();
                    o0 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o6).getDescriptor();
                    o0 = ((api.kotlinx.serialization.descriptors.SerialDescriptor) o0).getSerialName();
                    o1 = "hour";
                    ((api.kotlinx.serialization.MissingFieldException) decoder).$init(o1, o0);
                    throw (Throwable) decoder;
            }
        }
    }

    /** getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor; */
    public static Object getDescriptor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.LocalTimeComponentSerializer.descriptor;
        return o0;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.LocalTime.class);
        ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) self).serialize(arg1, arg2);
        return;
    }

    /** serialize(Lkotlinx/serialization/encoding/Encoder;Lkotlinx/datetime/LocalTime;)V */
    public static void serialize2(Object self, Object encoder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "encoder";
                    api.kotlin.jvm.internal.Intrinsics.g(encoder, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) self).getDescriptor();
                    encoder = ((api.kotlinx.serialization.encoding.Encoder) encoder).beginStructure(o0);
                    o1 = api.kotlinx.datetime.serializers.LocalTimeComponentSerializer.INSTANCE;
                    o2 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalTime) value).getHour();
                    i3 = (short) i3;
                    i4 = 0;
                    o4 = null;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
                    o2 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalTime) value).getMinute();
                    i3 = (short) i3;
                    i4 = 1;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
                    i2 = ((api.kotlinx.datetime.LocalTime) value).getSecond();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.kotlinx.datetime.LocalTime) value).getNanosecond();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o1).getDescriptor();
                    i3 = ((api.kotlinx.datetime.LocalTime) value).getSecond();
                    i3 = (short) i3;
                    i4 = 2;
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeShortElement(o2, i4, i3);
                    i2 = ((api.kotlinx.datetime.LocalTime) value).getNanosecond();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.kotlinx.datetime.serializers.LocalTimeComponentSerializer) o1).getDescriptor();
                    i2 = 3;
                    iA2 = ((api.kotlinx.datetime.LocalTime) value).getNanosecond();
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).encodeIntElement(o1, i2, iA2);
                case 4:
                    ((api.kotlinx.serialization.encoding.CompositeEncoder) encoder).endStructure(o0);
                    return;
            }
        }
    }
}
